package org.fossify.messages.helpers

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan

private const val OTP_KEYWORD =
    """(?:otp|one[\s-]?time[\s-]?password|verification\s*code|security\s*code|auth(?:entication)?\s*code|login\s*code|passcode|pin|code)"""

private val OTP_AFTER_KEYWORD_REGEX = Regex(
    pattern = """\b$OTP_KEYWORD\b[\s:=–—#-]{0,20}\b(\d{4,8})\b""",
    option = RegexOption.IGNORE_CASE
)

private val OTP_AFTER_IS_REGEX = Regex(
    pattern = """\b$OTP_KEYWORD\b\s+(?:is|was)\s+[:#-]?\s*\b(\d{4,8})\b""",
    option = RegexOption.IGNORE_CASE
)

private val OTP_BEFORE_KEYWORD_REGEX = Regex(
    pattern = """\b(\d{4,8})\b\s+(?:is\s+(?:your|the)\s+)?$OTP_KEYWORD\b""",
    option = RegexOption.IGNORE_CASE
)

private val OTP_SPACED_REGEX = Regex(
    pattern = """\b$OTP_KEYWORD\b[\s:=–—#-]{0,12}(?:is\s+)?\b(\d{3})[\s-](\d{3})\b""",
    option = RegexOption.IGNORE_CASE
)

data class OtpMatch(
    val code: String,
    val start: Int,
    val end: Int
)

fun findOtpMatch(body: String): OtpMatch? {
    if (body.isBlank()) return null

    OTP_AFTER_IS_REGEX.find(body)?.groups?.get(1)?.let { group ->
        return OtpMatch(code = group.value, start = group.range.first, end = group.range.last + 1)
    }
    OTP_AFTER_KEYWORD_REGEX.find(body)?.groups?.get(1)?.let { group ->
        return OtpMatch(code = group.value, start = group.range.first, end = group.range.last + 1)
    }
    OTP_BEFORE_KEYWORD_REGEX.find(body)?.groups?.get(1)?.let { group ->
        return OtpMatch(code = group.value, start = group.range.first, end = group.range.last + 1)
    }
    OTP_SPACED_REGEX.find(body)?.let { match ->
        val first = match.groups[1] ?: return@let
        val second = match.groups[2] ?: return@let
        return OtpMatch(
            code = first.value + second.value,
            start = first.range.first,
            end = second.range.last + 1
        )
    }
    return null
}

fun highlightOtpInText(body: String, otpMatch: OtpMatch?, highlightColor: Int): CharSequence {
    if (otpMatch == null || otpMatch.start !in 0 until otpMatch.end || otpMatch.end > body.length) {
        return body
    }
    return SpannableString(body).apply {
        setSpan(
            StyleSpan(Typeface.BOLD),
            otpMatch.start,
            otpMatch.end,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        setSpan(
            ForegroundColorSpan(highlightColor),
            otpMatch.start,
            otpMatch.end,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
    }
}

# Agent Rules

Follow these rules for every change made in this repository:

## Mandatory Workflow After Every Change

1. **Branch from latest `main`** — Fetch `origin` and check out a new branch from `origin/main` before committing new work.
2. **Test changes** — Build and verify compilation after every edit (e.g., `.\gradlew.bat :app:assembleFossDebug` or `:app:compileFossDebugKotlin`), and run any relevant static checks (`:app:detekt`, `:app:lintFossDebug`).
3. **Code review** — Review the full `git diff` for your changes before finishing. Check thread safety, lifecycle guards (`!isFinishing && !isDestroyed`), Compose state correctness, intent/URI safety, and code cleanliness.
4. **Identify defects** — Actively look for edge cases, hidden bugs, stale UI state, permission issues, and UX inconsistencies introduced or exposed by the change.
5. **Live test** — Deploy and verify the change on the connected emulator/device (e.g., `emulator-5554`), inspect UI state/screenshots, exercise the real user flows, and check `logcat` for errors or crashes.
6. **Fix issues** — Immediately fix any defects or issues uncovered during testing, code review, or live testing, then re-verify.
7. **Prevent regressions** — Do not break existing functionality while implementing new features or fixes. Keep changes minimal, scoped, and consistent with the existing architecture. Re-test affected neighboring flows after fixes.
8. **Update changelog** — Record user-facing changes in `mychanges.md` matching its existing format.
9. **Commit and create PR** — Stage only intended files, commit cleanly on the new branch, push to `origin`, and open a pull request (or provide the GitHub PR creation link if `gh` is unavailable).

## Project Notes

- Main UI screens (`MainActivity.kt`, `ThreadActivity.kt`) use **Jetpack Compose** and Material 3. Legacy XML layouts (`item_message.xml`, `ThreadAdapter.kt`) still exist but are not used by the Compose `ThreadActivity`.
- There are currently no `src/test` or `src/androidTest` automated test suites configured in `:app`; rely on Gradle builds, static checks, and live device/emulator testing.
- Maintain recent user-facing changes in `mychanges.md` when requested.
- App launcher name is `sms keeper` (configured in `app/build.gradle.kts` via `resValue("string", "app_launcher_name", "sms keeper")` and resource `strings.xml` files).

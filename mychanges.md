### dec 23
  - v1.7
  - clickable URL hyperlinks in chat threads (opens in default web browser, http/https only, with selection mode handling)
  - unread indicator dot across Personal, Financial, Others, and Reminders category tabs
  - select single, multiple, or all messages within a thread and delete selected (with Select All menu/action, checkboxes, and uncluttered selection bar)
  - call icon in thread header now opens the default Phone app dialpad with the number pre-filled (`ACTION_DIAL`)
  - View contact option added to thread 3-dot menu (opens contact in default Android Contacts app, with PhoneLookup fallback)
  - fixed `isSpecialNumber()` to check phone number instead of contact name (fixes missing phone subtitle, Call icon, and View contact for saved contacts)
  - app name updated to `sms keeper` in App Info and resources
  - new adaptive launcher icon (layered chat bubble with gradient background, round icon, and `evenOdd` monochrome stencil for Material You and third-party icon packs)
  - highlight OTP in incoming SMS notifications with one-tap `Copy <code>` action (sensitive clipboard flag, marks thread read, disables duplicate system smart-action chips)
  - fixed deleted conversations still appearing in search results (refresh search on `onResume` / `RefreshConversations`), fixed refresh race condition in `askConfirmDelete()`, and fixed confirmation dialog count (`1 conversation`)
### may 26
  - v1.6
  - create auto/manual reminder from SMS
  - link sms to reminder
  - reminder section introduced
### may 26
  - v1.5
  - minor defect fix
  
### may 26
  - v1.4
  - migrate UI to jetpack compose
  - UI is now inspired by whatsapp
  - Each section has All, unread filters

### may 24
 - unlock full version features
 - app name change

### may 23
 - add feature to categorise SMS
   - Personal, Financial, Others categories
   - Menu moved to bottom with new icon

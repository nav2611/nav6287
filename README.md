# Number Keyboard — Android Project

A custom Android keyboard (IME) that shows an auto-incrementing 6-digit
counter, starting at 100000. Tap "Insert ▶" to type the current number
into whatever text field is focused, then it advances by 1 (and remembers
its position even after you close the app).

## Option A: Build with no installs at all (recommended if your computer is low-powered)

This project includes a GitHub Actions workflow that builds the APK in
the cloud for free — nothing heavy runs on your computer.

1. Create a free account at github.com if you don't have one.
2. Click "New repository" (top right → the + icon), name it anything
   (e.g. `number-keyboard`), keep it Public or Private, click Create.
3. On the new repo's page, click "uploading an existing file" (or use
   "Add file" → "Upload files"), then drag in every file and folder
   from this `NumberKeyboardApp` folder (including the hidden
   `.github` folder — if your file browser hides it, show hidden
   files first). Commit the upload.
4. Click the "Actions" tab at the top of the repo. A workflow called
   "Build APK" should start running automatically (it may take a
   minute to appear — refresh if needed). If it doesn't start, click
   "Build APK" on the left, then "Run workflow".
5. Wait 2–4 minutes for the green checkmark.
6. Click into the finished run, scroll to "Artifacts" at the bottom,
   and download `NumberKeyboard-debug-apk` (a zip containing
   `app-debug.apk`).
7. On your phone: unzip if needed, transfer `app-debug.apk` to the
   phone (email it to yourself, use Google Drive, or a USB cable),
   open it from a Files app, and tap Install. You'll need to allow
   "install unknown apps" for whichever app you opened it from —
   Android will prompt you and link straight to the setting.
8. Continue from step 6 below ("Enable Keyboard").

## Option B: Build locally with Android Studio

1. Install Android Studio (free, from developer.android.com) if you don't
   have it.
2. Open Android Studio → "Open" → select this `NumberKeyboardApp` folder.
3. Let Gradle sync (first time will download dependencies — needs internet).
4. Connect your Android phone via USB (enable Developer Options → USB
   debugging on the phone), or use an emulator.
5. Click the green ▶ Run button, select your device.
6. The app installs and opens. Tap "Enable Keyboard" — this jumps to
   Settings → Languages & input → On-screen keyboard → Manage keyboards.
7. Toggle "Number Keyboard" on (you'll get a warning dialog about
   keyboards seeing what you type — this is standard for any keyboard
   app, tap OK).
8. Open any app with a text field (e.g. Notes), tap into the field,
   then tap the keyboard-switcher icon in the system nav bar (or
   long-press the spacebar on your current keyboard) and choose
   "Number Keyboard".
9. Tap "Insert ▶" — it types 100000, then the next tap types 100001,
   and so on. Use 🌐 to jump back to your regular keyboard.

## Project structure

- `app/src/main/java/.../NumberKeyboardService.kt` — the keyboard itself
- `app/src/main/java/.../MainActivity.kt` — launcher screen with the
  "Enable Keyboard" shortcut
- `app/src/main/res/layout/keyboard_view.xml` — the on-screen layout
  (number pad + counter display + Insert button)
- `app/src/main/res/xml/method.xml` — tells Android this is a keyboard
- `app/src/main/AndroidManifest.xml` — declares the keyboard service

## Customizing

- Change the starting number or range: edit `START_VALUE` / `END_VALUE`
  in `NumberKeyboardService.kt`.
- Change the step size: edit `advanceCounter()` in the same file.
- Restyle the keys: edit `keyboard_view.xml` and the `KeyButton` style
  in `values/styles.xml`.

## Notes

- This was generated without being compiled or run — Gradle version
  numbers may need a small bump depending on what's current when you
  open it, but Android Studio will prompt you to update automatically
  if so.
- No app icon was included; Android Studio will use a default one, or
  you can add your own via Image Asset Studio (right-click `res` →
  New → Image Asset).

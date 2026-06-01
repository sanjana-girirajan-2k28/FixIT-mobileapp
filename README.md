# FixIT — Android Studio project

Native Android (Java) IT support app. 8 categories × 10 issues = 80 troubleshooting
guides, 18 FAQs, raise-ticket flow, admin console, Firebase Auth + Firestore.

## How to open in Android Studio

1. **Unzip** the file `FixIT-Android.zip` somewhere on your computer
   (right-click → Extract All on Windows; double-click on Mac).
2. Open Android Studio (Hedgehog 2023.1.1 or newer).
3. Go to **File → Open** and select the **`FixIT-Android`** folder
   (the one that contains `build.gradle`, `settings.gradle`, `gradlew`).
   - Do NOT open a sub-folder. Open the project root.
4. Click **Trust Project** when prompted.
5. Wait for the **"Gradle sync"** at the bottom to finish (first time it
   downloads Gradle 8.7 + dependencies — can take 5–10 minutes on slow
   connections).

## Run it on the emulator

1. **Tools → Device Manager → Create Device** → pick any phone (e.g. Pixel 7) →
   pick a system image (API 34 recommended) → Finish.
2. Start the emulator (▶ in Device Manager).
3. Back in the toolbar, make sure the dropdown shows your emulator, then click
   the green **Run** ▶ button (or press Shift+F10).
4. The app installs and launches on the emulator.

## Firebase (login + tickets sync)

The project ships with a **placeholder** `app/google-services.json` so that it
**builds and runs out of the box**. The UI, categories, issues, FAQs and
shortcuts will all work. **Login and ticket-sync will fail** until you replace
the placeholder with your own Firebase config:

1. Go to <https://console.firebase.google.com> → **Add project**.
2. In the project, click **Add app → Android**.
   - Package name: `com.fixit.app`
   - App nickname: anything (e.g. FixIT)
3. Download the **real** `google-services.json` and replace
   `app/google-services.json` in this project with it.
4. In the Firebase console:
   - **Authentication → Sign-in method →** enable **Email/Password**.
   - **Firestore Database → Create database** in production mode.
   - Replace the rules with:

     ```
     rules_version = '2';
     service cloud.firestore {
       match /databases/{database}/documents {
         function isAdmin() {
           return request.auth != null &&
             request.auth.token.email in [
               'admin@fixit.com',
               'it-admin@fixit.com'
             ];
         }
         match /tickets/{ticketId} {
           allow read: if request.auth != null &&
             (resource.data.userId == request.auth.uid || isAdmin());
           allow create: if request.auth != null &&
             request.resource.data.userId == request.auth.uid;
           allow update: if isAdmin();
           allow delete: if isAdmin();
         }
       }
     }
     ```
5. Click **Sync Project with Gradle Files** in Android Studio (or just rebuild).

## Admin console

To see the admin console (resolve / set status on every user's ticket):

1. Sign up in the app with one of the admin emails defined in
   `Constants.ADMIN_EMAILS`:
   - `admin@fixit.com`
   - `it-admin@fixit.com`
2. After login, an **"Open admin console"** button appears in the Profile tab.

You can edit the admin email list in
`app/src/main/java/com/fixit/app/Constants.java`.

## Project layout

```
FixIT-Android/
├── app/
│   ├── build.gradle              # Android Gradle plugin 8.5, minSdk 24, targetSdk 34
│   ├── google-services.json      # Firebase config (placeholder — replace!)
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/fixit/app/   # Activities, fragments, adapters, models, data
│       └── res/                  # Layouts, drawables, colors, themes
├── build.gradle                  # Root build script
├── settings.gradle               # 'FixIT' project, includes ':app'
├── gradle.properties
├── gradle/wrapper/               # Gradle Wrapper 8.7
├── gradlew                       # Unix wrapper script
└── gradlew.bat                   # Windows wrapper script
```

## Troubleshooting

- **"Gradle sync failed"** — first sync needs internet to download Gradle 8.7
  and Android dependencies. Make sure your firewall isn't blocking
  `services.gradle.org` or `dl.google.com`.
- **"License for android-sdk-build-tools not accepted"** — open Android Studio
  **SDK Manager → SDK Tools** and accept licenses.
- **Build complains about google-services.json** — make sure the file is at
  `app/google-services.json` (not in the project root).
- **App crashes on login** — you're still using the placeholder
  `google-services.json`. Replace it with the real one from your Firebase
  project (see "Firebase" section above).

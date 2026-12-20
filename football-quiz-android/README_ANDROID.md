# Football Quiz - مسابقات كرة القدم (Android Studio Project)

Complete native Android project built with **Kotlin**, **Jetpack Compose**, and **Material 3**.

## Features Included
- Dark obsidian black & deep pitch green theme with neon green buttons
- Arabic (RTL), French, and English with live direction switching
- Language selection screen & player nickname
- 36 original trivia & historic match questions (verified scores)
- Easy, Medium, and Hard difficulty modes
- Daily Football Challenge (5 curated questions/day)
- Local SharedPreferences progress & leaderboard benchmarks
- Sound effects via Android ToneGenerator (error-safe & toggleable)
- Clean `LiveMatchRepository` contract (no fabricated live scores)
- `AdManager` architecture with official Google AdMob test unit IDs
- JUnit unit tests in `app/src/test`

## 1. Open in Android Studio
1. Extract `football-quiz-android.zip`.
2. Open **Android Studio** (Ladybug 2024.2 or newer recommended).
3. Click **Open** and select the extracted folder.
4. Wait for **Gradle Sync** to finish (JDK 17 is used automatically by Android Studio).
5. Run unit tests: right-click `QuestionBankTest` -> **Run**.
6. Click **Run ▶** to launch on an emulator or Android device (API 24+).

## 2. Build a Debug APK (for direct testing)
- **Using Android Studio UI**: **Build > Build Bundle(s) / APK(s) > Build APK(s)**
  Output: `app/build/outputs/apk/debug/app-debug.apk`
- **Using Gradle CLI** (inside the extracted project folder):
  ```bash
  ./gradlew assembleDebug
  ```

## 3. Build a Signed Release APK & AAB (for Google Play)
1. In Android Studio, open **Build > Generate Signed Bundle / APK...**
2. Choose **Android App Bundle** (`.aab`) for Google Play (or **APK** for sideloading).
3. Click **Create new...** to generate your upload keystore (`.jks`) and store its passwords safely outside Git.
4. Select build variant **release** and click **Create**.
   - Signed AAB output: `app/release/app-release.aab`
   - Signed APK output: `app/release/app-release.apk`
5. Upload `app-release.aab` in **Google Play Console**.

### CLI Release Commands (after configuring signingConfig)
```bash
./gradlew bundleRelease   # Generates app-release.aab
./gradlew assembleRelease # Generates app-release.apk
```

## 4. Optional Production Integrations
- **Live Football Match API**: Implement `LiveMatchRepository` with Retrofit/Ktor pointing at your authorized backend proxy and enable `INTERNET` permission in `AndroidManifest.xml`.
- **Google AdMob**: Uncomment `play-services-ads` in `app/build.gradle.kts`, uncomment the `APPLICATION_ID` meta-data in `AndroidManifest.xml`, and replace the test IDs in `AdManager.kt` via `BuildConfig`.

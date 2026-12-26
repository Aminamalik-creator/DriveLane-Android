# DriveLane Native Android App

A native Android prototype built with Kotlin and Jetpack Compose. It is not a website wrapper.

## Build an APK in GitHub (no local JDK or Android Studio required)

1. Create a **public** GitHub repository named `DriveLane-Android`.
2. Extract this ZIP and upload the contents of the `DriveLane_Android` folder to the repository root. Keep the hidden `.github/workflows/android-apk.yml` folder.
3. Open the repository's **Actions** tab and select **DriveLane Android APK**.
4. Choose **Run workflow** (or push a commit to `main`).
5. When the workflow succeeds, open the run and download the `DriveLane-debug-apk` artifact. It contains `app-debug.apk`.

## Publish a shareable APK link

After the first successful build, create a version tag `v1.0.0` in GitHub. The workflow will build the APK and attach it to a GitHub Release. Share the Release page with testers.

## Technology

- Kotlin
- Jetpack Compose / Material 3
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
- Minimum Android: 7.0 (API 24)
- Compile / target SDK: 35

## Current prototype scope and limitations

The current native prototype includes Explore/search/filter, sample vehicle cards, vehicle details, saved cars, a basic sell-car form, Garage placeholder, and Profile placeholder. It uses sample vehicle data and remote demonstration images. It does **not** yet implement the full 10-screen visual concept, real user authentication, password reset, backend/database, publishing listings, buyer-seller messaging, image uploads, push notifications, or cross-device sync. The approved 10-screen image is a visual design reference, not a screenshot of a completed running app.

The GitHub Actions workflow builds a debug APK for demonstration/testing; it is not a Play Store release build. Verify the build result before sharing the APK.

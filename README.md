# CANDY AI Assistant — repaired Android source project

This repository contains the repaired Android project sources. It is not a prebuilt APK.

## Build

Open the project in Android Studio with Android SDK Platform 35 installed, or run:

```bash
gradle :app:assembleDebug
```

The project uses Android Gradle Plugin 8.10.1, Gradle 8.11.1, Java 17, Kotlin standard library 2.0.21, and OkHttp 4.12.0. Native Vosk/JNA libraries are loaded from `app/src/main/lib` for `armeabi-v7a` and `arm64-v8a`.

A GitHub Actions workflow is included at `.github/workflows/android-build.yml`. Push the project to GitHub and run the **Android build** workflow to build and download the debug APK artifact.

See [REPAIR_NOTES.md](REPAIR_NOTES.md) for a summary of source repairs and validation limitations.

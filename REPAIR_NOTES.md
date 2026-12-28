# CANDY Assistant source repair notes

## Changes applied

- Replaced the decompiler-generated `AnimeAvatarView.onDraw()` crash stub with a guarded drawing loop using the class's existing bitmap, mesh, face, and animation helpers.
- Replaced the `CandyLiveClient.looksLikeGhost()` decompiler crash stub with a bounded Unicode-aware transcript filter that does not classify Bengali, Devanagari, or Arabic text as foreign noise.
- Reconstructed the missing `CandyMemory.execute(Context, String, JSONObject)` dispatcher for the five declared memory tools, including safe refusal to store sensitive-looking values and fuzzy fact removal.
- Replaced the decompiler-corrupted `BrainAgents.runJob()` method with a typed implementation that retains agent execution, cancellation, reporting, learning, persistence, and announcement flow.
- Replaced decompiler `??` local type markers with Java 17 inferred locals or explicit types where a declaration had no initializer.
- Fixed the decompiled `W32APIOptions` interface initializer and its initialization order.
- Corrected additional decompiler register/type corruption in `LocationTools`, `CandyAccessibilityService`, `AutomationEngine`, `ActionExecutor`, `MainActivity`, `CodingEngine`, `PublishTools`, `CandyLiveClient`, `StateVideoView`, `FormAssist`, and `ImageTools` (captured outer-instance references, no-op register copies, collection casts, and invalid inferred types).
- Removed the stale manually decompiled `com.candy.assistant.R` class so Android Gradle can generate the resource class from `res/`.
- Removed duplicate getters in `ActionResult`.
- Disabled app backup by default and removed the decompiled `debuggable=true` manifest flag.
- Removed decompiler-only SDK/build attributes from the manifest; SDK/version values are managed by Gradle.
- Configured Gradle to package the existing native `.so` files from `app/src/main/lib`.
- Replaced bundled decompiled Kotlin standard-library, OkHttp, and Okio source trees with maintained Maven dependencies (`kotlin-stdlib:2.0.21` and `okhttp:4.12.0`).
- Added `gradle.properties`, a GitHub Actions Android build workflow, and build documentation.

## Validation status

- All 14 XML files under `app/src/main` parse successfully.
- Manifest component class names were checked against the app source tree.
- The source audit found no remaining decompiler `??` local declarations or app-package `Method not decompiled` crash stubs.
- A Java parser pass over the included Java source found no remaining Java syntax errors after the decompiler-marker repairs. A standalone `javac` compile remains impossible here because the Android SDK and resolved Maven dependency classpath are unavailable.
- A complete Android Gradle build and device/runtime test could not be run in this environment: Android SDK / `android.jar` and Gradle are not installed, and external downloads are unavailable. Therefore this ZIP is a repaired source project, **not a verified APK**.

## Build

Open the folder in Android Studio with Android SDK Platform 35 installed, or use Gradle 8.11.1 with JDK 17 and run `gradle :app:assembleDebug`.

A GitHub Actions workflow is included at `.github/workflows/android-build.yml`; push the project to GitHub and run the **Android build** workflow to build and download the debug APK artifact.

The archive contains decompiled Java sources, so even after a clean compile, device testing is still required to verify every reconstructed feature behaves correctly.

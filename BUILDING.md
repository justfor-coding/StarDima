# Building the Reconstructed StarDima Project

## 1. Prerequisites

- **JDK 17** (Temurin recommended). JDK 21+ may work with AGP 8.11.1 but is not what was tested.
- **Android SDK Platform 36** and **Build-Tools 36.0.0**.
- **Gradle 8.13** — use the included wrapper; do not upgrade casually.
- Android Studio (Ladybug/newer) or a command-line environment.
- Internet access for Google Maven, Maven Central, and JitPack.

The project targets `compileSdk 36`, `targetSdk 36`, `minSdk 26`, applicationId `com.stardima`, version `1.0.8` (versionCode `1`).

## 2. Open the project

Open the `recovered-source/` directory in Android Studio (not the repository root). Let Gradle sync and install the SDK components it requests.

Create `recovered-source/local.properties` (never commit it):

```properties
sdk.dir=/path/to/Android/Sdk
```

On Termux/Android, use the SDK path available in your environment; Android Studio is generally easier for builds than Termux.

## 3. Command-line build

From `recovered-source/`:

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=/path/to/Android/Sdk
export ANDROID_SDK_ROOT=$ANDROID_HOME

./gradlew :app:assembleDebug --console=plain
```

On Windows (Git Bash), use the same POSIX syntax. The debug APK is written to:

```
app/build/outputs/apk/debug/app-debug.apk
```

Clean rebuild:

```bash
./gradlew clean :app:assembleDebug --stacktrace
```

## 4. Known build blocker (important)

The last recorded compile attempt did **not** finish. `:app:compileDebugJavaWithJavac` stopped on a JADX flow-analysis artifact in an extractor class (missing return in a `catch` block), after the error count had been reduced from 1,272 to that single site. See `TESTING.md` for the exact log and status. Do not assume an APK exists until your own build prints `BUILD SUCCESSFUL`.

If compilation stops on a similar `missing return statement`, `variable ... might not have been initialized`, or `final parameter ... may not be assigned`, these are decompiler artifacts. Fix them in the indicated method without changing behavior (add the missing return, initialize to `null`/`0`, or use an effectively-final local copy).

## 5. Firebase configuration

`google-services.json` was not in the APK and is not committed. Choose one:

1. **Google Services plugin path:** add your own `app/google-services.json` for package `com.stardima`, then apply `com.google.gms.google-services` in `app/build.gradle`.
2. **Manual initialization:** keep the current build without the plugin and initialize `FirebaseApp`/`FirebaseOptions` in `MyApp` with your project's values.

Firebase Auth, Realtime Database (watch parties), Remote Config, Messaging, and Analytics require a valid project configuration at runtime.

## 6. Signing

The original signing key is not recoverable from the APK. Debug builds use the local debug keystore. For a release build:

```bash
keytool -genkeypair -v -keystore stardima-release.jks -alias stardima \
  -keyalg RSA -keysize 2048 -validity 10000
```

Then add a `signingConfigs.release` block to `app/build.gradle` and reference it from `buildTypes.release`. **Never commit the keystore or passwords.** A new key cannot update an installed copy signed with the original certificate.

## 7. Dependencies and repositories

`settings.gradle` includes `google()`, `mavenCentral()`, and `jitpack.io`. Fetch2 3.4.1 is fetched from JitPack because JCenter is retired. If dependency resolution fails, confirm network access to JitPack and that the Gradle cache is not corrupted.

Do not upgrade OneSignal to 5.x or Unity Ads across major versions without adapting the listener APIs — the recovered code targets the 4.x APIs.

## 8. Termux notes

- Use JDK 17 and the Android SDK command-line tools; Gradle builds are memory-hungry.
- Keep the project on internal storage if possible; `/storage/emulated/0` can have permission/performance limitations.
- Set `org.gradle.jvmargs=-Xmx2g` (already in `gradle.properties`) and close other apps if the daemon is killed.
- `local.properties` and build outputs are git-ignored.

## 9. Useful commands

```bash
# Compile only (fastest feedback)
./gradlew :app:compileDebugJavaWithJavac --console=plain

# Assemble debug APK
./gradlew :app:assembleDebug

# List dependencies
./gradlew :app:dependencies --configuration debugRuntimeClasspath

# Verify an APK
$ANDROID_HOME/build-tools/36.0.0/apksigner verify --verbose app/build/outputs/apk/debug/app-debug.apk
$ANDROID_HOME/build-tools/36.0.0/aapt2 dump badging app/build/outputs/apk/debug/app-debug.apk
```

## 10. Credentials

Hard-coded credentials from the APK were redacted before commit. Supply your own Google API key, Firebase client secret (if used), TMDB API key, and Videa static secret through a local untracked configuration. Do not commit them.

## 11. Safety

- Do not commit `local.properties`, keystores, `google-services.json`, API keys, or tokens.
- Keep the original `stardima.apk` unchanged.
- Server authentication, subscriptions, and third-party access controls are out of scope; the recovered client must not be used to bypass them.

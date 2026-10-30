# Testing and Verification Report

## 1. Environment

- Linux cloud workspace, no emulator and no physical Android device.
- Temurin JDK 17, Gradle 8.13, Android SDK Platform 36, Build-Tools 36.0.0.
- Apktool 3.0.3, JADX 1.5.6, `aapt2`, `apksigner`, `unzip`.
- Project: `recovered-source/` (`com.stardima`, versionName 1.0.8, versionCode 1).

## 2. Original APK verification (passed)

Commands run against the untouched `stardima.apk`:

```text
apksigner verify --verbose --print-certs stardima.apk
→ Verifies
→ v2 scheme: true; v1/v3/v3.1/v4: false
→ 1 signer, RSA 2048, DN L=anass, O=anass, OU=anass, CN=anass

aapt2 dump badging stardima.apk
→ package com.stardima, versionCode 1, versionName 1.0.8
→ minSdk 26, targetSdk 36, compileSdk 36
```

SHA-256 of the original artifact:

```text
7e8f9fc8acf2d1eaf6c2bbb3686c391feb0c2a9bcd2751f0f95ddac0edb9a35e
```

The APK was not modified, re-signed, or deleted.

## 3. Resource/manifest verification (passed)

- Apktool decoded the manifest/resources without fatal errors.
- `:app:processDebugResources` / resource merging completed after:
  - removing the manifest `package` attribute (namespace moved to Gradle),
  - pruning 1,427 unresolved library attrs,
  - reconstructing the app `SpannedGridLayoutManager` styleable,
  - renaming 41 invalid `$` resource files to `r_*`.
- Manifest merger completed after adding `tools:replace="android:configChanges"` to affected activities.
- Authentic resource counts in the recovered tree: 277 layouts, 1,085 drawables, 4 assets.

## 4. Java compilation (not passed — final recorded state)

The reconstructed Java sources were compiled repeatedly. Error count progression:

| Attempt | Unique errors (approx.) | Main causes |
|---|---:|---|
| Initial | 1,272 | JADX artifacts, missing types, binding collisions |
| Mid recovery | 158 | Kotlin interop, constants, bridge methods |
| Late recovery | 56 | exception scopes, `android.R.style`, generics |
| Later | 4 → 2 → 1 | uninitialized locals, missing returns |

**Last command:**

```bash
./gradlew :app:compileDebugJavaWithJavac --console=plain
```

**Last observed blocker (build27.log):**

```text
VKServer.java: variable strExtractJsonFromHtml might not have been initialized
```

This is a JADX flow artifact. Earlier one-at-a-time blockers in the same family (`StreamhgServer` missing return, `LulustreamServer` missing return, `VidTubeServer` uninitialized local, `HttpClient` checked exception) were patched, but a subsequent green compile was **not** observed before this report was finalized.

**Result: no APK was produced.** `:app:assembleDebug` has not reported `BUILD SUCCESSFUL` in this environment. Do not treat the project as build-verified until it does.

## 5. APK comparison (not possible)

Because no rebuilt APK exists yet, the following could not be performed:

- `apksigner`/`aapt2` comparison of rebuilt vs. original.
- DEX/class count comparison.
- Resource table/ID comparison.
- Install/launch on a device.
- Screen-by-screen UI comparison.

## 6. Functional testing (not performed)

No emulator/device was available, so none of the following were executed:

- Splash, remote-config bootstrap, force-update gate.
- Registration, login, Google Sign-In, password reset.
- Home/catalog/search/details/season/episode navigation.
- Server extraction and playback (HLS/DASH, subtitles, PiP, resume).
- Downloads (start/pause/resume/retry/delete), notifications, storage selection.
- Subscription status and checkout hand-off.
- Watch-party creation/join and Realtime Database sync.
- Push notifications (OneSignal/FCM), ads (Unity/StartApp), streaks/coins/XP.
- RTL/Arabic layout rendering and dark theme.

No runtime success is claimed for any of these.

## 7. Security checks (performed on the artifact)

- Verified the APK is v2-signed and unmodified (hash recorded).
- Confirmed no packer, encrypted DEX, or dynamic code loading.
- Confirmed native libraries are standard ELF for four ABIs and expose JNI crypto entry points.
- Confirmed cleartext traffic is enabled and no certificate pinning is present (documented as a risk).
- Embedded API keys/secrets were **not** copied into reports or committed files.
- No attempt was made to bypass server authentication, subscriptions, or access controls.

## 8. Reproducible next verification steps

1. Run `./gradlew :app:compileDebugJavaWithJavac --console=plain` and fix the next reported decompiler artifact. Repeat until green.
2. Run `./gradlew :app:assembleDebug`; confirm `BUILD SUCCESSFUL` and locate `app/build/outputs/apk/debug/app-debug.apk`.
3. Verify the rebuilt APK with `apksigner verify` and `aapt2 dump badging`; compare package, version, SDK levels, and permissions with the original.
4. Install on a test device (not production) and exercise the flows in section 6.
5. Record actual results here; replace this section only with observed outcomes.

## 9. Honest conclusion

Recovery produced an authentic-resource Android project with 462 recovered Java classes and reconstructed Gradle/binding glue. The original APK is verified and untouched. Compilation is **not** complete, no APK was produced, and no runtime functionality was verified. The remaining work is mechanical decompiler repair followed by device testing.

# StarDima Source Recovery Report

## 1. Scope and integrity

- Repository: `justfor-coding/StarDima` (private).
- Original artifact: `stardima.apk`, 28,371,076 bytes, SHA-256 `7e8f9fc8acf2d1eaf6c2bbb3686c391feb0c2a9bcd2751f0f95ddac0edb9a35e`.
- Working branch: `recovery/apk-source-recovery`.
- Reconstruction directory: `recovered-source/`.
- `main`, the original APK, and all pre-existing files were left untouched. No merge to `main` was performed.

## 2. Recovery pipeline

1. **Repository inspection** — located `stardima.apk`, confirmed no usable source tree was present, and recorded the file hash before work.
2. **Artifact decoding** — Apktool 3.0.3 decoded the manifest, resources, assets, native libraries, and smali. JADX 1.5.6 produced Java-like sources (without `--deobf`, because that mode incorrectly renamed packages to `p010ui`).
3. **Architecture recovery** — package structure, activities/fragments, repositories, managers, extractors, DTOs, database schema, and native interfaces were mapped from smali and JADX output.
4. **Project reconstruction** — created a Gradle/AGP project (`com.stardima`), copied authentic resources/assets/JNI libs/manifest, restored dependencies, and added generated binding classes.
5. **Compilation repair** — iteratively fixed resource merging, manifest merging, view-binding collisions, JADX artifacts, Kotlin interop, and Java type/flow errors. The Java error count fell from 1,272 to a single remaining blocker in the last recorded attempt.
6. **Verification** — original APK signature/badging verified with `apksigner`/`aapt2`; build attempts and limitations recorded in `TESTING.md`.

Tools used: Temurin JDK 17, Android SDK platform 36 + build-tools 36.0.0, Gradle 8.13, Apktool 3.0.3, JADX 1.5.6, `aapt2`, `apksigner`, smali/baksmali inspection.

## 3. What is authentic (recovered byte-for-byte or decoded)

| Area | Status |
|---|---|
| `AndroidManifest.xml` | Decoded from APK; only build-required edits (`package` removed, `tools` namespace, `tools:replace` for `configChanges`) were applied. |
| `res/` | Authentic Apktool-decoded resources: 277 layouts, 1,085 drawables, fonts, animators, XML, values. 41 invalid `$`-prefixed filenames renamed to `r_*` with references updated. |
| `assets/` | Authentic (4 files). |
| `jniLibs/` | Authentic native libraries for four ABIs. |
| App logic | JADX Java reconstruction of 462 classes / 58,761 lines, with smali used to repair failed methods. |
| Database schema | Recovered from DAO/smali constants (`jcartoon_app.db` v3). |
| Third-party SDK usage | Recovered call sites; dependencies mapped to the versions compatible with those APIs. |

## 4. What is reconstructed (not original source)

- **Gradle files** (`settings.gradle`, root `build.gradle`, `app/build.gradle`, `gradle.properties`, wrapper) — rebuilt for AGP 8.11.1 / Gradle 8.13 / SDK 36. The original build scripts were not in the APK.
- **Generated bindings** — `com.stardima.databinding` (140 classes) were produced by JADX. View binding is disabled because regenerating bindings collided with duplicate library layout IDs.
- **Resource attribute table** — 1,427 library attrs that Apktool could not resolve were pruned from `res/values/attrs.xml`; one app styleable (`SpannedGridLayoutManager`) was reconstructed with its original attribute order.
- **JADX repairs** — dozens of mechanical fixes: qualified nested ViewHolder types, removed `this.f$0.` receivers, inlined lost constants, restored missing bridge/lambda methods, fixed exception scopes and effectively-final captures, fixed Kotlin stdlib call shapes, and corrected `android.R.style` names.
- **Dependency substitutions** — Fetch2 3.4.1 is resolved from JitPack because JCenter is dead; OneSignal is pinned to 4.8.6 because the APK uses the 4.x `UserState`/shortcut badger API. Unity Ads is 4.15.0 and may need adjustment to the exact original 4.x line.
- **Signing** — no original keystore exists in the artifact; debug signing only.

## 5. Recovered behavior map

- Splash/bootstrap: remote config, force-update gate, session restore, provider list, deep-link handling.
- Auth: email/password, Google credential exchange, password reset, profile/avatar upload, local secure session.
- Catalog: home tabs, sliders, search, details, seasons, episodes, server selection.
- Playback: Media3/ExoPlayer, HLS/DASH, subtitles, PiP, resume/progress sync, watch-party invites.
- Downloads: Fetch2 queue, pause/resume/retry, notifications, storage selection, downloaded-series screens.
- Extractor layer: per-host resolvers, packed-JS unpacking, HTTP client with redirects/proxy, link quality selection.
- Monetization: ad-gated actions, subscription status cache, checkout hand-off.
- Profile: streaks, coins/XP, settings, language, notifications, update banner/activity.

## 6. Unresolved items and limitations

1. **Compilation is not green.** The last recorded `:app:compileDebugJavaWithJavac` attempt stopped on a missing return in `StreamhgServer.getFinalUrl` (a JADX flow artifact), after the preceding 1,300+ errors were cleared. No APK was produced. The exact status is in `TESTING.md`.
2. **JADX decompilation gaps.** 137 methods failed decompilation; some were reconstructed from smali, others may still have semantic drift (especially obfuscated control flow, synthetic lambdas, and Kotlin nullability).
3. **Third-party API drift.** Without the original version catalog, library versions are best-fit. Unity Ads, OneSignal, StartApp, Firebase, and Media3 may need pinning once the app is run.
4. **Firebase configuration.** `google-services.json` / Firebase options are not in the APK. A build that applies the Google Services plugin needs the owner's Firebase project file; otherwise initialize Firebase manually with the recovered project settings.
5. **Server-side secrets.** Embedded API keys were redacted from documentation and are not committed. The backend, auth, subscription, and token services were not modified or bypassed.
6. **Runtime unverified.** No emulator/device was available. UI rendering, playback, downloads, push, ads, and auth flows have not been executed.
7. **Signing continuity.** A rebuilt APK signed with a new key cannot update the installed original.

## 7. Credential redaction

The recovered Java/resources contained hard-coded credentials. Before committing, the Google API key, Firebase client secret, TMDB API key, and Videa static secret were replaced with empty values/placeholders. The owner must supply their own values through a local, untracked configuration. These values remain recoverable from the original APK by anyone who possesses it; rotate them.

## 8. Provenance and honesty statement

The code in `recovered-source/` is **decompiled/reconstructed source**, not the lost original repository. Authentic resources and manifest are distinguished from reconstructed Gradle/binding/glue code above. No functionality is claimed to work unless it was verified; the build status is reported exactly as observed.

## 9. Recommended next steps

1. Fix the remaining compile blocker(s) and run `:app:assembleDebug` until an APK is produced.
2. Add the owner's `google-services.json` and, if available, the original signing keystore.
3. Run on a test device: splash/update gate, login, home, details, playback, download, subscription, watch party.
4. Pin third-party SDKs to the versions that match observed runtime behavior.
5. Rotate embedded third-party keys and restrict them by package/signature.

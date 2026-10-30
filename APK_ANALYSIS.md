# StarDima APK Analysis

Analysis of the only surviving build artifact, `stardima.apk`, performed before source reconstruction. All findings below come from the APK itself (AAPT2, `apksigner`, Apktool 3.0.3, JADX 1.5.6, smali inspection, and `unzip`).

## 1. Artifact identity

| Property | Value |
|---|---|
| File | `stardima.apk` |
| Size | 28,371,076 bytes |
| SHA-256 | `7e8f9fc8acf2d1eaf6c2bbb3686c391feb0c2a9bcd2751f0f95ddac0edb9a35e` |
| Package / applicationId | `com.stardima` |
| Version name | `1.0.8` |
| Version code | `1` |
| Min SDK | 26 (Android 8.0) |
| Target SDK | 36 (Android 16) |
| Compile SDK | 36 |
| DEX files | 5 (`classes.dex` … `classes5.dex`) |
| App classes | 1,521 `com.stardima` classes (smali) |
| Native ABIs | `arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64` |
| Signing | APK Signature Scheme v2 only; v1/v3 not present |
| Signer | RSA 2048, certificate DN `L=anass, O=anass, OU=anass, CN=anass` |

The signing certificate is a self-signed development/release certificate. The private key is not in the APK and was not recoverable; the reconstructed project therefore builds with the debug key unless the owner supplies the original keystore.

## 2. Protection and compilation mechanisms

- **No packer, shell, or encrypted DEX.** All five DEX files are ordinary, readable Dalvik bytecode. There is no dynamic code loading, no `DexClassLoader` bootstrap, and no hidden secondary APK/DEX.
- **No name obfuscation.** Classes, methods, fields, and resources retain meaningful names (`SingleEpisodeActivity`, `DownloadManage`, `ExtractorLink`, etc.). R8/ProGuard shrinking was used, not obfuscation. This is why JADX output is unusually readable.
- **Native code is used for secrets/signature material, not for hiding the app.** `libnative-lib.so` exports JNI methods under `Java_com_stardima_ui_tools_CryptoManager_*` (native key, IV, and a dynamic network token). A second library, `libdatastore_shared_counter.so`, comes from AndroidX DataStore.
- **Anti-tamper / environment checks.** The Java code contains signature checks, emulator/root heuristics, a prohibited-app list (screen recorders, packet capture, ad blockers), and Firebase/OneSignal integrity checks. These are application logic, not a commercial packer.
- **Network protection.** Requests are signed with `X-Timestamp` and `X-Secure-Token`; AES/CBC/PKCS5Padding is used with key/IV supplied by the native library. No certificate pinning was found.

## 3. Application components

The manifest declares **45 activities, 19 services, 16 receivers, and 6 providers** (the counts include third-party SDK components). The app-specific entry points include:

- `com.stardima.SplashScreen` — launcher, remote-config bootstrap, update gate, session restore.
- `com.stardima.MainActivity` — main shell and bottom navigation.
- `com.stardima.ui.auth.*` — login, registration, password reset, Google Sign-In.
- `com.stardima.ui.home.*` — home tabs, sliders, continue-watching.
- `com.stardima.ui.details.ContentActivtiy`, `EpisodesActivity`, `SingleEpisodeActivity` — content details, seasons, episodes, servers.
- `com.stardima.ui.more.downlaod.*` — downloads, downloaded series, storage management.
- `com.stardima.ui.subscription.*` — plans, checkout hand-off, activation.
- `com.stardima.ui.watchparty.*` — Firebase Realtime Database watch-party rooms and invites.
- `com.stardima.ui.dashboard.*` — profile, settings, notifications, updates.
- `com.stardima.player.*` — Media3/ExoPlayer playback, PiP, background audio, progress sync.
- `com.stardima.ui.tools.*` — dialogs, streaks, crypto, secure settings, work scheduling.

Third-party components include OneSignal, Firebase (Auth, Messaging, Config, Database, Analytics, Credentials), StartApp, Unity Ads, WorkManager, DownloadManager, and the app's `FileProvider` (`com.stardima.provider`).

## 4. Permissions

37 permissions are declared, including:

- Network: `INTERNET`, `ACCESS_NETWORK_STATE`.
- Media/storage: `READ_MEDIA_VIDEO`, `READ_MEDIA_IMAGES`, legacy `READ/WRITE_EXTERNAL_STORAGE` (capped by SDK), `POST_NOTIFICATIONS`.
- Background work: `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_DATA_SYNC`, `FOREGROUND_SERVICE_MEDIA_PLAYBACK`, `WAKE_LOCK`, `RECEIVE_BOOT_COMPLETED`.
- Updates: `REQUEST_INSTALL_PACKAGES`.
- Push: `com.google.android.c2dm.permission.RECEIVE`, app-specific `C2D_MESSAGE`.
- Launcher badges for Samsung, HTC, Sony and others.

`android:allowBackup="false"`, `android:usesCleartextTraffic="true"`, and `android:extractNativeLibs` settings are present in the decoded manifest. Cleartext is permitted because some extraction/CDN hosts are plain HTTP.

## 5. Architecture and package layout

The original is a **Java Android app** (15 Kotlin classes compiled into the APK; the rest Java/Kotlin mixed, recovered as Java-like JADX output). Package structure:

- `adapters/` — RecyclerView/ViewPager adapters, including server and episode lists.
- `dao/`, `db/` — SQLiteOpenHelper and DAOs.
- `extractor/` — server resolvers (Mixdrop, StreamHG, VidTube, Lulustream, Doodstream, etc.), JS unpacker, HTTP client, proxy support.
- `managers/` — auth, downloads (Fetch2), ads, playback, notifications, updates, secure settings.
- `models/`, `request/`, `response/` — Gson DTOs.
- `network/` — Retrofit `ApiService`, interceptors, error mapping.
- `player/` — Media3 player controllers and listeners.
- `repository/` — content, episode, and user repositories.
- `ui/` — activities, fragments, dialogs, custom views, navigation.
- `utils/` — crypto, date/format helpers, permissions, RTL helpers.
- `databinding/` — 140 generated binding classes, included because view-binding regeneration collided with duplicate library layout IDs.

## 6. User interface and navigation

- 277 XML layouts and 1,085 drawable assets were recovered from the APK.
- Arabic-first, RTL UI with a dark cinematic theme; English/Arabic string resources.
- Bottom navigation shell (home, movies, series, downloads, profile) plus a navigation graph.
- Home: featured slider, tabs, continue-watching, categories, search.
- Details: poster/backdrop, metadata, seasons, episode list, server sheet, watch-party entry.
- Player: ExoPlayer/Media3 with HLS/DASH, subtitles, PiP, speed, resize, progress sync.
- Downloads: Fetch2 queue, pause/resume/retry, storage selection, notification progress.
- Auth/subscription: email/password, Google, OTP/reset, plans, checkout in a WebView/browser.
- Dashboard: profile, streaks/coins/XP, notifications, language, playback and download settings.

## 7. Data storage

The app uses a SQLite database, `jcartoon_app.db`, schema version 3. Recovered tables (from DAO/smali string constants):

- `videos`, `seasons`, `episodes` — cached catalog.
- `downloads` — local download records.
- `seen_episodes` — watch history.
- `tabs` — remote-config-driven home tabs.
- `secure_settings` — encrypted preferences backed by SQLite.

`SecureSettingsManager` wraps values with AES; keys are obtained through `CryptoManager` and the native library. Firebase Realtime Database stores watch-party rooms/messages; Firebase Auth stores identities.

## 8. Networking

- Retrofit 2 + Gson + OkHttp 4.
- Dynamic base URL: Firebase Remote Config value, overridable through encrypted preferences and `BaseUrlInterceptor`. A hard-coded fallback host (`v2.one2auth.com`) is present.
- TMDB API (`api.themoviedb.org/3`) is used for metadata; its API key is embedded in the APK and is **redacted from this report**. It should be rotated.
- Request headers include `X-Timestamp`, `X-Secure-Token` (native-generated), `X-App-Name: stardima`, authorization bearer tokens, and device/app metadata.
- OneSignal app id and Firebase project id (`jcartoon2026`) are embedded; values are not reproduced here.
- Error mapping converts HTTP/network failures into Arabic user messages.

## 9. Monetization and third-party services

- **Unity Ads** and **StartApp** for rewarded/interstitial ads; ad gating is applied to watch/download actions.
- **OneSignal 4.x** for push and in-app notifications.
- **Firebase** Auth, Realtime Database, Remote Config, Messaging, Analytics, Credentials.
- **Fetch2** for multi-threaded downloads; **Media3** for playback.
- Subscription state is checked server-side; the client only caches status. No server authentication was bypassed during recovery.

## 10. Native libraries

- `libnative-lib.so` — JNI `CryptoManager` key/IV/token provider; four ABIs.
- `libdatastore_shared_counter.so` — AndroidX DataStore shared counter.
- No other app-specific `.so` files. Native symbols are not stripped of JNI names, which confirms the purpose.

## 11. Assets and resources

- `assets/` contains four files (fonts/configuration/HTML helper content; no secondary DEX).
- `res/` contains layouts, drawables, animators, fonts, raw audio, XML rules, colors, themes, and localized strings.
- Resource IDs were preserved by rebuilding from Apktool output; 41 resource files whose names began with `$` were renamed to valid `r_*` names and all references updated.

## 12. Security observations for the owner

1. The original signing key is gone; the rebuilt APK cannot update the installed app unless signed with the same key.
2. Embedded third-party keys (TMDB, OneSignal, Firebase client config) are extractable from any APK and should be rotated/restricted.
3. `usesCleartextTraffic="true"` and the permissive extractor hosts are a risk; restrict to HTTPS where possible.
4. No certificate pinning; the custom `X-Secure-Token` scheme is obfuscation, not a substitute for TLS.
5. The app requests `REQUEST_INSTALL_PACKAGES` for in-app updates; keep the update URL pinned to an HTTPS host you control.
6. Server-side subscription and auth checks must remain authoritative; the recovered client is not a security boundary.

## 13. Analysis limitations

- JADX reported 137 decompilation errors; those methods were reconstructed from smali or rewritten. Some synthetic lambdas/bridges were rebuilt by hand.
- The original Gradle files, `google-services.json`, signing config, and CI secrets were not in the APK and cannot be recovered from it.
- No emulator or physical device was available in the recovery environment, so runtime behavior could not be observed.

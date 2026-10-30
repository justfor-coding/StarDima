# Recovered Dependencies

The APK does not contain Gradle metadata. Versions below were chosen to match the APIs observed in smali/JADX and to remain buildable with AGP 8.11.1, compileSdk 36, and JDK 17. Items marked **inferred** are best-fit rather than byte-verified.

## Build toolchain

| Component | Version |
|---|---|
| Android Gradle Plugin | 8.11.1 |
| Gradle | 8.13 (wrapper) |
| JDK | 17 |
| compileSdk / targetSdk | 36 |
| minSdk | 26 |
| Build tools | 36.0.0 |
| Namespace / applicationId | `com.stardima` |
| Version | 1.0.8 (versionCode 1) |
| Java/Kotlin | Java 17 source/target; Kotlin stdlib 2.1.0 |

Repositories: Google Maven, Maven Central, JitPack (`https://jitpack.io`). JCenter is intentionally not used.

## AndroidX / UI

- `androidx.core:core:1.17.0`, `core-ktx:1.17.0`
- `androidx.appcompat:appcompat:1.7.1`, `appcompat-resources:1.7.1`
- `androidx.activity:activity-ktx:1.10.1`
- `androidx.fragment:fragment:1.6.2`, `fragment-ktx:1.6.2`
- `androidx.savedstate:savedstate:1.3.1`, `savedstate-ktx:1.3.1`
- `androidx.lifecycle:lifecycle-runtime/livedata/viewmodel/viewmodel-savedstate/process:2.9.3`
- `androidx.navigation:navigation-fragment:2.9.3`, `navigation-ui:2.9.3`
- `androidx.recyclerview:recyclerview:1.3.2`
- `androidx.viewpager2:viewpager2:1.1.0-beta02`
- `androidx.cardview:cardview:1.0.0`
- `androidx.constraintlayout:constraintlayout:2.2.1`
- `androidx.swiperefreshlayout:swiperefreshlayout:1.1.0`
- `androidx.drawerlayout:drawerlayout:1.1.1`
- `androidx.coordinatorlayout:coordinatorlayout:1.1.0`
- `androidx.palette:palette:1.0.0`
- `androidx.browser:browser:1.9.0`
- `androidx.webkit:webkit:1.15.0`
- `androidx.media:media:1.7.0`
- `androidx.multidex:multidex:2.0.1`
- `androidx.credentials:credentials:1.3.0-beta01`, `credentials-play-services-auth:1.3.0-beta01`
- `androidx.emoji2:emoji2:1.3.0`, `emoji2-views-helper:1.3.0`
- `androidx.work:work-runtime:2.7.0`
- `androidx.profileinstaller:profileinstaller:1.4.0`
- `androidx.datastore:datastore-preferences:1.1.3`
- `com.google.android.material:material:1.12.0`

## Playback

- `androidx.media3:media3-exoplayer:1.6.1`
- `androidx.media3:media3-exoplayer-hls:1.6.1`
- `androidx.media3:media3-exoplayer-dash:1.6.1`
- `androidx.media3:media3-ui:1.6.1`
- `androidx.media3:media3-session:1.6.1`

## Firebase / Google

- Firebase BOM `33.16.0`
- `firebase-auth`, `firebase-database`, `firebase-config`, `firebase-messaging`, `firebase-analytics`
- `com.google.android.gms:play-services-auth:21.3.0`

`google-services.json` was **not** inside the APK and is not committed. Apply the Google Services plugin only after adding the owner's file, or initialize Firebase manually with the recovered project id.

## Networking / serialization

- `com.squareup.retrofit2:retrofit:2.11.0`
- `com.squareup.retrofit2:converter-gson:2.11.0`
- `com.squareup.okhttp3:okhttp:4.12.0`
- `com.google.code.gson:gson:2.11.0`
- `com.google.guava:guava:33.4.8-android`
- `org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0`
- `org.jetbrains.kotlin:kotlin-stdlib:2.1.0`

## App-specific SDKs

| Dependency | Version | Reason |
|---|---|---|
| OneSignal | 4.8.6 | APK references `OneSignalDbContract`, `UserState`, and 4.x shortcut badger APIs; 5.x is source-incompatible. |
| StartApp | 5.2.0 | Ad SDK classes present in smali; version inferred. |
| Unity Ads | 4.15.0 | Listener signatures match the 4.x API; exact original minor version is inferred. |
| Fetch2 | 3.4.1 (`com.github.tonyofrancis.Fetch:fetch2`, `fetch2okhttp`) | JCenter is dead; JitPack provides the same artifact. APK exposes `FetchConfiguration`, `FetchListener`, `Download`. |
| ViewPager indicator | `com.github.zhpanvip:viewpagerindicator:1.2.3` | Custom indicator classes/attrs in resources. |
| Emoji | `com.vanniktech:emoji-*:0.21.0` (transitive via emoji2) | `EmojiPopup`, `EmojiTheming`, `RecentEmojiManager` in APK. |
| Glide | 4.x (transitive/declared) | `GlideApp`/`RequestListener` usages. |
| Lottie | 6.x (inferred) | Lottie animations in assets/layouts. |
| Shimmer | 0.5.0 (inferred) | Shimmer placeholders in layouts. |
| CircleImageView | 3.1.0 (inferred) | Circular avatars. |
| BlurView | 3.x (inferred) | Blurred player/background overlays. |

Where a library was only present transitively, it is not duplicated in `app/build.gradle` unless the app code imports it directly.

## Reconstructed resource/dependency decisions

- **View binding disabled.** Generated `com.stardima.databinding` classes are committed; enabling view binding caused duplicate-resource-ID failures against library layouts.
- **Library attrs pruned.** `res/values/attrs.xml` contains only the app's `SpannedGridLayoutManager` styleable; 1,427 unresolved library attrs were removed because their owning AARs provide them.
- **`$` resource names renamed.** 41 Apktool files with invalid `$` names became `r_*`, with all XML/Java references updated.
- **Manifest namespace.** `package="com.stardima"` removed from the manifest and declared via Gradle `namespace`.

## Not recoverable from the APK

- Original Gradle files and version catalog.
- `google-services.json`, signing keystore, CI secrets.
- Backend source, API credentials, and server-side auth/subscription logic.
- Exact ProGuard/R8 rules (the APK is shrunk but not obfuscated).

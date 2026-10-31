# Advertisement Removal Verification

**APK:** `stardima_mod.apk`  
**SHA-256:** `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`  
**Result:** PASS on static analysis and rendered home surface; full runtime screen sweep BLOCKED

## Static verification

### DEX scan

Every `classes*.dex` was scanned for advertising class descriptors and SDK symbols. The scan covered:

`com/startapp`, `com/unity3d`, `com/applovin`, `com/google/android/gms/ads`, `com/ironsource`, `com/adcolony`, `com/vungle`, `com/facebook/ads`, `com/mopub`, `com/bytedance/sdk/openadsdk`, `com/chartboost`, `com/inmobi`.

Result: **no matches** in any DEX.

The five DEX files are present and readable:

- `classes.dex` (8,883,188 bytes)
- `classes2.dex` (8,846,404 bytes)
- `classes3.dex` (6,900,820 bytes)
- `classes4.dex` (9,454,668 bytes)
- `classes5.dex` (406,348 bytes)

### Manifest scan

The binary manifest was inspected with `aapt2 dump xmltree` and a direct string scan. Results:

- No StartApp provider (`com.stardima.startappinitprovider`) in the modified manifest.
- No Unity, AdMob, AppLovin, ironSource, AdColony, Vungle, MoPub, Pangle, Chartboost, or InMobi components.
- No advertising activities, services, receivers, or providers.
- No `com.google.android.gms.ads` permission or SDK entry.
- Application remains `com.stardima.MyApp`; launcher remains `com.stardima.SplashScreen`; `MainActivity` remains registered.

The manifest string scan returned `no_ad_manifest_strings`.

### Resources and assets

`resources.arsc` is present and parses. No advertising layouts, drawables, ad-viewer assets, or ad configuration strings remain in the modified APK. The native libraries are only `libnative-lib.so` and `libdatastore_shared_counter.so` for the four supported ABIs; no ad SDK native libraries.

### Code paths

`SplashScreen.smali` no longer contains `StartAppSDK`, `StartAppAd`, or any StartApp call. The previous removal left a broken `CryptoManager.decrypt` call; that dead block was removed as part of the startup fix. The ad manager is an inert stub and is not a live SDK entry point.

`MyApp.onCreate` still calls the app's own `AdsManager.getInstance().init(this)`, but that class no longer contains a third-party SDK initialization or ad loader. No advertising network request is constructed by the APK.

## Runtime verification

Runtime window: first fixed launch 07:56–08:07 UTC; second fixed launch 08:16–08:21 UTC.

- No StartApp, Unity Ads, AdMob, AppLovin, ironSource, AdColony, Vungle, MoPub, Pangle, Chartboost, or InMobi initialization appeared in Logcat.
- The only "Advertising" matches were Android Bluetooth LE Advertising Manager lines, unrelated to app advertising.
- The clean home screen contains no banner, interstitial, rewarded, native, or app-open advertisement.
- No empty ad container or reserved banner strip is visible.
- The empty-downloads illustration and bottom navigation occupy the screen normally; there is no layout gap left by removed ads.

Screenshot: [home-screen.png](qa-evidence/home-screen.png).

## Limits

1. The guest had no network route, so an ad SDK could not have loaded a remote creative even if one were present. Absence of a visible ad alone is not treated as proof; the stronger evidence is the complete absence of ad classes/components from the APK.
2. Full navigation to every screen was blocked by repeated SystemUI/framework ANRs and system_server death.
3. Network-level request capture was not possible without a working guest network. Test A11 is therefore NOT TESTED.
4. Test A10 ("all screens verified ad-free at runtime") is BLOCKED. The PASS claims apply only to static removal and the rendered home surface.

## Assessment

| Check | Status |
|---|---|
| Ad DEX classes absent | PASS |
| Ad manifest components absent | PASS |
| Ad permissions absent | PASS |
| Ad resources/assets absent | PASS |
| Ad IDs/config absent | PASS |
| Banner/interstitial/rewarded/native/app-open code absent | PASS |
| Runtime SDK initialization absent | PASS |
| No ads on rendered home | PASS |
| No ad placeholder on rendered home | PASS |
| All screens verified | BLOCKED |
| Network-level ad request check | NOT TESTED |
| Ad removal did not break startup/home | PASS |

The modification has removed the advertising SDK and its UI surface from the shipped APK. It has not been possible to prove every unvisited screen, and that limitation is not represented as a pass.

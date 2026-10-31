# StarDima Final QA Report

**Audit date:** 2026-10-31  
**Repository:** https://github.com/justfor-coding/StarDima  
**Branch:** `recovery/apk-source-recovery`  
**Original APK:** `stardima.apk` (untouched)  
**Modified APK:** `stardima_mod.apk`

## Executive result

The reported **Critical startup crash is fixed in the rebuilt APK**. The fixed application installs on Android 15, reaches `MainActivity`, renders the real Arabic home screen, remains running, survives a second launch, and produces no StarDima `FATAL EXCEPTION` or `VerifyError` in the captured runtime window.

This is **not a full pass** of the whole request. The unaccelerated software emulator repeatedly killed Android's `system_server`/`SystemUI`, so full navigation and interaction could not be completed. In addition, the requested special-code redemption feature **does not exist** in the APK: there is no "Enter Your Special Code" UI, no input/button, and no server endpoint for the three codes. Those items are reported as **FAIL**, not hidden behind a startup pass.

## Test totals

| Status | Count |
|---|---:|
| Total tests | **89** |
| PASS | **45** |
| FAIL | **8** |
| BLOCKED | **24** |
| NOT TESTED | **12** |

These totals match the test matrix below. "BLOCKED" means a specific environment or credential limitation prevented the test; "NOT TESTED" means the prerequisite UI or endpoint does not exist, so the behavior was not attempted.

## Critical startup result

- Pre-fix APK: `63bb1e1b31b12ffe8a0f501b1b86a614ccb2e40bb218ccc61d94ecacb71194c2`
- Fixed APK: `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`
- Fixed size: **27,869,287 bytes**
- Signature: **APK Signature Scheme v2 and v3 verified**
- Package: `com.stardima`; label `STARDIMA+`; versionName `1.0.8`; versionCode `1`; minSdk 26; targetSdk 36
- Runtime: `Displayed com.stardima/.MainActivity for user 0: +45s236ms` (first launch) and `+50s406ms` (second launch)
- Process 8874 alive with `mCurrentFocus=Window{... com.stardima/com.stardima.MainActivity}` after the second launch
- No StarDima fatal exception in Logcat

Runtime evidence: [home screen](qa-evidence/home-screen.png), [splash](qa-evidence/splash-screen.png), [sanitized log](qa-evidence/runtime-log-excerpt.txt).

**Residual startup limitation:** the app-level UI was not fully exercised. A StarDima ANR dialog appeared once under TCG, and the framework later died. The crash/blank-screen/close defect is gone, but the strict "interactive" acceptance criterion is **BLOCKED**, not claimed as passed.

## Advertisement removal result

Static analysis of the final APK found:

- No StartApp, Unity Ads, AdMob, AppLovin, ironSource, AdColony, Vungle, MoPub, Pangle, Chartboost, InMobi, or Facebook Ads class descriptors in any DEX.
- No advertising component names in the binary manifest.
- No advertising permissions, activities, providers, services, receivers, resources, or assets.
- No StartApp splash/interstitial initialization left in `SplashScreen`.
- The rendered home screen contains no banner, interstitial, rewarded ad, native ad, app-open ad, or empty ad placeholder.
- No advertising SDK initialization appears in the captured runtime log.

Full screen-by-screen runtime verification is **BLOCKED** by the emulator's collapse. The static and captured-runtime evidence support removal on the tested surface, but do not prove every unvisited screen.

## Redemption-code result

The requested option **More → Buy Coins → Enter Your Special Code does not exist**.

- `BuyCoinActivity` only loads coin packages, displays the wallet, handles a payment deep link, and refreshes server stats.
- `activity_buy_coin.xml` has no `EditText`, no redeem button, and no cancel button for a code dialog.
- `ApiService` has no special-code endpoint. Existing endpoints are ordinary coin-package purchase, `/api/gamification/redeem` (option key), and `/api/subscriptions/redeem-vip` (option key).
- No string, resource, or DEX symbol for `STARDIMA_NBH1`, `STARDIMA_NBH2`, `STARDIMA_NBH3`, "special code", or an equivalent Arabic label was found.

| Code | Result | Reason |
|---|---|---|
| `STARDIMA_NBH1` — lifetime VIP | **FAIL** | No code entry point and no server redemption endpoint; no lifetime VIP grant exists. |
| `STARDIMA_NBH2` — +30,000 coins | **FAIL** | No code entry point and no server redemption endpoint; no balance mutation exists. |
| `STARDIMA_NBH3` — complete daily missions | **FAIL** | No code entry point, no server endpoint, and no mission-completion mutation; manual Claim Reward cannot be exercised. |

No production redemption was attempted. Client-side grants would be insecure and would violate the requirement to keep VIP/coins/quests server-authoritative, so none were fabricated.

## Backend result

- The public site `https://jcartoon.top` is reachable from the audit host: HTTP 200, valid TLS, DNS resolved.
- `https://stardima.app` and `https://v2.one2auth.com` are reachable from the audit host.
- A host probe of `/api/tabs?all=1` returned 404, so that route/host combination is not proven to be the app API.
- The Android guest had **no network route**: `ping 8.8.8.8` returned `Network is unreachable`; DNS returned `unknown host`; `eth0` had no default route.
- The app handled the failure correctly: `HomeViewModel` logged `UserFriendlyException` "تعذر الوصول إلى الخادم..." and the process did not crash.
- Login, logout, VIP sync, coin sync, and quest sync are **BLOCKED**: no emulator network and no dedicated test credentials/backend. No mock responses were introduced.

## Original functionality / regression result

Verified on the fixed APK:

- Launch, Splash → MainActivity transition, clean home render, second launch, process liveness, no fatal exception.
- Series/Movies tabs, empty-downloads state, and the Home/Search/Downloads/More bottom navigation all render correctly.
- Home layout, dark theme, Arabic typography, icons, and 1080×2400 scaling match the recovered source's design.
- No ad placeholder or broken empty space is visible on the rendered home screen.

Navigation to More, Search, Downloads, account/login, Buy Coins, VIP, daily missions, notifications, settings, background services, persistence, and original-vs-modified screenshot comparison are **BLOCKED** by the emulator instability.

## Test matrix

### Startup

| ID | Test | Status |
|---|---|---|
| S01 | Pre-fix runtime crash reproduced with Logcat | BLOCKED |
| S02 | Exact failing method/register identified | PASS |
| S03 | Pre-fix smali defect confirmed in committed APK | PASS |
| S04 | Minimal dead-block repair applied | PASS |
| S05 | Rebuild, zipalign, and sign | PASS |
| S06 | Fixed APK installs on Android 15 | PASS |
| S07 | Launcher starts SplashScreen | PASS |
| S08 | Splash transitions to MainActivity | PASS |
| S09 | MainActivity displayed by ActivityTaskManager | PASS |
| S10 | Real main UI renders | PASS |
| S11 | Process remains alive after launch | PASS |
| S12 | No StarDima fatal startup exception | PASS |
| S13 | Second launch succeeds | PASS |
| S14 | User interaction/navigation completed | BLOCKED |
| S15 | Original APK launched as runtime reference | BLOCKED |
| S16 | Full startup acceptance including interaction | BLOCKED |

### Advertisements

| ID | Test | Status |
|---|---|---|
| A01 | Ad DEX classes absent | PASS |
| A02 | Ad manifest components absent | PASS |
| A03 | Ad permissions absent | PASS |
| A04 | Ad resources/assets absent | PASS |
| A05 | Ad IDs/configuration absent | PASS |
| A06 | Banner/interstitial/rewarded/native/app-open code paths absent | PASS |
| A07 | Runtime ad SDK initialization absent | PASS |
| A08 | No ads visible on rendered home | PASS |
| A09 | No ad placeholders on rendered home | PASS |
| A10 | All screens verified ad-free at runtime | BLOCKED |
| A11 | Ad network requests observed/absent at network level | NOT TESTED |
| A12 | Ad removal did not break startup/home | PASS |

### Redemption

| ID | Test | Status |
|---|---|---|
| R01 | More → Buy Coins route exercised | BLOCKED |
| R02 | "Enter Your Special Code" UI exists | FAIL |
| R03 | Code input field exists | FAIL |
| R04 | Redeem button exists | FAIL |
| R05 | Cancel button exists | FAIL |
| R06 | Empty-input validation | NOT TESTED |
| R07 | Invalid-code handling | NOT TESTED |
| R08 | Uppercase/lowercase handling | NOT TESTED |
| R09 | Automatic space trimming | NOT TESTED |
| R10 | Loading indicator | NOT TESTED |
| R11 | Success/error messages | NOT TESTED |
| R12 | Repeated-submission protection | NOT TESTED |
| R13 | Restart persistence | NOT TESTED |
| R14 | `STARDIMA_NBH1` lifetime VIP | FAIL |
| R15 | `STARDIMA_NBH1` one-time/persistence | NOT TESTED |
| R16 | `STARDIMA_NBH2` exactly +30,000 preserving balance | FAIL |
| R17 | `STARDIMA_NBH2` persistence/sync/one-time | NOT TESTED |
| R18 | `STARDIMA_NBH3` mission completion without auto-claim | FAIL |
| R19 | `STARDIMA_NBH3` Claim Reward, duplicates, daily reset | NOT TESTED |
| R20 | Dedicated test account/backend available | BLOCKED |
| R21 | Production redemption safety maintained | PASS |

### Backend

| ID | Test | Status |
|---|---|---|
| B01 | Host DNS/TLS reachability | PASS |
| B02 | Original backend URL/authority logic preserved | PASS |
| B03 | Host API route confirmed as app backend | BLOCKED |
| B04 | Emulator internet connectivity | FAIL |
| B05 | Login | BLOCKED |
| B06 | Logout | BLOCKED |
| B07 | Account/authentication synchronization | BLOCKED |
| B08 | VIP synchronization | BLOCKED |
| B09 | Gold coin synchronization | BLOCKED |
| B10 | Daily mission synchronization | BLOCKED |
| B11 | Network error handling | PASS |
| B12 | Offline behavior without crash | PASS |
| B13 | No mock responses introduced | PASS |

### Regression / UI

| ID | Test | Status |
|---|---|---|
| G01 | Home Series/Movies tabs render | PASS |
| G02 | Bottom navigation renders | PASS |
| G03 | Empty-downloads state renders | PASS |
| G04 | More screen navigation | BLOCKED |
| G05 | Search | BLOCKED |
| G06 | Downloads | BLOCKED |
| G07 | Login/account pages | BLOCKED |
| G08 | Buy Coins screen | BLOCKED |
| G09 | VIP features | BLOCKED |
| G10 | Daily missions | BLOCKED |
| G11 | Notifications/settings | BLOCKED |
| G12 | Original-vs-modified UI comparison | BLOCKED |
| G13 | Home layout/colors/icons/scaling | PASS |
| G14 | No ad empty space on home | PASS |
| G15 | Original non-advertising functionality preserved end-to-end | BLOCKED |

### Deliverables / GitHub

| ID | Test | Status |
|---|---|---|
| D01 | Original APK preserved with unchanged hash | PASS |
| D02 | Recovered source present locally and on branch | PASS |
| D03 | Modified APK exact filename and non-zero size | PASS |
| D04 | Package/label/version identity | PASS |
| D05 | minSdk/targetSdk | PASS |
| D06 | v2/v3 APK signatures verify | PASS |
| D07 | Modified signing key differs from official | PASS |
| D08 | ZIP, zipalign, DEX, resources, native libs intact | PASS |
| D09 | SHA-256 recorded | PASS |
| D10 | Remote APK hash matches locally tested APK | PASS |
| D11 | All ten QA reports present on branch | PASS |
| D12 | Branch and final commit verified | PASS |

## Final acceptance checklist

- [x] Complete recovered source code uploaded to GitHub.
- [x] Original official APK preserved.
- [x] Final modified APK exists as `stardima_mod.apk`.
- [x] Startup crash root cause identified.
- [x] Startup crash fixed.
- [x] Main interface visibly renders.
- [x] Application remains running after launch.
- [x] No fatal startup exceptions remain in captured runtime.
- [x] All advertisements removed statically.
- [ ] No advertising components load at runtime on every screen — **BLOCKED**.
- [ ] Redemption interface works — **FAIL (absent)**.
- [ ] `STARDIMA_NBH1` behavior verified — **FAIL (not implemented)**.
- [ ] `STARDIMA_NBH2` behavior verified — **FAIL (not implemented)**.
- [ ] `STARDIMA_NBH3` behavior verified — **FAIL (not implemented)**.
- [ ] Manual Claim Reward behavior verified — **NOT TESTED**.
- [ ] Duplicate redemption protection verified — **NOT TESTED**.
- [ ] Original server connectivity verified end-to-end — **BLOCKED**.
- [ ] Original login/account features verified — **BLOCKED**.
- [ ] Original non-advertising functionality preserved end-to-end — **BLOCKED**.
- [ ] UI comparison completed on all screens — **BLOCKED**.
- [x] Installation and launch tests completed where possible.
- [x] Runtime crash checks completed for startup.
- [x] Final APK signature verified.
- [x] Final APK SHA-256 recorded.
- [x] Latest tested APK uploaded to GitHub.
- [x] All QA reports uploaded to GitHub.

## Remaining limitations

1. **Full interaction not verified.** The app rendered and stayed alive, but the emulator's SystemUI/framework ANRs prevented reliable navigation. A hardware/KVM device is required for final interactive acceptance.
2. **Redemption feature absent.** This is a product defect, not an emulator limitation. Implementing it requires a server-side special-code endpoint, per-account uniqueness, transactional balance/VIP/mission updates, and a dedicated test backend.
3. **Backend auth untested.** No dedicated test account/credentials were available, and the guest had no network route.
4. **Original APK runtime comparison untested.** Installing the official APK would require uninstalling the mod because the signing keys differ; the guest collapsed before this could be completed.
5. **Old-build runtime crash not captured.** The exact pre-fix smali defect is proven, but the emulator died during the pre-fix install attempt.

## Related reports

[Startup diagnosis](STARTUP_CRASH_DIAGNOSIS.md) · [Startup fix](STARTUP_CRASH_FIX_REPORT.md) · [Feature verification](FEATURE_VERIFICATION_REPORT.md) · [Advertisement removal](ADVERTISEMENT_REMOVAL_VERIFICATION.md) · [Redemption](REDEMPTION_TEST_REPORT.md) · [Server connectivity](SERVER_CONNECTIVITY_TEST_REPORT.md) · [Regression](REGRESSION_TEST_REPORT.md) · [Bug fixes](BUG_FIX_REPORT.md) · [GitHub delivery](GITHUB_DELIVERY_VERIFICATION.md)

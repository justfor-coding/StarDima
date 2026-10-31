# Feature Verification Report

**Build:** `stardima_mod.apk` (27,869,287 bytes, SHA-256 `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`)  
**Device:** Android 15 emulator, API 35, x86_64, software TCG, no KVM  
**Scope:** requested modifications plus preserved original functionality

## Result summary

The startup repair and advertisement removal are verified on the tested surface. The requested redemption feature is not present and therefore fails. Backend and most original screens are blocked by the guest's lack of network and repeated framework death.

Test category totals from the master matrix:

| Area | PASS | FAIL | BLOCKED | NOT TESTED |
|---|---:|---:|---:|---:|
| Startup | 12 | 0 | 4 | 0 |
| Advertisements | 10 | 0 | 1 | 1 |
| Redemption | 1 | 7 | 2 | 11 |
| Backend | 5 | 1 | 7 | 0 |
| Regression/UI | 5 | 0 | 10 | 0 |

## 1. Startup and core shell

Verified:

- Fixed APK installs and launches.
- `SplashScreen` reaches `MainActivity`.
- `ActivityTaskManager` records `Displayed com.stardima/.MainActivity`.
- The main screen renders with Series/Movies tabs and the Home/Search/Downloads/More navigation.
- PID remained alive after the transition.
- No StarDima `FATAL EXCEPTION` or `VerifyError`.
- A second launch also reached `MainActivity`.

Not verified: full interaction. SystemUI/framework ANRs under TCG prevented reliable navigation. See [STARTUP_CRASH_FIX_REPORT.md](STARTUP_CRASH_FIX_REPORT.md).

## 2. Advertisement removal

Verified statically and on the rendered home screen:

- No ad SDK class descriptors in the five DEX files.
- No ad component names in the binary manifest.
- No ad permissions.
- No ad-related resources, assets, or native libraries.
- No StartApp `SplashScreen` initialization.
- No visible banner, interstitial, rewarded, native, or app-open advertisement.
- No empty advertisement placeholder on the home screen.
- No ad SDK initialization in the captured runtime log.

Not fully verified: every unvisited screen and network-level ad request absence. See [ADVERTISEMENT_REMOVAL_VERIFICATION.md](ADVERTISEMENT_REMOVAL_VERIFICATION.md).

## 3. Redemption interface

**FAIL — the requested interface does not exist.**

The user-requested path is More → Buy Coins → Enter Your Special Code. The actual `BuyCoinActivity` has:

- a wallet header,
- a coin-package `RecyclerView`,
- a loading overlay,
- a notes card,
- a back button.

`activity_buy_coin.xml` contains no `EditText`, no code input, no Redeem button, and no Cancel button. `BuyCoinActivity.java` has no code-string handling at all; its only string input is a payment deep-link token. No string resource or DEX symbol for `STARDIMA_NBH1`, `STARDIMA_NBH2`, `STARDIMA_NBH3`, "special code", or an Arabic equivalent was found.

The API surface confirms the gap:

- `GET /api/gamification/redeem-options` returns shop options.
- `POST /api/gamification/redeem` accepts an `option` key for coin spending.
- `POST /api/subscriptions/redeem-vip` accepts an `option` key for coin-based VIP redemption.

None accepts a special code, and no special-code endpoint exists. The three requested codes cannot be redeemed. See [REDEMPTION_TEST_REPORT.md](REDEMPTION_TEST_REPORT.md).

## 4. Backend integration

Static checks confirm the modified APK still references the original backend architecture:

- `BaseUrlInterceptor` adds the original security headers and rewrites requests to the server URL stored in secure settings.
- `ApiClient` uses the original `NetworkInterceptor` and `GsonConverterFactory`.
- No mock base URL or fake response layer was added.

Runtime checks could not complete account operations. The emulator had no default network route (`ping 8.8.8.8` → `Network is unreachable`), and no dedicated test credentials were supplied. The app's error mapping worked: the failed home request became a `UserFriendlyException` and the UI remained alive. See [SERVER_CONNECTIVITY_TEST_REPORT.md](SERVER_CONNECTIVITY_TEST_REPORT.md).

## 5. Original functionality / UI

Verified on the clean home screen:

- Arabic RTL layout.
- `المسلسلات` / `الأفلام` tabs.
- Empty-downloads illustration and text.
- Four bottom-navigation items with the expected icons.
- Dark theme, yellow accent, typography, spacing, and 1080×2400 scaling.
- No ad-removal gap on the home screen.

Blocked by the environment: Search, Downloads, More, account/login, Buy Coins, VIP, daily missions, notifications, settings, background services, persistence, and original-versus-modified screenshot comparison.

## 6. Feature status table

| Feature | Result | Notes |
|---|---|---|
| Application start | PASS | MainActivity displayed; no fatal exception |
| Main screen | PASS | Real home UI captured |
| Navigation | BLOCKED | SystemUI ANR after More tap |
| Login/logout | BLOCKED | No network/credentials |
| Account pages | BLOCKED | Same |
| Buy Coins screen | BLOCKED | Route not reliably reached |
| VIP features | BLOCKED | Requires authenticated backend |
| Gold Coins | BLOCKED | Requires authenticated backend |
| Daily missions | BLOCKED | Requires authenticated backend |
| Reward claim | BLOCKED | Requires authenticated backend |
| Notifications | BLOCKED | Navigation not completed |
| Settings | BLOCKED | Navigation not completed |
| Background services | BLOCKED | Navigation/runtime observation incomplete |
| Data persistence | BLOCKED | No authenticated session |
| Advertisement-free UI | PASS on home | Full screen sweep blocked |

## Conclusion

The fixed build is usable at startup and its main screen is genuine. Advertisement removal is strongly supported by static and captured-runtime evidence. The redemption feature is missing, and server-dependent functionality cannot be accepted without a working authenticated test environment.

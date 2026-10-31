# Regression Test Report

**Build:** `stardima_mod.apk` (SHA-256 `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`)  
**Reference:** original `stardima.apk` (SHA-256 `7e8f9fc8acf2d1eaf6c2bbb3686c391feb0c2a9bcd2751f0f95ddac0edb9a35e`) and recovered source  
**Result:** startup/home regression repaired; full regression sweep BLOCKED by emulator instability

## What was compared

### Identity and manifest

| Property | Original | Modified |
|---|---|---|
| Package | `com.stardima` | `com.stardima` |
| Label | `STARDIMA+` | `STARDIMA+` |
| versionName | `1.0.8` | `1.0.8` |
| versionCode | 1 | 1 |
| Launcher | `com.stardima.SplashScreen` | `com.stardima.SplashScreen` |
| Application class | `com.stardima.MyApp` | `com.stardima.MyApp` |
| minSdk | 26 | 26 |
| targetSdk | 36 | 36 |

The modified manifest retains the original non-advertising activities, providers, services, and receivers. Only advertising components and permissions were removed.

### Startup path

The modifier's StartApp initialization was removed from `SplashScreen`, and the orphaned `CryptoManager.decrypt(p1)` call was removed as a crash repair. The normal path remains:

`onCreate` → prohibited-app check → environment check → notification permission → hide system bars → `x()` → network check → `MainActivity`.

The fix did not disable the environment guard, authentication, server checks, or navigation.

## Runtime regression result

### Verified PASS

- Fixed APK installs successfully.
- Launcher starts `SplashScreen`.
- `SplashScreen` transitions to `MainActivity`.
- `MainActivity` is displayed and focused.
- Main UI renders: Arabic RTL, Series/Movies tabs, empty-downloads state, four bottom-nav items.
- Process remains alive after the transition.
- Second launch reaches `MainActivity` again.
- No StarDima `FATAL EXCEPTION` or `VerifyError`.
- No advertisement banner or placeholder is visible on home.
- Network failure is handled gracefully and does not crash the app.

Screenshots: [home-screen.png](qa-evidence/home-screen.png), [splash-screen.png](qa-evidence/splash-screen.png).

### BLOCKED

The following could not be exercised reliably because the unaccelerated emulator repeatedly ANR'd SystemUI and killed `system_server`:

- More screen
- Search
- Downloads
- Login/logout and account pages
- Buy Coins
- VIP features
- Daily missions and Claim Reward
- Notifications
- Settings
- Background services
- Persistence across restart
- Original-versus-modified screenshot comparison on every screen

The More tap was sent while `MainActivity` was focused, but a SystemUI ANR dialog appeared before the destination could be captured. This is not evidence that More is broken; it is evidence that the guest could not complete the navigation.

## UI comparison

### Observed on home

The home screen matches the recovered source's intended design:

- black background with yellow accent
- white pill-shaped Series/Movies selector, RTL order
- empty-downloads illustration (folder with sad face and person)
- Arabic empty-state text
- bottom navigation with Home/Search/Downloads/More icons
- correct 1080×2400 scaling

No blank strip, ad container, or broken layout remains where the removed advertisement used to be.

### Not observed

The original APK could not be launched for side-by-side runtime comparison because the modified APK uses a different signing key and the guest collapsed before the uninstall/reinstall sequence could complete. That comparison is **BLOCKED**, not passed.

## Regression assessment

| Area | Result |
|---|---|
| Startup | PASS (crash eliminated) |
| Main screen | PASS |
| Navigation | BLOCKED |
| Authentication | BLOCKED |
| Account pages | BLOCKED |
| Buy Coins | BLOCKED |
| VIP/coins/missions | BLOCKED |
| Notifications/settings | BLOCKED |
| Persistence | BLOCKED |
| Layout/home visual | PASS |
| Original-vs-modified full UI diff | BLOCKED |

No regression was observed in the tested startup/home surface. No claim is made that untested features are unaffected. The only proven regression introduced by the previous ad removal was the startup crash, and it is fixed.

# Bug Fix Report

**Build under test:** `stardima_mod.apk`  
**Final hash:** `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`

## Bug list

### BUG-001 — Critical — Startup crash / blank screen then close

| Field | Detail |
|---|---|
| Affected feature | Application startup, `SplashScreen.onCreate` |
| Severity | Critical |
| Reproduction | Install the pre-fix APK and tap the launcher icon. The app flashes blank for ~0.25 s, then closes; Android reports repeated stopping. |
| Root cause | The ad-removal edit deleted the StartApp key string and SDK calls but left `invoke-static {p1}, CryptoManager.decrypt(String)`. `p1` was the `int` result of `EnvironmentGuardian.isCompromised()`, producing a DEX verifier/type failure. |
| Fix | Removed the entire dead block: the orphaned `decrypt`, its `move-result`, and the unused constant. Left the original environment check, notification permission, system-bar hiding, and navigation path intact. |
| Rebuild | Apktool build, zipalign, v2/v3 signing. |
| Retest | Fixed APK installs; first launch reached `MainActivity` (+45s236ms); second launch reached it again (+50s406ms); process alive; clean home UI; no StarDima fatal exception. |
| Status | **FIXED** (startup crash); full interaction retest BLOCKED by emulator |

Evidence: [STARTUP_CRASH_DIAGNOSIS.md](STARTUP_CRASH_DIAGNOSIS.md), [STARTUP_CRASH_FIX_REPORT.md](STARTUP_CRASH_FIX_REPORT.md), [pre-fix smali](qa-evidence/pre-fix-splash-smali.txt), [fixed smali](qa-evidence/fixed-splash-smali.txt).

### BUG-002 — High — Special-code redemption feature absent

| Field | Detail |
|---|---|
| Affected feature | More → Buy Coins → Enter Your Special Code; `STARDIMA_NBH1/2/3` |
| Severity | High |
| Reproduction | Inspect `BuyCoinActivity`, `activity_buy_coin.xml`, `ApiService`, and all DEX/resources. There is no code input, Redeem/Cancel button, string, or endpoint. |
| Root cause | The feature was never implemented. The wallet screen only handles coin packages and a payment deep link. No server-side special-code service exists in the repository. |
| Fix | **Not applied.** A client-only grant would be forgeable and would fake server-authoritative VIP/coins/missions. A correct fix requires server work, a uniqueness constraint, and a test backend. |
| Retest | Not possible; UI is absent. |
| Status | **OPEN / FAIL** |

Evidence: [REDEMPTION_TEST_REPORT.md](REDEMPTION_TEST_REPORT.md).

### BUG-003 — Medium — Full UI interaction unverified under software emulation

| Field | Detail |
|---|---|
| Affected feature | Navigation and end-to-end runtime verification |
| Severity | Medium (test limitation; not proven app defect) |
| Reproduction | Run the API 35 emulator with `-accel off` because `/dev/kvm` is inaccessible. SystemUI/Pixel Launcher ANR; `system_server` dies with `DeadSystemException`. |
| Root cause | No KVM permission and no physical Android 15 device. TCG emulation is too slow for reliable UI interaction. |
| Fix | Not a code fix; requires hardware/KVM or a physical device. |
| Retest | Startup/home verified twice; deeper navigation blocked. |
| Status | **BLOCKED** |

### BUG-004 — Medium — Android guest has no network route

| Field | Detail |
|---|---|
| Affected feature | Backend/login/VIP/coin/quest runtime tests |
| Severity | Medium (environment) |
| Reproduction | `ping 8.8.8.8` → `Network is unreachable`; DNS → `unknown host`; `eth0` has no default/policy route; ConnectivityService has no validated active network. |
| Root cause | Emulator networking failed under the headless TCG configuration. Manual root static addressing did not restore Android's per-network routing/DNS. |
| Fix | Not applied; not an APK defect. |
| Retest | App error handling passed (friendly error, no crash); backend operations blocked. |
| Status | **BLOCKED** |

### BUG-005 — Low — Pre-fix runtime crash not captured

| Field | Detail |
|---|---|
| Affected feature | Diagnostic reproduction |
| Severity | Low (root cause proven statically) |
| Reproduction | Pre-fix install attempt returned `cmd: Can't find service: package` because `system_server` had died. |
| Root cause | Emulator instability, not the APK. |
| Fix | Not applicable; exact pre-fix smali defect is preserved and explained. |
| Retest | Static evidence PASS; Logcat reproduction BLOCKED. |
| Status | **BLOCKED** |

### BUG-006 — Low — Original APK runtime comparison not completed

| Field | Detail |
|---|---|
| Affected feature | Behavioral/UI reference comparison |
| Severity | Low |
| Reproduction | The official APK uses a different signer (`CN=anass`) than the mod (`CN=StarDima Mod`); installing it requires uninstalling the mod. The guest collapsed before the sequence completed. |
| Root cause | Signature mismatch plus emulator instability. |
| Fix | Not applicable; static identity/manifest comparison completed. |
| Retest | Runtime comparison BLOCKED. |
| Status | **BLOCKED** |

## Fix verification summary

| Bug | Severity | Status |
|---|---|---|
| BUG-001 startup crash | Critical | Fixed; startup verified |
| BUG-002 special codes absent | High | Open / FAIL |
| BUG-003 interaction environment | Medium | Blocked |
| BUG-004 guest networking | Medium | Blocked |
| BUG-005 pre-fix Logcat repro | Low | Blocked |
| BUG-006 original runtime compare | Low | Blocked |

The project must not be declared fully successful while BUG-002 remains open and BUG-003 prevents interactive acceptance.

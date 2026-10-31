# GitHub Delivery Verification

**Repository:** https://github.com/justfor-coding/StarDima  
**Branch:** `recovery/apk-source-recovery`  
**Verified code/report commit:** `7db0a2b7c277a7ddd9c3443ac45fa3bf3ace21b3`  
**Verification method:** authenticated `cloud_git fetch` of the branch, followed by inspection of `FETCH_HEAD` (not assumed from a prior upload)

## Remote verification result

| Item | Verified value | Status |
|---|---|---|
| Branch exists remotely | `recovery/apk-source-recovery` at `7db0a2b` | PASS |
| Recovered source files | 2,566 | PASS |
| Recovered Java files | 462 | PASS |
| Modified APK present | `stardima_mod.apk` | PASS |
| Modified APK size | 27,869,287 bytes | PASS |
| Modified APK SHA-256 | `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2` | PASS |
| Locally tested APK hash matches remote | Yes, byte-for-byte hash match | PASS |
| Original APK present | `stardima.apk` | PASS |
| Original APK size | 28,371,076 bytes | PASS |
| Original APK SHA-256 | `7e8f9fc8acf2d1eaf6c2bbb3686c391feb0c2a9bcd2751f0f95ddac0edb9a35e` | PASS |
| Original APK unchanged | Hash equals the pre-audit reference | PASS |
| QA evidence directory | `qa-evidence/` with two screenshots, two smali excerpts, runtime log | PASS |
| Reports present | Nine reports verified at `7db0a2b`; this is the tenth, added in the final delivery commit | PASS |

## Commit history

```text
7db0a2b Fix StarDima startup verifier crash and add QA evidence
820c7a0 Add ad-free StarDima build and modification report
aa9ada2 Recover StarDima Android project from the surviving APK
```

`7db0a2b` contains:

- the rebuilt/signed `stardima_mod.apk`
- the nine QA reports listed below
- `qa-evidence/home-screen.png`
- `qa-evidence/splash-screen.png`
- `qa-evidence/pre-fix-splash-smali.txt`
- `qa-evidence/fixed-splash-smali.txt`
- `qa-evidence/runtime-log-excerpt.txt`

This report is the tenth file and is committed immediately after `7db0a2b` on the same branch. The APK was not rebuilt after `7db0a2b`; its remote hash therefore remains the tested hash.

## Required reports

| Report | Remote status at `7db0a2b` |
|---|---|
| `FINAL_QA_REPORT.md` | PRESENT |
| `STARTUP_CRASH_DIAGNOSIS.md` | PRESENT |
| `STARTUP_CRASH_FIX_REPORT.md` | PRESENT |
| `FEATURE_VERIFICATION_REPORT.md` | PRESENT |
| `ADVERTISEMENT_REMOVAL_VERIFICATION.md` | PRESENT |
| `REDEMPTION_TEST_REPORT.md` | PRESENT |
| `SERVER_CONNECTIVITY_TEST_REPORT.md` | PRESENT |
| `REGRESSION_TEST_REPORT.md` | PRESENT |
| `BUG_FIX_REPORT.md` | PRESENT |
| `GITHUB_DELIVERY_VERIFICATION.md` | This file; final delivery commit |

## Direct repository links

- [Modified APK](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/stardima_mod.apk)
- [Original APK](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/stardima.apk)
- [Final QA report](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/FINAL_QA_REPORT.md)
- [Startup diagnosis](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/STARTUP_CRASH_DIAGNOSIS.md)
- [Startup fix](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/STARTUP_CRASH_FIX_REPORT.md)
- [Feature verification](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/FEATURE_VERIFICATION_REPORT.md)
- [Advertisement removal](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/ADVERTISEMENT_REMOVAL_VERIFICATION.md)
- [Redemption](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/REDEMPTION_TEST_REPORT.md)
- [Server connectivity](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/SERVER_CONNECTIVITY_TEST_REPORT.md)
- [Regression](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/REGRESSION_TEST_REPORT.md)
- [Bug fixes](https://github.com/justfor-coding/StarDima/blob/recovery/apk-source-recovery/BUG_FIX_REPORT.md)
- [Recovered source](https://github.com/justfor-coding/StarDima/tree/recovery/apk-source-recovery/recovered-source)

The repository is private; the links above require the repository owner's authenticated GitHub session. The audit host verified the contents through the authenticated Git remote, not through anonymous HTTP.

## APK identity and signature

| Property | Value |
|---|---|
| Package | `com.stardima` |
| Label | `STARDIMA+` |
| versionName | `1.0.8` |
| versionCode | 1 |
| minSdk | 26 |
| targetSdk | 36 |
| Signing | APK Signature Scheme v2 and v3 verified |
| Signer DN | `CN=StarDima Mod, O=StarDima, C=US` |
| Signer SHA-256 | `38c2fc97fcce968c95727372770e6c4a16431408eca170022c40b55632428e50` |

The official APK signer is different (`CN=anass`, certificate SHA-256 `4fd5acc76083b90a722b1bebbe00859d2c459e079496c13430565dde83d3c5d6`). The modified APK therefore cannot be installed alongside the official APK; the official app must be uninstalled first. The audit did not uninstall a user's production app or touch production data.

## Delivery status

**PASS for delivery:** the exact tested APK and nine reports are on the intended remote branch, and the remote hash matches the local hash. This report is the tenth required report in the final delivery commit.

**Not a full product pass:** the special-code feature is absent (FAIL), the authenticated backend/regression sweep is blocked by guest networking and missing credentials, and full interactive acceptance is blocked by the unaccelerated emulator.

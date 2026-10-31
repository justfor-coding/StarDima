# Startup Crash Diagnosis

**Severity:** Critical  
**Affected build:** pre-fix `stardima_mod.apk` (SHA-256 `63bb1e1b31b12ffe8a0f501b1b86a614ccb2e40bb218ccc61d94ecacb71194c2`)  
**Fixed build:** `stardima_mod.apk` (SHA-256 `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`)  
**Result:** root cause identified and fixed

## Reported symptom

Tapping STARDIMA+ opened a blank screen for roughly 0.25 seconds, then the app closed. Android reported "STARDIMA+ s'arrête systématiquement" (StarDima+ keeps stopping). This is the classic signature of an exception during `Activity` creation, before the first frame can be drawn.

## Reproduction status

A real pre-fix Logcat capture was attempted on the Android 15 emulator. The install failed with `cmd: Can't find service: package` because the software-emulated guest's `system_server` died again. Therefore the **pre-fix runtime reproduction is BLOCKED** by the test environment.

The defect itself is nevertheless proven from the committed pre-fix APK's decompiled `onCreate`, not from speculation:

- [Pre-fix smali excerpt](qa-evidence/pre-fix-splash-smali.txt)
- [Fixed smali excerpt](qa-evidence/fixed-splash-smali.txt)

## Exact root cause

`SplashScreen.onCreate` performed an environment check:

```smali
invoke-static {p0}, Lcom/stardima/SplashScreen$EnvironmentGuardian;->isCompromised(Landroid/content/Context;)Z
move-result p1
if-eqz p1, :cond_1
...
:cond_1
invoke-direct {p0}, Lcom/stardima/SplashScreen;->requestNotificationPermission()V
```

At `:cond_1`, `p1` contains the **boolean/int result** of `isCompromised()` (0 or 1).

The earlier advertisement-removal edit deleted the encrypted StartApp application ID and the StartApp calls, but left this orphan:

```smali
.line 132
invoke-static {p1}, Lcom/stardima/ui/tools/CryptoManager;->decrypt(Ljava/lang/String;)Ljava/lang/String;
move-result-object p1
```

`CryptoManager.decrypt` requires a `String` reference. `p1` is an `int` at that point. That is an invalid register type in a verified DEX method. ART rejects the method during verification/class initialization, so `SplashScreen` never completes `onCreate`; the process is torn down before a frame appears. This matches the reported blank flash and immediate close.

The pre-fix APK also contains no `com.startapp` class descriptors, so even a repaired register would still have had an unresolvable StartApp call. The correct repair is to remove the entire dead block, not to feed it a fake string.

## Why this is the advertisement-removal regression

The original recovered source contains the normal sequence:

```java
StartAppSDK.init(this, CryptoManager.decrypt("0IgoeoIh9HDQIQY9YMgyjQ=="), true);
StartAppAd.disableAutoInterstitial();
StartAppAd.disableSplash();
```

The previous removal deleted the `const-string` that supplied the StartApp key, plus the SDK classes, but left the `decrypt` invocation and its `move-result`. The resulting method is internally inconsistent. This is a code-flow/type error introduced by the removal, not a server, resource, manifest, or native-library problem.

## What was ruled out

- **Manifest/application class:** `com.stardima.MyApp` and launcher `com.stardima.SplashScreen` are present and unchanged.
- **Missing ad classes:** the pre-fix DEX already had no StartApp classes; the leftover call could not resolve even if the register type were valid.
- **Native libraries:** all four ABI `libnative-lib.so` files are present and stored uncompressed.
- **Resources:** `resources.arsc` is present and the APK passes ZIP integrity and `aapt2` parsing.
- **Signing:** the pre-fix and fixed APKs both verify; a signature failure would not produce a 0.25-second in-app crash.
- **Multidex:** all five DEX files are present; the failure is a single-method verifier error.
- **Backend:** the app fails at the environment-check path before any network call, so backend availability cannot cause this crash.
- **SDK level:** minSdk 26 / targetSdk 36 is unchanged; the failing instruction is invalid on every ART version.

## Evidence chain

1. Pre-fix APK committed at `820c7a0` and extracted locally; hash confirmed `63bb1e...`.
2. `SplashScreen.smali` decompiled with Apktool. The method's register state was traced from `move-result p1` through the orphaned `decrypt` call.
3. The exact old block is preserved in [pre-fix-splash-smali.txt](qa-evidence/pre-fix-splash-smali.txt).
4. The fixed block is preserved in [fixed-splash-smali.txt](qa-evidence/fixed-splash-smali.txt).
5. After repair, the app installs and reaches `MainActivity` with no `VerifyError`; see [runtime-log-excerpt.txt](qa-evidence/runtime-log-excerpt.txt).

## Conclusion

**Root cause: deleting the StartApp key string and SDK calls without deleting the dependent `CryptoManager.decrypt(p1)` left `p1` typed as an `int` where a `String` is required, producing a DEX verifier failure in `SplashScreen.onCreate`.**

The fix is the smallest correct change: remove the entire dead statement and its result, leaving the normal `requestNotificationPermission()` → `hideSystemBars()` → `x()` → `MainActivity` path intact.

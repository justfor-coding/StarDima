# Startup Crash Fix Report

**Status:** Critical crash fixed; full interactive acceptance BLOCKED by emulator instability  
**Fixed APK:** `stardima_mod.apk`  
**Size:** 27,869,287 bytes  
**SHA-256:** `732a0fc78a1fb15b3d77504165504c5f18b5c07b2e7a59ff2cb531a21df8ebc2`

## Repair applied

File: `apk-work/mod/smali_classes3/com/stardima/SplashScreen.smali`  
Method: `protected onCreate(Landroid/os/Bundle;)V`

The previous ad-removal edit left this dead block after the environment check:

```smali
.line 132
invoke-static {p1}, Lcom/stardima/ui/tools/CryptoManager;->decrypt(Ljava/lang/String;)Ljava/lang/String;
move-result-object p1
const/4 v0, 0x1
.line 133
.line 134
.line 135
.line 137
```

`p1` was the integer result of `EnvironmentGuardian.isCompromised()`. The repair removed the orphaned `decrypt`, its `move-result`, and the now-unused constant. The method now flows directly:

```smali
.line 132

.line 137
invoke-direct {p0}, Lcom/stardima/SplashScreen;->hideSystemBars()V
.line 138
invoke-direct {p0}, Lcom/stardima/SplashScreen;->x()V
return-void
```

No other startup component was disabled, no exception was swallowed, and no authentication or core initialization was bypassed. The normal `requestNotificationPermission()` and `MainActivity` navigation remain.

Exact before/after evidence: [pre-fix smali](qa-evidence/pre-fix-splash-smali.txt) and [fixed smali](qa-evidence/fixed-splash-smali.txt).

## Rebuild and signing

```text
java -jar $HOME/tools/apktool.jar b apk-work/mod -o apk-work/unsigned.apk
zipalign -f -p 4 apk-work/unsigned.apk apk-work/aligned.apk
apksigner sign --ks $HOME/work/stardima-mod.keystore --ks-key-alias stardima-mod \
  --out stardima_mod.apk apk-work/aligned.apk
```

Verification results:

- Apktool build: exit 0
- `zipalign -c -v 4`: `Verification successful`
- `unzip -t`: `No errors detected`
- `apksigner verify --verbose --print-certs`: `Verifies`; v2 true; v3 true
- Package: `com.stardima`
- Label: `STARDIMA+`
- Version: `1.0.8` (versionCode 1)
- minSdk 26 / targetSdk 36
- Native libraries present for arm64-v8a, armeabi-v7a, x86, x86_64

## Runtime verification

Device: Android 15 emulator, API 35, x86_64, software TCG (`-accel off`) because `/dev/kvm` was unavailable. This environment is extremely slow and unstable, but it produced real Android runtime evidence.

### First launch

- Install: `Success` after 64,271 ms
- `am start -W`: reported timeout after 56,929 ms, but ActivityManager recorded the launch
- Process: PID 5071 alive
- `ActivityTaskManager: Displayed com.stardima/.MainActivity for user 0: +45s236ms`
- No StarDima `FATAL EXCEPTION` or `VerifyError`
- Screenshot showed the Arabic home UI behind a Pixel Launcher ANR dialog

### Second launch

- Process: PID 8874 alive
- `mCurrentFocus=Window{... com.stardima/com.stardima.MainActivity}`
- `topResumedActivity=com.stardima/.MainActivity`
- `Displayed com.stardima/.MainActivity for user 0: +50s406ms`
- Clean home screenshot captured after the splash transition: [home-screen.png](qa-evidence/home-screen.png)
- No StarDima fatal exception in the captured log

The app's home screen visibly rendered:

- Top tabs: `المسلسلات` (Series) and `الأفلام` (Movies)
- Empty-downloads illustration and `لا توجد تحميلات هنا`
- Bottom navigation: `الرئيسية`, `بحث`, `تحميلات`, `المزيد`
- No advertisement banner or placeholder

### Network error, not a crash

The guest had no usable network route, so the home data request failed:

```text
HomeViewModel: com.stardima.network.UserFriendlyException:
تعذر الوصول إلى الخادم، يرجى التحقق من اتصال الإنترنت والمحاولة لاحقاً.
```

The app remained open and rendered its empty state. This is correct error-handling behavior, not a startup failure.

## What is still blocked

The strict acceptance criterion "the user can interact with the interface" is **not fully proven**:

- A StarDima ANR dialog appeared at 08:03 under TCG while the main thread was still verifying/loading heavy dependencies.
- The emulator's `system_server` died at 08:07 with `DeadSystemException` across system processes.
- SystemUI and Pixel Launcher repeatedly ANR'd.
- A tap on the More navigation item was delivered, but SystemUI ANR'd before the destination could be captured.

These are environment failures caused by unaccelerated emulation, not StarDima `FATAL EXCEPTION`s. They still prevent a claim of full interaction. A KVM-enabled emulator or physical Android 15 device is required for final interactive acceptance.

## Acceptance assessment

| Criterion | Result |
|---|---|
| App launches | PASS |
| Blank-screen-and-close behavior eliminated | PASS |
| Main interface visible | PASS |
| App remains running | PASS |
| No fatal startup exception | PASS |
| Interaction with all navigation | BLOCKED |
| Original initialization preserved | PASS for startup path; navigation untested |

The Critical crash is repaired. The application is no longer unusable at startup, but the project is not declared fully successful because interaction and the missing redemption feature remain unresolved.

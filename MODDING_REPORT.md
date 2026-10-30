# StarDima Modified APK Report

## 1. Source upload (completed first)

- Repository: `justfor-coding/StarDima` (the connected private repository; the URL in the request used `just-for-coding`, which is not the configured remote).
- Branch: `recovery/apk-source-recovery`.
- Source commit: `aa9ada2` — `Recover StarDima Android project from the surviving APK`.
- Path: `recovered-source/`.
- Contents: 2,566 committed files, including 462 Java files, 277 layouts, 1,085 drawables, the decoded manifest, assets, four-ABI JNI libraries, Gradle files, and the recovery reports.
- Build caches (`.gradle/`, `build/`), `local.properties`, logs, keystores and credentials are not committed.
- The source was uploaded before any APK modification. `recovered-source/` was not changed afterward.

## 2. Original APK

- Used as the only modification base: `stardima.apk`.
- Size: 28,371,076 bytes.
- SHA-256: `7e8f9fc8acf2d1eaf6c2bbb3686c391feb0c2a9bcd2751f0f95ddac0edb9a35e`.
- The original file was not edited, overwritten, re-signed or deleted.

## 3. Advertisement removal

Removed from the decoded APK:

- Unity Ads and StartApp smali packages: 818 class files across the multidex tree.
- All StartApp manifest components: init provider, consent activity, list activity, overlay activity, two services, and boot receiver.
- All Unity Ads manifest activities and the Unity `AdsSdkInitializer` startup entry.
- Advertising permissions: `com.google.android.gms.permission.AD_ID`, `ACCESS_ADSERVICES_TOPICS`, `ACCESS_ADSERVICES_ATTRIBUTION`.
- Unity ad-viewer assets (`assets/ad-viewer/`).
- StartApp initialization and auto-interstitial/splash calls in the splash activity.
- The original `AdsManager` implementation was replaced with an inert compatibility stub. `showInterstitial(activity, action)` runs the supplied action immediately, so existing navigation and watch/download flows are not blocked.

Verification against the rebuilt APK:

- No `com.startapp` or `com.unity3d` class descriptors in any DEX.
- No StartApp or Unity components in the manifest.
- No advertising permissions.
- No ad-viewer assets.
- No ad SDK resource identifiers found by `aapt2 dump resources`.

## 4. Redemption feature: blocked by server authority

The recovered client shows that VIP, coin balances, daily quests and rewards are server-authoritative:

- `GET /api/quests` returns daily quest progress.
- `POST /api/quests/claim` (via `claimQuestReward`) claims a server-side reward.
- `POST /api/gamification/redeem` exchanges coins using a server-defined option key.
- `POST /api/subscriptions/redeem-vip` activates VIP using server-defined options and the account token.
- Coin purchases are verified through the payment backend and synchronized server-side.

There is **no special-code or promo-code endpoint** in the recovered client, and no recovered backend source. The three requested codes (`STARDIMA_NBH1`, `STARDIMA_NBH2`, `STARDIMA_NBH3`) cannot be made authoritative by editing the APK. A client-side patch could only display a fake local VIP flag, fake local coins, or fake quest progress; the server would overwrite or reject them, and it would bypass the app's payment/entitlement system. That would contradict the requirement not to fake server responses, so it was not implemented.

### Required backend contract

A server endpoint is required, for example:

```http
POST /api/special-codes/redeem
Authorization: Bearer <account-token>
Content-Type: application/json

{"code":"STARDIMA_NBH1"}
```

The server must perform one atomic, authenticated transaction:

1. Normalize the code (trim, uppercase).
2. Lock the account and the code redemption record.
3. Reject a code already redeemed by that account.
4. Apply the entitlement:
   - `STARDIMA_NBH1`: set lifetime VIP, no expiry.
   - `STARDIMA_NBH2`: add exactly 30,000 coins without resetting the balance.
   - `STARDIMA_NBH3`: set all current daily quest progress counts to their targets, without claiming rewards.
5. Record the redemption with a unique `(account_id, code)` constraint.
6. Return the updated user, wallet and quest state.

The client should then refresh `/api/user/stats` and `/api/quests`; for code 3 the user must still press the normal Claim Reward button. Codes should be configured server-side, not embedded in the APK.

Until that endpoint exists, this APK does **not** contain a working special-code redemption interface.

## 5. Rebuild and signing

- Rebuilt with Apktool 3.0.3 and aapt2.
- Output: `stardima_mod.apk`.
- Size: 27,869,287 bytes.
- SHA-256: `63bb1e1b31b12ffe8a0f501b1b86a614ccb2e40bb218ccc61d94ecacb71194c2`.
- Package: `com.stardima`; versionCode `1`; versionName `1.0.8`; minSdk 26; targetSdk 36.
- Signed with a newly generated RSA-2048 keystore (alias `stardima-mod`), v2 and v3 schemes.
- `apksigner verify` passes; certificate DN `CN=StarDima Mod, O=StarDima, C=US`.
- The signing key is **not** the original key. This APK cannot update an installed official StarDima app; it must be installed as a separate/uninstalled replacement, and Android may require uninstalling the official app first.

## 6. Tests and limitations

Performed:

- Original APK hash/signature/badging verification.
- Apktool decode/rebuild.
- Manifest/resource compilation.
- DEX inspection for ad classes and app-level SDK references.
- Manifest/permission/asset inspection.
- APK signature and metadata verification.

Not performed:

- No ADB device or emulator was available, so installation, launch, login, catalog, playback, downloads, notifications, server connectivity, and ad-free runtime behavior were not executed.
- No backend endpoint exists for the three codes, so none of the codes was tested or activated.
- No comparison of live screens was possible without a device.

## 7. Honest status

- Source upload: complete and committed first.
- Advertisement removal: complete at the code/manifest/resource-identifier level and verified statically.
- Special-code feature: **not implemented**, because it requires a server-side redemption endpoint and atomic entitlement changes. No fake client-side entitlement was added.
- Final APK: built, signed, and verified, but it is an ad-free build, not a build containing working redemption codes.

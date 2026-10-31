# Redemption Test Report

**Feature requested:** More → Buy Coins → Enter Your Special Code  
**Codes:** `STARDIMA_NBH1` (lifetime VIP), `STARDIMA_NBH2` (+30,000 coins), `STARDIMA_NBH3` (complete daily missions, manual claim)  
**Result:** **FAIL — feature is not implemented in the APK**

## Bottom line

The special-code interface does not exist. There is no "Enter Your Special Code" option, no input field, no Redeem button, no Cancel button, and no special-code API. The three codes cannot be entered or redeemed. No production redemption was attempted.

This is a product defect, not an emulator limitation.

## Evidence

### 1. Buy Coins screen source

`recovered-source/app/src/main/java/com/stardima/ui/more/BuyCoinActivity.java` handles:

- `renderLocalBalance()`
- `loadPackages()`
- `refreshCoinsFromServer()`
- a coin-package adapter
- a payment deep link (`stardima://coins?...`)
- post-purchase redirect to the shop

There is no method that reads a text field, normalizes a code, calls a redeem endpoint, or handles `STARDIMA_NBH*`.

### 2. Buy Coins layout

`recovered-source/app/src/main/res/layout/activity_buy_coin.xml` contains:

- wallet header and `txt_current_coins`
- `rv_packages`
- `loading_packages_container`
- a notes card
- `btn_back`
- loading overlay

It contains **no `EditText`**, no code-entry container, no Redeem button, and no Cancel button.

### 3. API surface

`recovered-source/app/src/main/java/com/stardima/network/ApiService.java` contains no special-code endpoint. The closest calls are:

```java
@GET("/api/gamification/redeem-options")
Call<RedeemOptionsResponse> getRedeemOptions(...);

@FormUrlEncoded
@POST("/api/gamification/redeem")
Call<RedeemResponse> redeemCoins(..., @Field("option") String optionKey);

@FormUrlEncoded
@POST("api/subscriptions/redeem-vip")
Call<RedeemResponse> redeemVipWithCoins(..., @Field("option") String optionKey);
```

These redeem **catalog option keys** against a coin balance; they do not accept a free-form special code and do not create lifetime VIP, 30,000 coins, or completed missions.

### 4. Binary strings

`strings` scans of all DEX files and `resources.arsc` found no `STARDIMA_NBH`, "special code", "redeem code", "Enter Your Special", or Arabic equivalent. The only `رمز` string is a Material dialog icon content description.

## Code-by-code results

| Code | Required behavior | Actual result | Status |
|---|---|---|---|
| `STARDIMA_NBH1` | Grant lifetime VIP; persist; one-time per account | No UI/endpoint; no VIP grant; no uniqueness record | **FAIL** |
| `STARDIMA_NBH2` | Add exactly 30,000 coins without resetting balance; persist; one-time | No UI/endpoint; no balance mutation | **FAIL** |
| `STARDIMA_NBH3` | Complete current daily missions, leave Claim Reward manual; no duplicate claim; daily reset intact | No UI/endpoint; no mission mutation | **FAIL** |

No claim is made that these behaviors partially work. None of them exists.

## UI/validation tests

Because the entry point is absent, the following were **NOT TESTED**:

- empty-input validation
- invalid-code handling
- uppercase/lowercase normalization
- space trimming
- loading indicator
- success/error messages
- repeated-submission protection
- behavior after restart

These are not passes; they have no implementation to test.

## Safety and security

- No production redemption was attempted.
- No test account or test backend was supplied.
- VIP, coins, and quests are server-authoritative in the original app.
- Adding a client-only "grant" would be trivially forgeable and would violate the requirement not to fake a server result. It was deliberately not done.
- A correct implementation requires a server-side special-code table with a unique constraint per account, transactional grants, an idempotent redemption record, and authenticated endpoints. That backend is not present in the repository and no credentials/access were supplied.

## What would be needed to make this pass

1. A server endpoint such as `POST /api/special-codes/redeem` that authenticates the user and accepts a code.
2. A server-side code definition for each `STARDIMA_NBH*` value, with a per-account redemption uniqueness constraint.
3. Transactional VIP expiry (`lifetime`), coin increment (not replacement), and quest progress completion.
4. A UI in `BuyCoinActivity` with input, Redeem, Cancel, loading, error/success states, and duplicate-submit protection.
5. A dedicated test account/backend and an authorized code set that does not consume a real user's entitlement.

## Test totals for this area

- PASS: 1 (production safety)
- FAIL: 7 (UI absence and all three code behaviors)
- BLOCKED: 2 (route exercise, dedicated test backend)
- NOT TESTED: 11 (validation, persistence, duplicate handling, and mission-specific checks)

The feature must be treated as **not delivered**.

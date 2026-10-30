package com.stardima.managers;

import android.app.Activity;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.request.CoinPurchaseRequest;
import com.stardima.response.CoinPurchaseResponse;
import com.stardima.response.CoinVerifyResponse;
import com.stardima.utils.ErrorMapper;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class CoinBillingManager {
    private final Activity activity;
    private final BillingCallback callback;

    public interface BillingCallback {
        void onError(String error);

        void onLoading(String message);

        void onSuccess(String message);
    }

    public CoinBillingManager(Activity activity, BillingCallback callback) {
        this.activity = activity;
        this.callback = callback;
    }

    private String getOne2AuthToken() {
        return "Bearer " + SecureSettingsManager.getInstance(this.activity).getString("ONE2AUTH_TOKEN", "");
    }

    private String getStardimaToken() {
        return "Bearer " + SecureSettingsManager.getInstance(this.activity).getString(FirebaseAuthManager.KEY_TOKEN, "");
    }

    public void buyCoins(double price, int coins, int bonus) {
        this.callback.onLoading("جاري الاتصال ببوابة الدفع...");
        ApiClient.getOne2AuthRetrofit().purchaseCoins(getOne2AuthToken(), new CoinPurchaseRequest(price, coins, bonus, "stardima://coins")).enqueue(new Callback<CoinPurchaseResponse>() { // from class: com.stardima.managers.CoinBillingManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<CoinPurchaseResponse> call, Response<CoinPurchaseResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CoinBillingManager.this.openPayPalTab(response.body().getApprovalUrl());
                } else {
                    CoinBillingManager.this.callback.onError(ErrorMapper.getFriendlyError("فشل بدء عملية الشراء. تأكد من تسجيل دخولك."));
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<CoinPurchaseResponse> call, Throwable t) {
                CoinBillingManager.this.callback.onError(ErrorMapper.getFriendlyError(t));
            }
        });
    }

    public void verifyAndSync(final String orderId, final int packageId) {
        this.callback.onLoading("جاري توثيق الدفعة وتحديث محفظتك...");
        String one2AuthToken = getOne2AuthToken();
        final String stardimaToken = getStardimaToken();
        final String string = SecureSettingsManager.getInstance(this.activity).getString("ONE2AUTH_TOKEN", "");
        ApiClient.getOne2AuthRetrofit().verifyCoinPayment(one2AuthToken, orderId).enqueue(new Callback<CoinVerifyResponse>() { // from class: com.stardima.managers.CoinBillingManager.2
            @Override // retrofit2.Callback
            public void onResponse(Call<CoinVerifyResponse> call, Response<CoinVerifyResponse> response) {
                CoinBillingManager.this.performStardimaSync(stardimaToken, orderId, packageId, string);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<CoinVerifyResponse> call, Throwable t) {
                CoinBillingManager.this.performStardimaSync(stardimaToken, orderId, packageId, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performStardimaSync(String stToken, String orderId, int pkgId, String rawO2Token) {
        ((ApiService) ApiClient.getRetrofit(this.activity).create(ApiService.class)).syncCoinsWithStardima(stToken, orderId, pkgId, rawO2Token).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.managers.CoinBillingManager.3
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    CoinBillingManager.this.callback.onSuccess("تم شحن العملات بنجاح! 💰");
                    new FirebaseAuthManager(CoinBillingManager.this.activity).updateUserPremiumStatus(true);
                } else {
                    CoinBillingManager.this.callback.onError(ErrorMapper.getFriendlyError("تم الدفع، جاري معالجة العملات في الخلفية."));
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                CoinBillingManager.this.callback.onError(ErrorMapper.getFriendlyError("خطأ في مزامنة الرصيد، سيتم التحديث تلقائياً."));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPayPalTab(String url) {
        if (url == null || url.isEmpty()) {
            return;
        }
        new CustomTabsIntent.Builder().setShowTitle(true).build().launchUrl(this.activity, Uri.parse(url));
    }
}

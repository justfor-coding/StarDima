package com.stardima.managers;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.browser.customtabs.CustomTabsIntent;
import com.stardima.SplashScreen;
import com.stardima.models.Plan;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionBillingManager {
    private final Activity activity;
    private final BillingCallback callback;
    private ApiService one2AuthService;

    public interface BillingCallback {
        void onError(String error);

        void onLoading(String message);

        void onSuccess(String message);
    }

    public SubscriptionBillingManager(Activity activity, BillingCallback callback) {
        this.activity = activity;
        this.callback = callback;
    }

    private String getOne2AuthRawToken() {
        return SecureSettingsManager.getInstance(this.activity).getString("ONE2AUTH_TOKEN", "");
    }

    private String getStardimaToken() {
        return "Bearer " + SecureSettingsManager.getInstance(this.activity).getString(FirebaseAuthManager.KEY_TOKEN, "");
    }

    public void startSubscription(Plan plan) {
        String one2AuthRawToken = getOne2AuthRawToken();
        if (one2AuthRawToken.isEmpty()) {
            this.callback.onError("جلسة الدفع منتهية. يرجى إعادة تسجيل الدخول.");
            return;
        }
        this.callback.onLoading("جاري الاتصال بالبوابة الآمنة...");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gateway", "paypal");
            jSONObject.put("paypal_plan_id", plan.getPaypalPlanId());
            jSONObject.put("plan_name", plan.getName());
            jSONObject.put(InAppPurchaseMetaData.KEY_PRICE, plan.getPrice());
            jSONObject.put("mobile_redirect", "stardima://subscription");
            ApiClient.getOne2AuthRetrofit().subscribeToPlan("Bearer " + one2AuthRawToken, RequestBody.create(MediaType.parse("application/json"), jSONObject.toString())).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.managers.SubscriptionBillingManager.1
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    try {
                        if (response.isSuccessful() && response.body() != null) {
                            SubscriptionBillingManager.this.openSecureBrowser(new JSONObject(response.body().string()).getString("approval_url"));
                        } else {
                            SubscriptionBillingManager.this.callback.onError("فشل في بدء عملية الدفع: " + response.code());
                        }
                    } catch (Exception unused) {
                        SubscriptionBillingManager.this.callback.onError("خطأ في معالجة البيانات من بوابة الدفع.");
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    SubscriptionBillingManager.this.callback.onError("خطأ في الاتصال بالشبكة.");
                }
            });
        } catch (Exception unused) {
            this.callback.onError("خطأ داخلي في التطبيق.");
        }
    }

    private void forceVerifyOnOne2Auth(final String subId, final int planId) {
        this.callback.onLoading("جاري تفعيل VIP...");
        ApiClient.getOne2AuthRetrofit().verifySubscription("Bearer " + getOne2AuthRawToken(), subId).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.managers.SubscriptionBillingManager.2
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                SubscriptionBillingManager.this.verifyPaymentWithStardima(subId, planId);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                SubscriptionBillingManager.this.verifyPaymentWithStardima(subId, planId);
            }
        });
    }

    public void verifyPaymentWithStardima(String subscriptionId, int planId) {
        this.callback.onLoading("جاري فحص حالة الدفع مع باي بال... قد يستغرق ذلك دقيقة.");
        String stardimaToken = getStardimaToken();
        String one2AuthRawToken = getOne2AuthRawToken();
        if (one2AuthRawToken.isEmpty()) {
            this.callback.onError("انتهت الجلسة. يرجى تسجيل الدخول مجدداً.");
        } else {
            ((ApiService) ApiClient.getRetrofit(this.activity).create(ApiService.class)).verifyMobilePayment(stardimaToken, subscriptionId, planId, one2AuthRawToken).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.managers.SubscriptionBillingManager.3
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    Log.d("resposne", response.toString());
                    if (response.isSuccessful()) {
                        SubscriptionBillingManager.this.callback.onSuccess("تم التفعيل! استمتع بميزات VIP 🎉");
                        new FirebaseAuthManager(SubscriptionBillingManager.this.activity).updateUserPremiumStatus(true);
                    } else if (response.code() == 202 || response.code() == 400) {
                        SubscriptionBillingManager.this.callback.onError("لم يتم تأكيد الدفع بعد. إذا قمت بالدفع فعلاً، سيتم تفعيل حسابك تلقائياً خلال دقائق.");
                    } else {
                        SubscriptionBillingManager.this.callback.onError("حدث خطأ أثناء التواصل مع خادم الدفع.");
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    SubscriptionBillingManager.this.callback.onError("خطأ في الاتصال بالشبكة: " + t.getMessage());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSecureBrowser(String url) {
        new CustomTabsIntent.Builder().setShowTitle(true).build().launchUrl(this.activity, Uri.parse(url));
    }

    private ApiService getOne2AuthService() {
        if (this.one2AuthService == null) {
            this.one2AuthService = ApiClient.getOne2AuthRetrofit();
        }
        return this.one2AuthService;
    }

    public void handleDeepLink(Uri data, int planId, View ve) {
        if (data == null) {
            return;
        }
        String scheme = data.getScheme();
        String host = data.getHost();
        if (SplashScreen.APP_NAME.equals(scheme) && "subscription".equals(host)) {
            String queryParameter = data.getQueryParameter("subscription_id");
            if ("success".equals(data.getQueryParameter("billing")) && queryParameter != null) {
                if (ve != null) {
                    ve.setEnabled(false);
                    ve.setAlpha(0.5f);
                }
                forceVerifyOnOne2Auth(queryParameter, planId);
                return;
            }
            this.callback.onError("تم إلغاء عملية الدفع.");
        }
    }
}

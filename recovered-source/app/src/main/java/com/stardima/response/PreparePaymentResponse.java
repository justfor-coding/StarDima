package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class PreparePaymentResponse implements Serializable {

    @SerializedName("has_active_subscription")
    private Boolean hasActiveSubscription;

    @SerializedName("message")
    private String message;

    @SerializedName("payment_url")
    private String paymentUrl;

    @SerializedName("plan_name")
    private String planName;

    @SerializedName("success")
    private Boolean success;

    public boolean isSuccess() {
        Boolean bool = this.success;
        return bool != null && bool.booleanValue();
    }

    public boolean hasActiveSubscription() {
        Boolean bool = this.hasActiveSubscription;
        return bool != null && bool.booleanValue();
    }

    public String getPaymentUrl() {
        String str = this.paymentUrl;
        return str != null ? str : "";
    }

    public String getPlanName() {
        String str = this.planName;
        return str != null ? str : "";
    }

    public String getMessage() {
        String str = this.message;
        return str != null ? str : "";
    }
}

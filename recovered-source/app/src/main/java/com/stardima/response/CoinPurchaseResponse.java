package com.stardima.response;

/* JADX INFO: loaded from: classes3.dex */
public class CoinPurchaseResponse {
    private String approval_url;
    private String error;
    private String message;
    private String order_id;

    public String getOrderId() {
        return this.order_id;
    }

    public String getApprovalUrl() {
        return this.approval_url;
    }

    public String getError() {
        return this.error;
    }

    public String getMessage() {
        return this.message;
    }
}

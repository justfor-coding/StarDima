package com.stardima.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class CoinPurchaseRequest {

    @SerializedName("amount")
    private double amount;

    @SerializedName("bonus")
    private int bonus;

    @SerializedName("coins")
    private int coins;

    @SerializedName("mobile_redirect")
    private String mobileRedirect;

    public CoinPurchaseRequest(double amount, int coins, int bonus, String mobileRedirect) {
        this.amount = amount;
        this.coins = coins;
        this.bonus = bonus;
        this.mobileRedirect = mobileRedirect;
    }
}

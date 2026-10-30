package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class CoinPackage implements Serializable {

    @SerializedName("bonus_coins")
    private int bonusCoins;

    @SerializedName("coins")
    private int coins;

    @SerializedName("id")
    private int id;

    @SerializedName("is_active")
    private boolean isActive;

    @SerializedName("name")
    private String name;

    @SerializedName("paypal_plan_id")
    private String paypalPlanId;

    @SerializedName(InAppPurchaseMetaData.KEY_PRICE)
    private double price;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }

    public int getBonusCoins() {
        return this.bonusCoins;
    }

    public void setBonusCoins(int bonusCoins) {
        this.bonusCoins = bonusCoins;
    }

    public String getPaypalPlanId() {
        return this.paypalPlanId;
    }

    public void setPaypalPlanId(String paypalPlanId) {
        this.paypalPlanId = paypalPlanId;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }
}

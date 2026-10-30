package com.stardima.response;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class ClaimRewardResponse {

    @SerializedName("message")
    public String message;

    @SerializedName("new_coins")
    public int newCoins;

    @SerializedName("new_xp")
    public int newXp;

    @SerializedName("success")
    public boolean success;
}

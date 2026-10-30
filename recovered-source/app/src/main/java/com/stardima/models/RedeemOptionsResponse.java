package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class RedeemOptionsResponse {

    @SerializedName("options")
    public Map<String, OptionDetails> options;

    public static class OptionDetails {

        @SerializedName("coins")
        public int coins;

        @SerializedName("days")
        public int days;

        @SerializedName("label")
        public String label;
    }
}

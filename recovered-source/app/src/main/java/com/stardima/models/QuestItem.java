package com.stardima.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class QuestItem {

    @SerializedName("current")
    public int currentCount;

    @SerializedName("description")
    public String description;

    @SerializedName("icon")
    public String icon;

    @SerializedName("is_claimed")
    public boolean isClaimed;

    @SerializedName("is_completed")
    public boolean isCompleted;

    @SerializedName("id")
    public int progressId;

    @SerializedName("coins")
    public int rewardCoins;

    @SerializedName("xp")
    public int rewardXp;

    @SerializedName("target")
    public int targetCount;

    public int getProgressPercent() {
        int i = this.targetCount;
        if (i == 0) {
            return 0;
        }
        return Math.min(100, (this.currentCount * 100) / i);
    }
}

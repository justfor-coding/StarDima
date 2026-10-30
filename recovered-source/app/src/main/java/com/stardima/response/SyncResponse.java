package com.stardima.response;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class SyncResponse {

    @SerializedName("message")
    private String message;

    @SerializedName("status")
    private String status;

    @SerializedName("user_stats")
    private SimpleUserStats userStats;

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public SimpleUserStats getUserStats() {
        return this.userStats;
    }

    public void setUserStats(SimpleUserStats userStats) {
        this.userStats = userStats;
    }

    public boolean isSuccess() {
        return "success".equalsIgnoreCase(this.status);
    }

    public class SimpleUserStats {

        @SerializedName("coins")
        public int coins;

        @SerializedName("streak")
        public int streak;

        @SerializedName("xp")
        public int xp;

        public SimpleUserStats() {
        }
    }
}

package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.managers.FirebaseAuthManager;
import com.tonyodev.fetch2core.server.FileResponse;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class UserStatsResponse {

    @SerializedName("badges")
    public List<BadgeItem> badges;

    @SerializedName("bio")
    public String bio;

    @SerializedName("city")
    public String city;

    @SerializedName("coins")
    public int coins;

    @SerializedName("comments_count")
    public int commentsCount;

    @SerializedName("country")
    public String country;

    @SerializedName("cover_photo")
    public String coverPhoto;

    @SerializedName(FirebaseAuthManager.IS_PREMIUM)
    public boolean isPremium;

    @SerializedName("is_verified")
    public boolean isVerified;

    @SerializedName("joined_year")
    public String joinedYear;

    @SerializedName("library_count")
    public int libraryCount;

    @SerializedName("streak")
    public StreakInfo streak;

    @SerializedName("watching_count")
    public int watchingCount;

    @SerializedName("xp")
    public int xp;

    public static class BadgeItem {

        @SerializedName(FileResponse.FIELD_DATE)
        public String date;

        @SerializedName("goal_value")
        public int goalValue;

        @SerializedName("icon")
        public String icon;

        @SerializedName("name")
        public String name;

        @SerializedName("xp")
        public int xp;
    }

    public static class StreakInfo {

        @SerializedName("count")
        public int count;

        @SerializedName("is_active_today")
        public boolean isActiveToday;

        @SerializedName("last_active")
        public String lastActive;
    }
}

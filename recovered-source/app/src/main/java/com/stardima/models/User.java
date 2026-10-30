package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.ui.tools.ProgressSyncService;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class User implements Serializable {

    @SerializedName("api_key")
    private String apiKey;

    @SerializedName("avatar")
    private String avatar;

    @SerializedName("bio")
    private String bio;

    @SerializedName("coins")
    private long coins;

    @SerializedName("comments_count")
    private int commentsCount;

    @SerializedName("continue_watching_count")
    private int continueWatchingCount;

    @SerializedName("cover_photo")
    private String coverPhoto;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("email")
    private String email;

    @SerializedName("id")
    private long id;

    @SerializedName(FirebaseAuthManager.IS_PREMIUM)
    private int isPremium;

    @SerializedName("is_verified")
    private int isVerified;

    @SerializedName("last_activity_at")
    private String lastActivityAt;

    @SerializedName("library_count")
    private int libraryCount;

    @SerializedName("name")
    private String name;

    @SerializedName("password")
    private String password;

    @SerializedName("sex")
    private String sex;

    @SerializedName("status")
    private String status;

    @SerializedName("streak_count")
    private int streakCount;

    @SerializedName("type_acc")
    private String typeAcc;

    @SerializedName(ProgressSyncService.COLUMN_UPDATED_AT)
    private String updatedAt;

    @SerializedName("username")
    private String username;

    @SerializedName("xp")
    private long xp;

    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getBio() {
        return this.bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public int getCommentsCount() {
        return this.commentsCount;
    }

    public void setCommentsCount(int commentsCount) {
        this.commentsCount = commentsCount;
    }

    public int getLibraryCount() {
        return this.libraryCount;
    }

    public void setLibraryCount(int libraryCount) {
        this.libraryCount = libraryCount;
    }

    public String getCoverPhoto() {
        return this.coverPhoto;
    }

    public void setCoverPhoto(String coverPhoto) {
        this.coverPhoto = coverPhoto;
    }

    public int getContinueWatchingCount() {
        return this.continueWatchingCount;
    }

    public void setContinueWatchingCount(int continueWatchingCount) {
        this.continueWatchingCount = continueWatchingCount;
    }

    public String getSex() {
        return this.sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getTypeAcc() {
        return this.typeAcc;
    }

    public void setTypeAcc(String typeAcc) {
        this.typeAcc = typeAcc;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public long getCoins() {
        return this.coins;
    }

    public void setCoins(long coins) {
        this.coins = coins;
    }

    public long getXp() {
        return this.xp;
    }

    public void setXp(long xp) {
        this.xp = xp;
    }

    public int getStreakCount() {
        return this.streakCount;
    }

    public void setStreakCount(int streakCount) {
        this.streakCount = streakCount;
    }

    public String getLastActivityAt() {
        return this.lastActivityAt;
    }

    public void setLastActivityAt(String lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isPremiumUser() {
        return this.isPremium == 1;
    }

    public boolean isVerifiedUser() {
        return this.isVerified == 1;
    }

    public boolean isBanned() {
        return "banned".equalsIgnoreCase(this.status);
    }
}

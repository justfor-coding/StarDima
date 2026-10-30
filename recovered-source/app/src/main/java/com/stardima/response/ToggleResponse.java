package com.stardima.response;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class ToggleResponse {

    @SerializedName("likes_count")
    private int likesCount;
    private String message;
    private String status;

    public ToggleResponse(String message, String status) {
        this.message = message;
        this.status = status;
    }

    public int getLikesCount() {
        return this.likesCount;
    }

    public String getMessage() {
        return this.message;
    }

    public String getStatus() {
        return this.status;
    }
}

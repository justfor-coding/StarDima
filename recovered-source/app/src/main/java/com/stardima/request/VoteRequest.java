package com.stardima.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class VoteRequest {

    @SerializedName("category")
    private String category;

    @SerializedName("level")
    private int level;

    @SerializedName("video_id")
    private int videoId;

    public VoteRequest(int videoId, String category, int level) {
        this.videoId = videoId;
        this.category = category;
        this.level = level;
    }
}

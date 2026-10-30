package com.stardima.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class WatchProgressRequest {

    @SerializedName("episode_id")
    private Integer episodeId;

    @SerializedName("is_finished")
    private boolean isFinished;

    @SerializedName("last_duration")
    private long lastDuration;

    @SerializedName("total_duration")
    private long totalDuration;

    @SerializedName("video_id")
    private Integer videoId;

    public WatchProgressRequest(Integer videoId, Integer episodeId, long lastDuration, long totalDuration, boolean isFinished) {
        this.videoId = videoId;
        this.episodeId = episodeId;
        this.lastDuration = lastDuration;
        this.totalDuration = totalDuration;
        this.isFinished = isFinished;
    }
}

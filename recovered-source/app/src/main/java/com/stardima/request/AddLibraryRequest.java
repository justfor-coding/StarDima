package com.stardima.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class AddLibraryRequest {

    @SerializedName("episode_id")
    private Integer episodeId;

    @SerializedName("is_finished")
    private Boolean isFinished;

    @SerializedName("last_duration")
    private Integer lastDuration;
    private String type;

    @SerializedName("video_id")
    private Integer videoId;

    public AddLibraryRequest(Integer videoId, Integer episodeId, String type, Integer lastDuration, Boolean isFinished) {
        this.videoId = videoId;
        this.episodeId = episodeId;
        this.type = type;
        this.lastDuration = lastDuration;
        this.isFinished = isFinished;
    }
}

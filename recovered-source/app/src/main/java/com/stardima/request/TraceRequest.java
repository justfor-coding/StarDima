package com.stardima.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class TraceRequest {

    @SerializedName("app_name")
    private String appName;

    @SerializedName("duration")
    private long duration;

    @SerializedName("episode_id")
    private Integer episodeId;

    @SerializedName("event_type")
    private String eventType;

    @SerializedName("page_name")
    private String pageName;

    @SerializedName("position")
    private long position;

    @SerializedName("total_duration")
    private long totalDuration;

    @SerializedName("video_id")
    private Integer videoId;

    public TraceRequest(String eventType, String appName, String pageName, int videoId, int episodeId, long position, long totalDuration, long duration) {
        this.eventType = eventType;
        this.appName = appName;
        this.pageName = pageName;
        this.videoId = videoId > 0 ? Integer.valueOf(videoId) : null;
        this.episodeId = episodeId > 0 ? Integer.valueOf(episodeId) : null;
        this.position = position;
        this.totalDuration = totalDuration;
        this.duration = duration;
    }
}

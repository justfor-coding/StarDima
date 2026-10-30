package com.stardima.request;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyCreateRequest {

    @SerializedName("episode_id")
    public Integer episodeId;

    @SerializedName("invited_users")
    public List<Long> invitedUsers;

    @SerializedName("type")
    public String type;

    @SerializedName("video_id")
    public Integer videoId;

    @SerializedName("video_title")
    public String videoTitle;

    @SerializedName("video_url")
    public String videoUrl;

    public WatchPartyCreateRequest(Integer videoId, Integer episodeId, String videoUrl, String videoTitle, String type, List<Long> invitedUsers) {
        this.videoId = videoId;
        this.episodeId = episodeId;
        this.videoUrl = videoUrl;
        this.videoTitle = videoTitle;
        this.type = type;
        this.invitedUsers = invitedUsers;
    }
}

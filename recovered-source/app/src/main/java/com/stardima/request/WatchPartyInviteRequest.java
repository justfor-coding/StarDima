package com.stardima.request;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyInviteRequest {

    @SerializedName("invited_users")
    public List<Long> invitedUsers;

    @SerializedName("room_code")
    public String roomCode;

    @SerializedName("video_id")
    public int videoId;

    @SerializedName("video_title")
    public String videoTitle;

    public WatchPartyInviteRequest(String roomCode, String videoTitle, int videoId, List<Long> invitedUsers) {
        this.roomCode = roomCode;
        this.videoTitle = videoTitle;
        this.videoId = videoId;
        this.invitedUsers = invitedUsers;
    }
}

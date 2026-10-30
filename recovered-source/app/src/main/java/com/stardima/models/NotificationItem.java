package com.stardima.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationItem {

    @SerializedName("actor")
    private Actor actor;

    @SerializedName("id")
    private int id;

    @SerializedName("is_read")
    private boolean isRead;

    @SerializedName("message")
    private String message;

    @SerializedName("room_code")
    private String roomCode;

    @SerializedName("time_ago")
    private String timeAgo;

    @SerializedName("type")
    private String type;

    @SerializedName("video")
    private VideoSnippet video;

    public static class Actor {

        @SerializedName("avatar")
        public String avatar;

        @SerializedName("id")
        public int id;

        @SerializedName("name")
        public String name;
    }

    public static class VideoSnippet {

        @SerializedName("cover")
        public String cover;

        @SerializedName("id")
        public int id;
    }

    public int getId() {
        return this.id;
    }

    public String getType() {
        return this.type;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public String getTimeAgo() {
        return this.timeAgo;
    }

    public String getMessage() {
        return this.message;
    }

    public Actor getActor() {
        return this.actor;
    }

    public VideoSnippet getVideo() {
        return this.video;
    }

    public String getRoomCode() {
        return this.roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }
}

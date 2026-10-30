package com.stardima.models;

/* JADX INFO: loaded from: classes3.dex */
public class ChatMessage {
    private String avatar;
    private String message;
    private String senderId;
    private String senderName;
    private long timestamp;

    public ChatMessage() {
    }

    public ChatMessage(String senderId, String senderName, String message, String avatar, long timestamp) {
        this.senderId = senderId;
        this.senderName = senderName;
        this.message = message;
        this.avatar = avatar;
        this.timestamp = timestamp;
    }

    public String getSenderId() {
        return this.senderId;
    }

    public String getSenderName() {
        return this.senderName;
    }

    public String getMessage() {
        return this.message;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public long getTimestamp() {
        return this.timestamp;
    }
}

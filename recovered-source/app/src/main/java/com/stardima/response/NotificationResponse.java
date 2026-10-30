package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.NotificationItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationResponse {

    @SerializedName("data")
    private List<NotificationItem> data;

    @SerializedName("unread_count")
    private int unreadCount;

    public List<NotificationItem> getData() {
        return this.data;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }
}

package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import com.tonyodev.fetch2core.server.FileResponse;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Review implements Serializable {

    @SerializedName("body")
    public String body;

    @SerializedName("can_delete")
    public boolean canDelete;

    @SerializedName(FileResponse.FIELD_DATE)
    public String date;

    @SerializedName("id")
    public int id;

    @SerializedName("is_liked")
    public boolean isLikedByAuth;

    @SerializedName("contains_spoiler")
    public boolean isSpoiler;

    @SerializedName("likes_count")
    public int likesCount;

    @SerializedName("rating")
    public float rating;

    @SerializedName("title")
    public String title;

    @SerializedName("user")
    public User user;

    public static class User implements Serializable {

        @SerializedName("avatar")
        public String avatar;

        @SerializedName("id")
        public int id;

        @SerializedName("name")
        public String name;
    }
}

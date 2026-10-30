package com.stardima.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewRequest {

    @SerializedName("art_animation")
    private int artAnimation;

    @SerializedName("characters")
    private int characters;

    @SerializedName("comment")
    private String comment;

    @SerializedName("sound_production")
    private int soundProduction;

    @SerializedName("story")
    private int story;

    @SerializedName("video_id")
    private int videoId;

    public ReviewRequest(int videoId, int story, int characters, int artAnimation, int soundProduction, String comment) {
        this.videoId = videoId;
        this.story = story;
        this.characters = characters;
        this.artAnimation = artAnimation;
        this.soundProduction = soundProduction;
        this.comment = comment;
    }
}

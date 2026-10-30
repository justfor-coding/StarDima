package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewStats implements Serializable {

    @SerializedName("animation")
    public float animation;

    @SerializedName("average")
    public float average;

    @SerializedName("characters")
    public float characters;

    @SerializedName("sound")
    public float sound;

    @SerializedName("story")
    public float story;

    @SerializedName("total_voters")
    public int totalVoters;
}

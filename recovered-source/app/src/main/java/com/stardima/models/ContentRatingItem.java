package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ContentRatingItem implements Serializable {

    @SerializedName("color")
    public String color;

    @SerializedName("key")
    public String key;

    @SerializedName("label")
    public String label;

    @SerializedName("level")
    public int level;

    @SerializedName("level_label")
    public String levelLabel;

    @SerializedName("voters_count")
    public int votersCount;
}

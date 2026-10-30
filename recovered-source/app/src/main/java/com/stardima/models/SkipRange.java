package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class SkipRange implements Serializable {

    @SerializedName("endTime")
    private long endTime;

    @SerializedName("startTime")
    private long startTime;

    public SkipRange() {
    }

    public SkipRange(long startTime, long endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }
}

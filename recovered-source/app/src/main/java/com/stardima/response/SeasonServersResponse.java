package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.Episode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SeasonServersResponse {

    @SerializedName("data")
    private List<Episode> episodes;

    @SerializedName("season_id")
    private int seasonId;

    public List<Episode> getEpisodes() {
        return this.episodes;
    }
}

package com.stardima.models;

import com.google.android.gms.actions.SearchIntents;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class Options {

    @SerializedName("language")
    private String language;

    @SerializedName("media")
    private String media;

    @SerializedName("premium")
    private String premium;

    @SerializedName(SearchIntents.EXTRA_QUERY)
    private String query;

    @SerializedName("status")
    private String status;

    @SerializedName("tag")
    private String tag;

    public String getQuery() {
        return this.query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getMedia() {
        return this.media;
    }

    public void setMedia(String media) {
        this.media = media;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPremium() {
        return this.premium;
    }

    public void setPremium(String premium) {
        this.premium = premium;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}

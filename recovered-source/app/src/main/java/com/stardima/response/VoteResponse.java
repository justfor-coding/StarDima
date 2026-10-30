package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.ContentRatingItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VoteResponse {

    @SerializedName("message")
    public String message;

    @SerializedName("updated_ratings")
    public List<ContentRatingItem> updatedRatings;
}

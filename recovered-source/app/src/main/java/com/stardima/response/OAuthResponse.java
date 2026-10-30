package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.User;

/* JADX INFO: loaded from: classes3.dex */
public class OAuthResponse {

    @SerializedName("access_token")
    private String accessToken;

    @SerializedName("token_type")
    private String tokenType;

    @SerializedName("user")
    private User user;

    public String getAccessToken() {
        return this.accessToken;
    }

    public User getUser() {
        return this.user;
    }
}

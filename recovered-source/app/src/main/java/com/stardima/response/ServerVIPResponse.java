package com.stardima.response;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class ServerVIPResponse {

    @SerializedName("encrypted_payload")
    private String encryptedPayload;

    public String getEncryptedPayload() {
        return this.encryptedPayload;
    }
}

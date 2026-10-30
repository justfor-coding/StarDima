package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.CoinPackage;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CoinPackageResponse {

    @SerializedName("packages")
    private List<CoinPackage> packages;

    public List<CoinPackage> getPackages() {
        return this.packages;
    }

    public void setPackages(List<CoinPackage> packages) {
        this.packages = packages;
    }
}

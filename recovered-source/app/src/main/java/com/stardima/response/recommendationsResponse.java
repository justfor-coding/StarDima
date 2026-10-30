package com.stardima.response;

/* JADX INFO: loaded from: classes3.dex */
public class recommendationsResponse {
    public boolean is_recommended;
    public int total_recommendations;

    public recommendationsResponse(boolean is_recommended, int total_recommendations) {
        this.is_recommended = is_recommended;
        this.total_recommendations = total_recommendations;
    }

    public boolean isIs_recommended() {
        return this.is_recommended;
    }

    public void setIs_recommended(boolean is_recommended) {
        this.is_recommended = is_recommended;
    }

    public int getTotal_recommendations() {
        return this.total_recommendations;
    }

    public void setTotal_recommendations(int total_recommendations) {
        this.total_recommendations = total_recommendations;
    }
}

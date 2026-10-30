package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.Library;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LibraryResponse {

    @SerializedName("current_page")
    private int currentPage;
    private List<Library> data;

    @SerializedName("last_page")
    private int lastPage;

    @SerializedName("total")
    private int total;
    private String type;

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }

    public List<Library> getData() {
        return this.data;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public int getTotal() {
        return this.total;
    }
}

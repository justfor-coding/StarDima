package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.LibraryResponse;
import com.stardima.response.ToggleResponse;
import com.stardima.response.UserLibraryCheckResponse;
import com.stardima.response.recommendationsResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class LibraryRepository {
    private final ApiService apiService;

    public LibraryRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<LibraryResponse> getLibrary(String token, int page) {
        return this.apiService.getLibrary("Bearer " + token, page);
    }

    public Call<LibraryResponse> getLibraryByType(String token, String type, int page) {
        return this.apiService.getLibraryByType("Bearer " + token, type, page);
    }

    public Call<ToggleResponse> toggleLibrary(String token, String type, String videoid) {
        return this.apiService.toggleLibrary("Bearer " + token, type, videoid);
    }

    public Call<UserLibraryCheckResponse> checkLibrary(String token, String videoid) {
        return this.apiService.checkLibrary("Bearer " + token, videoid);
    }

    public Call<Void> deleteLibraryItem(String token, int itemId) {
        return this.apiService.deleteLibraryItem("Bearer " + token, itemId);
    }

    public Call<ToggleResponse> toggletawsia(String token, String videoid) {
        return this.apiService.toggletawsia("Bearer " + token, videoid);
    }

    public Call<recommendationsResponse> checkRecommendation(String token, String videoid) {
        return this.apiService.checkRecommendation("Bearer " + token, videoid);
    }
}

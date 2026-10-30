package com.stardima.repository;

import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.stardima.network.ApiService;
import com.stardima.response.NotificationResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationRepository {
    private ApiService apiService;

    public NotificationRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public MutableLiveData<NotificationResponse> getNotifications(String token, int page) {
        final MutableLiveData<NotificationResponse> mutableLiveData = new MutableLiveData<>();
        this.apiService.getNotifications(token, page).enqueue(new Callback<NotificationResponse>() { // from class: com.stardima.repository.NotificationRepository.1
            @Override // retrofit2.Callback
            public void onResponse(Call<NotificationResponse> call, Response<NotificationResponse> response) {
                Log.d("NotificationRepository", "Response: " + response.body());
                if (response.isSuccessful()) {
                    mutableLiveData.setValue(response.body());
                } else {
                    mutableLiveData.setValue(null);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<NotificationResponse> call, Throwable t) {
                Log.d("NotificationRepository", "Response: " + t.getMessage());
                mutableLiveData.setValue(null);
            }
        });
        return mutableLiveData;
    }

    public void markAllRead(String token) {
        this.apiService.markAllRead(token).enqueue(new Callback<Void>() { // from class: com.stardima.repository.NotificationRepository.2
            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
            }
        });
    }
}

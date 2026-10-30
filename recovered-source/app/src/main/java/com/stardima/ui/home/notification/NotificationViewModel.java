package com.stardima.ui.home.notification;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.repository.NotificationRepository;
import com.stardima.response.NotificationResponse;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationViewModel extends AndroidViewModel {
    private NotificationRepository repository;

    public NotificationViewModel(Application application) {
        super(application);
        this.repository = new NotificationRepository((ApiService) ApiClient.getRetrofit(application.getApplicationContext()).create(ApiService.class));
    }

    public LiveData<NotificationResponse> getNotifications(String token, int page) {
        return this.repository.getNotifications(token, page);
    }

    public void markAllRead(String token) {
        this.repository.markAllRead(token);
    }
}

package com.stardima.ui.more;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.stardima.managers.FirebaseAuthManager;

/* JADX INFO: loaded from: classes3.dex */
public class SettingsViewModel extends ViewModel {
    private final MutableLiveData<String> serverUrl = new MutableLiveData<>();

    public void saveServerUrl(Context context, String url) {
        context.getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0).edit().putString("server_url", url).apply();
        this.serverUrl.postValue(url);
    }

    public LiveData<String> getServerUrl() {
        return this.serverUrl;
    }
}

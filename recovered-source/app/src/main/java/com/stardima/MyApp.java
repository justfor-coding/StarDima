package com.stardima;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.multidex.MultiDex;
import com.onesignal.OneSignal;
import com.stardima.db.AppDatabase;
import com.stardima.extractor.LinkExtractor;
import com.stardima.managers.AdsManager;
import com.stardima.managers.DownloadManage;
import com.stardima.ui.tools.NotificationActionHelper;
import com.vanniktech.emoji.EmojiManager;
import com.vanniktech.emoji.ios.IosEmojiProvider;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class MyApp extends Application {
    private static final String ONESIGNAL_APP_ID = "abc66923-56c7-438c-a8af-98be44df3870";
    private static final String TAG = "MyApp";
    private static MyApp instance;
    private AppDatabase appDatabase;
    private LinkExtractor linkExtractor;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        if (instance == null) {
            instance = this;
        }
        AdsManager.getInstance().init(this);
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);
        OneSignal.setNotificationOpenedHandler(new NotificationActionHelper(this));
        EmojiManager.install(new IosEmojiProvider());
        DownloadManage.getInstance(this);
        Log.d(TAG, "DownloadManage singleton initialized.");
        this.appDatabase = new AppDatabase(this);
        Log.d(TAG, "Room database initialized.");
    }

    public static MyApp getInstance() {
        return instance;
    }

    public void showCustomToast(String message, int iconResId) {
        View viewInflate = LayoutInflater.from(getApplicationContext()).inflate(R.layout.custom_toast, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.toast_text)).setText(message);
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(0);
        toast.setView(viewInflate);
        toast.setGravity(17, 0, 0);
        toast.show();
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }
}

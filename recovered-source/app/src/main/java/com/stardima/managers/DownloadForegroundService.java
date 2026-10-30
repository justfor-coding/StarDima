package com.stardima.managers;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.stardima.MainActivity;
import com.tonyodev.fetch2.Fetch;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadForegroundService extends Service {
    private static final String CHANNEL_ID = "download_channel";
    private static final int NOTIFICATION_ID = 1;
    private Fetch fetch;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        startForeground(1, buildPersistentNotification("جاري التحضير..."));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(1, buildPersistentNotification("جاري التحميل..."));
        return 3;
    }

    private Notification buildPersistentNotification(String text) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("open_fragment", "downloads");
        intent.setFlags(335544320);
        return new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("Stardima Downloader").setContentText(text).setSmallIcon(R.drawable.stat_sys_download).setContentIntent(PendingIntent.getActivity(this, 0, intent, 201326592)).setOngoing(true).setSilent(true).setPriority(-1).build();
    }

    private void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, "Download Service", 2);
        notificationChannel.setDescription("Keeps batch downloads alive in background");
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}

package com.stardima.ui.tools;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadUtils {
    public static String getETAString(long etaInMillis) {
        if (etaInMillis < 0) {
            return "calculating...";
        }
        long j = etaInMillis / 1000;
        long j2 = j / 3600;
        long j3 = j % 3600;
        long j4 = j3 / 60;
        long j5 = j3 % 60;
        if (j2 > 0) {
            return String.format(Locale.ENGLISH, "%dh %02dm", Long.valueOf(j2), Long.valueOf(j4));
        }
        if (j4 > 0) {
            return String.format(Locale.ENGLISH, "%dm %02ds", Long.valueOf(j4), Long.valueOf(j5));
        }
        return String.format(Locale.ENGLISH, "%ds", Long.valueOf(j5));
    }

    public static String getDownloadSpeedString(long bytesPerSecond) {
        if (bytesPerSecond < 1024) {
            return String.format(Locale.ENGLISH, "%d B/s", Long.valueOf(bytesPerSecond));
        }
        if (bytesPerSecond < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return String.format(Locale.ENGLISH, "%.1f KB/s", Float.valueOf(bytesPerSecond / 1024.0f));
        }
        return String.format(Locale.ENGLISH, "%.1f MB/s", Float.valueOf(bytesPerSecond / 1048576.0f));
    }

    public static String getProgressText(long downloadedBytes, long totalBytes) {
        if (totalBytes <= 0) {
            return "0 MB / 0 MB";
        }
        return String.format(Locale.getDefault(), "%s MB / %s MB", String.format(Locale.getDefault(), "%.2f", Float.valueOf(downloadedBytes / 1048576.0f)), String.format(Locale.getDefault(), "%.2f", Float.valueOf(totalBytes / 1048576.0f)));
    }
}

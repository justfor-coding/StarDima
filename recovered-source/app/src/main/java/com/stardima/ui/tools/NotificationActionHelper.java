package com.stardima.ui.tools;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.onesignal.OSNotificationOpenedResult;
import com.onesignal.OneSignal;
import com.stardima.MainActivity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationActionHelper implements OneSignal.OSNotificationOpenedHandler {
    private static final String TAG = "NotificationHelper";
    private final Application application;

    public NotificationActionHelper(Application application) {
        this.application = application;
    }

    @Override // com.onesignal.OneSignal.OSNotificationOpenedHandler
    public void notificationOpened(OSNotificationOpenedResult result) {
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONObject additionalData = result.getNotification().getAdditionalData();
        String strOptString6 = "";
        String str2 = "";
        if (additionalData != null) {
            strOptString6 = additionalData.optString("action_type", "");
            String strOptString7 = additionalData.optString("video_id", "");
            strOptString = additionalData.optString("url", "");
            strOptString2 = additionalData.optString("title", "");
            strOptString3 = additionalData.optString("message", "");
            strOptString4 = additionalData.optString("room_code", "");
            strOptString5 = additionalData.optString("host_name", "");
            String strOptString8 = additionalData.optString("video_title", "");
            Log.d(TAG, "Notif Data: Type=" + strOptString6 + " Room=" + strOptString4);
            str = strOptString8;
            str2 = strOptString7;
        } else {
            str = "";
            strOptString = str;
            strOptString2 = strOptString;
            strOptString3 = strOptString2;
            strOptString4 = strOptString3;
            strOptString5 = strOptString4;
        }
        Intent intent = new Intent(this.application, (Class<?>) MainActivity.class);
        intent.setFlags(268566528);
        strOptString6.hashCode();
        switch (strOptString6) {
            case "url":
                if (!strOptString.isEmpty()) {
                    if (!strOptString.startsWith("http://") && !strOptString.startsWith("https://")) {
                        strOptString = "http://" + strOptString;
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(strOptString));
                    intent2.setFlags(268435456);
                    this.application.startActivity(intent2);
                    break;
                }
                break;
            case "video":
                intent.putExtra("OPEN_VIDEO", true);
                intent.putExtra("VIDEO_ID", str2);
                this.application.startActivity(intent);
                break;
            case "announcement":
                intent.putExtra("SHOW_ANNOUNCEMENT", true);
                intent.putExtra("ANNOUNCEMENT_TITLE", strOptString2);
                intent.putExtra("ANNOUNCEMENT_MESSAGE", strOptString3);
                this.application.startActivity(intent);
                break;
            case "watch_party":
                if (!strOptString4.isEmpty()) {
                    intent.putExtra("OPEN_WATCH_PARTY", true);
                    intent.putExtra("ROOM_CODE", strOptString4);
                    intent.putExtra("VIDEO_ID", str2);
                    intent.putExtra("HOST_NAME", strOptString5);
                    intent.putExtra("VIDEO_TITLE", str);
                    this.application.startActivity(intent);
                    break;
                }
                break;
            default:
                this.application.startActivity(intent);
                break;
        }
    }
}

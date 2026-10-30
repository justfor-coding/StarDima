package com.stardima.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import com.stardima.SplashScreen;
import com.stardima.ui.tools.IOSDialog;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerManager {
    private static final String KEY_DEFAULT_PLAYER = "default_player_pkg";
    public static final String PLAYER_LITE = "app.Playvoro.player";
    public static final String PLAYER_PRO = "com.wiplayer.plus";
    private static final String PREF_NAME = "player_prefs";

    public interface PlayerSelectionCallback {
        void onPlayerSelected(String packageName);
    }

    public static void showPlayerSelectionDialog(final Context context, final PlayerSelectionCallback callback) {
        String string = context.getSharedPreferences(PREF_NAME, 0).getString(KEY_DEFAULT_PLAYER, null);
        if (string != null && isPlayerInstalled(context, string)) {
            handleSelection(context, string, callback);
        } else {
            new IOSDialog.Builder(context).setTitle("اختر مشغل الفيديو").setMessage("يرجى اختيار المشغل المناسب لجهازك:").setPositiveButton("Playvoro (للشاشات والأجهزة الضعيفة)", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PlayerManager.lambda$showPlayerSelectionDialog$0(context, callback, dialogInterface, i);
                }
            }).setNeutralButton("WiPlayer Pro (لأداء أقوى)", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PlayerManager.lambda$showPlayerSelectionDialog$1(context, callback, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }
    }

    static /* synthetic */ void lambda$showPlayerSelectionDialog$0(Context context, PlayerSelectionCallback playerSelectionCallback, DialogInterface dialogInterface, int i) {
        handleSelection(context, PLAYER_LITE, playerSelectionCallback);
        dialogInterface.dismiss();
    }

    static /* synthetic */ void lambda$showPlayerSelectionDialog$1(Context context, PlayerSelectionCallback playerSelectionCallback, DialogInterface dialogInterface, int i) {
        handleSelection(context, PLAYER_PRO, playerSelectionCallback);
        dialogInterface.dismiss();
    }

    public static void showPlayerSelectionDialogWithReset(final Context context, final PlayerSelectionCallback callback) {
        new IOSDialog.Builder(context).setTitle("اختر مشغل الفيديو").setMessage("يرجى اختيار المشغل المناسب لجهازك:").setPositiveButton("Playvoro (الأساسي)", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PlayerManager.lambda$showPlayerSelectionDialogWithReset$3(context, callback, dialogInterface, i);
            }
        }).setNeutralButton("WiPlayer Pro (المتقدم)", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PlayerManager.lambda$showPlayerSelectionDialogWithReset$4(context, callback, dialogInterface, i);
            }
        }).setNegativeButton("تلقائي (سؤال دائماً)", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PlayerManager.lambda$showPlayerSelectionDialogWithReset$5(context, callback, dialogInterface, i);
            }
        }).show();
    }

    static /* synthetic */ void lambda$showPlayerSelectionDialogWithReset$3(Context context, PlayerSelectionCallback playerSelectionCallback, DialogInterface dialogInterface, int i) {
        handleSelection(context, PLAYER_LITE, playerSelectionCallback);
        dialogInterface.dismiss();
    }

    static /* synthetic */ void lambda$showPlayerSelectionDialogWithReset$4(Context context, PlayerSelectionCallback playerSelectionCallback, DialogInterface dialogInterface, int i) {
        handleSelection(context, PLAYER_PRO, playerSelectionCallback);
        dialogInterface.dismiss();
    }

    static /* synthetic */ void lambda$showPlayerSelectionDialogWithReset$5(Context context, PlayerSelectionCallback playerSelectionCallback, DialogInterface dialogInterface, int i) {
        context.getSharedPreferences(PREF_NAME, 0).edit().remove(KEY_DEFAULT_PLAYER).apply();
        playerSelectionCallback.onPlayerSelected(null);
        dialogInterface.dismiss();
    }

    private static void handleSelection(Context context, String pkg, PlayerSelectionCallback callback) {
        if (isPlayerInstalled(context, pkg)) {
            String installedVersion = getInstalledVersion(context, pkg);
            String requiredVersion = getRequiredVersion(context, pkg);
            if (isVersionLower(installedVersion, requiredVersion)) {
                showUpdateRequiredDialog(context, pkg, installedVersion, requiredVersion);
                return;
            } else {
                callback.onPlayerSelected(pkg);
                return;
            }
        }
        showDownloadDialog(context, pkg);
    }

    private static String getInstalledVersion(Context context, String packageName) {
        try {
            return context.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "0.0.0";
        }
    }

    private static String getRequiredVersion(Context context, String packageName) {
        if (PLAYER_PRO.equals(packageName)) {
            return SplashScreen.getWiPlayerVersion(context);
        }
        if (PLAYER_LITE.equals(packageName)) {
            return SplashScreen.getPlayVoroVersion(context);
        }
        return "1.0.0";
    }

    private static boolean isVersionLower(String current, String target) {
        int i;
        int i2;
        if (current != null && target != null) {
            String strReplaceAll = current.replaceAll("[^0-9.]", "");
            String strReplaceAll2 = target.replaceAll("[^0-9.]", "");
            String[] strArrSplit = strReplaceAll.split("\\.");
            String[] strArrSplit2 = strReplaceAll2.split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i3 = 0;
            while (i3 < iMax) {
                try {
                    i = i3 < strArrSplit.length ? Integer.parseInt(strArrSplit[i3]) : 0;
                    try {
                        i2 = i3 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i3]) : 0;
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i = 0;
                }
                if (i < i2) {
                    return true;
                }
                if (i > i2) {
                    return false;
                }
                i3++;
            }
        }
        return false;
    }

    private static void showUpdateRequiredDialog(final Context context, String packageName, String current, String target) {
        final String downloadUrl = getDownloadUrl(context, packageName);
        new IOSDialog.Builder(context).setTitle("تحديث المشغل مطلوب").setMessage("إصدار " + (PLAYER_PRO.equals(packageName) ? "WiPlayer Pro" : "Playvoro") + " لديك (" + current + ") قديم. مطلوب إصدار " + target + " على الأقل للعمل مع التطبيق.").setPositiveButton("تحديث الآن", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PlayerManager.lambda$showUpdateRequiredDialog$6(downloadUrl, context, dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    static /* synthetic */ void lambda$showUpdateRequiredDialog$6(String str, Context context, DialogInterface dialogInterface, int i) {
        if (str != null && !str.isEmpty()) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } else {
            Toast.makeText(context, "رابط التحديث غير متوفر حالياً", 0).show();
        }
    }

    public static void setAsDefault(Context context, String pkg) {
        context.getSharedPreferences(PREF_NAME, 0).edit().putString(KEY_DEFAULT_PLAYER, pkg).apply();
    }

    public static boolean isPlayerInstalled(Context context, String packageName) {
        try {
            context.getPackageManager().getPackageInfo(packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private static void showDownloadDialog(final Context context, String packageName) {
        final String downloadUrl = getDownloadUrl(context, packageName);
        new IOSDialog.Builder(context).setTitle("المشغل غير مثبت").setMessage("هذا المشغل غير موجود على جهازك. هل تريد تحميله الآن؟").setPositiveButton("تحميل", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(downloadUrl)));
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.utils.PlayerManager$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    public static void launchPlayer(Context context, String packageName, Intent baseIntent) {
        baseIntent.setComponent(new ComponentName(packageName, packageName + ".MainActivity"));
        baseIntent.addFlags(268435457);
        if (baseIntent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(baseIntent);
        } else {
            Toast.makeText(context, "حدث خطأ في تشغيل المشغل", 0).show();
        }
    }

    private static String getDownloadUrl(Context context, String packageName) {
        String playVoroUrl;
        if (!PLAYER_PRO.equals(packageName)) {
            return (!PLAYER_LITE.equals(packageName) || (playVoroUrl = SplashScreen.getPlayVoroUrl(context)) == null || playVoroUrl.isEmpty()) ? "https://stardima.app/" : playVoroUrl;
        }
        String wiPlayerUrl = SplashScreen.getWiPlayerUrl(context);
        return (wiPlayerUrl == null || wiPlayerUrl.isEmpty()) ? "https://stardima.app/" : wiPlayerUrl;
    }
}

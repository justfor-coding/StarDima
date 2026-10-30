package com.stardima.ui.tools;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class FileUtils {
    private static final String TAG = "FileUtils";

    public static boolean deleteFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            Log.w(TAG, "File path is null or empty, cannot delete.");
            return true;
        }
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                Log.w(TAG, "File did not exist, nothing to delete: " + filePath);
                return true;
            }
            if (file.delete()) {
                Log.i(TAG, "Successfully deleted file: " + filePath);
                return true;
            }
            Log.e(TAG, "Failed to delete file: " + filePath);
            return false;
        } catch (SecurityException e) {
            Log.e(TAG, "SecurityException while trying to delete file: " + filePath, e);
            return false;
        }
    }
}

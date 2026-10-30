package com.stardima.managers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.stardima.db.AppDatabase;
import com.stardima.ui.tools.CryptoManager;

/* JADX INFO: loaded from: classes3.dex */
public class SecureSettingsManager {
    private static SecureSettingsManager instance;
    private final AppDatabase dbHelper;

    public SecureSettingsManager(Context context) {
        this.dbHelper = AppDatabase.getInstance(context);
    }

    public static synchronized SecureSettingsManager getInstance(Context context) {
        if (instance == null) {
            instance = new SecureSettingsManager(context.getApplicationContext());
        }
        return instance;
    }

    public void putString(String key, String value) {
        if (value == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("key_col", key);
            contentValues.put("value_col", CryptoManager.encrypt(value));
            writableDatabase.insertWithOnConflict("secure_settings", null, contentValues, 5);
        } catch (Exception e) {
            Log.e("SecureSettings", "Error saving setting: " + key, e);
        }
    }

    public String getString(String key, String defValue) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.dbHelper.getReadableDatabase().query("secure_settings", new String[]{"value_col"}, "key_col = ?", new String[]{key}, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String strDecrypt = CryptoManager.decrypt(cursorQuery.getString(0));
                if (strDecrypt != null) {
                    defValue = strDecrypt;
                }
                return defValue;
            }
            if (cursorQuery != null) {
                return defValue;
            }
        } catch (Exception e) {
            Log.e("SecureSettings", "Error reading setting: " + key, e);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return defValue;
    }

    public void putLong(String key, long value) {
        putString(key, String.valueOf(value));
    }

    public long getLong(String key, long defValue) {
        String string = getString(key, null);
        if (string == null) {
            return defValue;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return defValue;
        }
    }

    public void putInt(String key, int value) {
        putString(key, String.valueOf(value));
    }

    public int getInt(String key, int defValue) {
        String string = getString(key, null);
        if (string == null) {
            return defValue;
        }
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            return defValue;
        }
    }

    public void putBoolean(String key, boolean value) {
        putString(key, String.valueOf(value));
    }

    public boolean getBoolean(String key, boolean defValue) {
        String string = getString(key, null);
        return string != null ? Boolean.parseBoolean(string) : defValue;
    }

    public void remove(String key) {
        try {
            this.dbHelper.getWritableDatabase().delete("secure_settings", "key_col = ?", new String[]{key});
        } catch (Exception unused) {
        }
    }
}

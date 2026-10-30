package com.stardima.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class AppDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "jcartoon_app.db";
    private static final int DATABASE_VERSION = 3;
    private static final String TAG = "AppDatabase";
    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = new AppDatabase(context.getApplicationContext());
        }
        return instance;
    }

    public AppDatabase(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        createAllTables(db);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "Upgrading database from version " + oldVersion + " to " + newVersion);
        if (oldVersion < 2) {
            safeCreateTable(db, "secure_settings", "CREATE TABLE IF NOT EXISTS secure_settings (key_col TEXT PRIMARY KEY,value_col TEXT)");
        }
        if (oldVersion < 3) {
            safeAddColumn(db, "downloads", "downloadedBytes", "INTEGER DEFAULT 0");
            safeAddColumn(db, "downloads", "totalBytes", "INTEGER DEFAULT 0");
            safeAddColumn(db, "downloads", "createdAt", "INTEGER DEFAULT 0");
            safeAddColumn(db, "downloads", "autoRetryAttempts", "INTEGER DEFAULT 0");
            safeAddColumn(db, "downloads", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "TEXT DEFAULT NULL");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        dropAllTables(db);
        onCreate(db);
    }

    private void safeAddColumn(SQLiteDatabase db, String tableName, String columnName, String columnDef) {
        if (!columnExists(db, tableName, columnName)) {
            try {
                db.execSQL("ALTER TABLE " + tableName + " ADD COLUMN " + columnName + " " + columnDef);
                Log.d(TAG, "Added column " + columnName + " to " + tableName);
                return;
            } catch (Exception e) {
                Log.e(TAG, "Failed to add column " + columnName + ": " + e.getMessage());
                return;
            }
        }
        Log.d(TAG, "Column " + columnName + " already exists in " + tableName + ", skipping");
    }

    private void safeCreateTable(SQLiteDatabase db, String tableName, String createSql) {
        if (tableExists(db, tableName)) {
            return;
        }
        try {
            db.execSQL(createSql);
            Log.d(TAG, "Created table " + tableName);
        } catch (Exception e) {
            Log.e(TAG, "Failed to create table " + tableName + ": " + e.getMessage());
        }
    }

    private boolean columnExists(SQLiteDatabase db, String tableName, String columnName) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = db.rawQuery("PRAGMA table_info(" + tableName + ")", null);
                if (cursorRawQuery != null) {
                    int columnIndex = cursorRawQuery.getColumnIndex("name");
                    while (cursorRawQuery.moveToNext()) {
                        if (cursorRawQuery.getString(columnIndex).equals(columnName)) {
                            return true;
                        }
                    }
                }
                if (cursorRawQuery == null) {
                    return false;
                }
            } catch (Exception e) {
                Log.e(TAG, "Error checking column existence: " + e.getMessage());
                if (cursorRawQuery == null) {
                    return false;
                }
            }
            return false;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    private boolean tableExists(SQLiteDatabase db, String tableName) {
        boolean z = false;
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name=?", new String[]{tableName});
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    z = true;
                }
                return z;
            } catch (Exception e) {
                Log.e(TAG, "Error checking table existence: " + e.getMessage());
                return false;
            }
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    private void createAllTables(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS videos (videoId INTEGER PRIMARY KEY, videoName TEXT NOT NULL, videoType TEXT NOT NULL, videoPoster TEXT, description TEXT, rating REAL, status TEXT, releaseDate TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS seasons (seasonId INTEGER PRIMARY KEY, seriesId INTEGER NOT NULL, seasonNumber INTEGER, FOREIGN KEY(seriesId) REFERENCES videos(videoId) ON DELETE CASCADE)");
        db.execSQL("CREATE TABLE IF NOT EXISTS episodes (episodeId INTEGER PRIMARY KEY, seasonId INTEGER NOT NULL, episodeNumber INTEGER, episodeName TEXT, duration TEXT, filePath TEXT, status TEXT, FOREIGN KEY(seasonId) REFERENCES seasons(seasonId) ON DELETE CASCADE)");
        db.execSQL("CREATE TABLE IF NOT EXISTS downloads (downloadId INTEGER PRIMARY KEY, videoId INTEGER, episodeId INTEGER, file TEXT, url TEXT, progress INTEGER DEFAULT 0, status TEXT, downloadedBytes INTEGER DEFAULT 0, totalBytes INTEGER DEFAULT 0, createdAt INTEGER DEFAULT 0, autoRetryAttempts INTEGER DEFAULT 0, error TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS seen_episodes (id INTEGER PRIMARY KEY AUTOINCREMENT, episodeId INTEGER NOT NULL, seenAt INTEGER NOT NULL, UNIQUE(episodeId))");
        db.execSQL("CREATE TABLE IF NOT EXISTS tabs (tabId INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, image TEXT, type TEXT, options TEXT, isSelected INTEGER DEFAULT 0, orderIndex INTEGER DEFAULT 0)");
        db.execSQL("CREATE TABLE IF NOT EXISTS secure_settings (key_col TEXT PRIMARY KEY, value_col TEXT)");
    }

    private void dropAllTables(SQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS videos");
        db.execSQL("DROP TABLE IF EXISTS seasons");
        db.execSQL("DROP TABLE IF EXISTS episodes");
        db.execSQL("DROP TABLE IF EXISTS downloads");
        db.execSQL("DROP TABLE IF EXISTS seen_episodes");
        db.execSQL("DROP TABLE IF EXISTS tabs");
        db.execSQL("DROP TABLE IF EXISTS secure_settings");
    }
}

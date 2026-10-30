package com.stardima.db;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class AppExecutors {
    private static final int THREAD_COUNT = 3;
    private static volatile AppExecutors instance;
    private final Executor diskIO;
    private final Executor mainThread;
    private final Executor networkIO;

    private AppExecutors(Executor diskIO, Executor networkIO, Executor mainThread) {
        this.diskIO = diskIO;
        this.networkIO = networkIO;
        this.mainThread = mainThread;
    }

    public static AppExecutors getInstance() {
        if (instance == null) {
            synchronized (AppExecutors.class) {
                if (instance == null) {
                    instance = new AppExecutors(Executors.newSingleThreadExecutor(), Executors.newFixedThreadPool(3), new MainThreadExecutor());
                }
            }
        }
        return instance;
    }

    public Executor diskIO() {
        return this.diskIO;
    }

    public Executor networkIO() {
        return this.networkIO;
    }

    public Executor mainThread() {
        return this.mainThread;
    }

    private static class MainThreadExecutor implements Executor {
        private final Handler mainHandler;

        private MainThreadExecutor() {
            this.mainHandler = new Handler(Looper.getMainLooper());
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            if (command != null) {
                this.mainHandler.post(command);
            }
        }
    }
}

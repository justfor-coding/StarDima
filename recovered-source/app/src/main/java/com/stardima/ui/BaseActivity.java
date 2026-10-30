package com.stardima.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.stardima.managers.TraceManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseActivity extends AppCompatActivity {
    protected int getEpisodeId() {
        return 0;
    }

    protected int getVideoId() {
        return 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        TraceManager.getInstance().trackPage(getClass().getSimpleName(), getVideoId(), getEpisodeId());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        TraceManager.getInstance().flushIfMatch(getClass().getSimpleName());
    }
}

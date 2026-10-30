package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.media3.ui.PlayerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityVideoPlayerBinding implements ViewBinding {
    public final PlayerView playerView;
    public final ProgressBar progressBar;
    private final FrameLayout rootView;

    private ActivityVideoPlayerBinding(FrameLayout rootView, PlayerView playerView, ProgressBar progressBar) {
        this.rootView = rootView;
        this.playerView = playerView;
        this.progressBar = progressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityVideoPlayerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityVideoPlayerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_video_player, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityVideoPlayerBinding bind(View rootView) {
        int i = R.id.player_view;
        PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, R.id.player_view);
        if (playerView != null) {
            i = R.id.progress_bar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
            if (progressBar != null) {
                return new ActivityVideoPlayerBinding((FrameLayout) rootView, playerView, progressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

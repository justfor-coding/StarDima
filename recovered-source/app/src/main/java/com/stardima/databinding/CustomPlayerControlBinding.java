package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomPlayerControlBinding implements ViewBinding {
    public final TextView exoDuration;
    public final ImageButton exoFullscreen;
    public final ImageButton exoPlayPause;
    public final TextView exoPosition;
    public final DefaultTimeBar exoProgress;
    private final LinearLayout rootView;

    private CustomPlayerControlBinding(LinearLayout rootView, TextView exoDuration, ImageButton exoFullscreen, ImageButton exoPlayPause, TextView exoPosition, DefaultTimeBar exoProgress) {
        this.rootView = rootView;
        this.exoDuration = exoDuration;
        this.exoFullscreen = exoFullscreen;
        this.exoPlayPause = exoPlayPause;
        this.exoPosition = exoPosition;
        this.exoProgress = exoProgress;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static CustomPlayerControlBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CustomPlayerControlBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.custom_player_control, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CustomPlayerControlBinding bind(View rootView) {
        int i = R.id.exo_duration;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.exo_duration);
        if (textView != null) {
            i = R.id.exo_fullscreen;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.exo_fullscreen);
            if (imageButton != null) {
                i = R.id.exo_play_pause;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.exo_play_pause);
                if (imageButton2 != null) {
                    i = R.id.exo_position;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.exo_position);
                    if (textView2 != null) {
                        i = R.id.exo_progress;
                        DefaultTimeBar defaultTimeBar = (DefaultTimeBar) ViewBindings.findChildViewById(rootView, R.id.exo_progress);
                        if (defaultTimeBar != null) {
                            return new CustomPlayerControlBinding((LinearLayout) rootView, textView, imageButton, imageButton2, textView2, defaultTimeBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.DefaultTimeBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomPlayerControlViewBinding implements ViewBinding {
    public final LinearLayout bottomInfo;
    public final ImageView btnAirplay;
    public final ImageView btnAudioTracks;
    public final ImageView btnPip;
    public final ImageView btnSubtitle;
    public final LinearLayout centerControls;
    public final TextView exoDuration;
    public final ImageView exoFfwd;
    public final ImageView exoPlayPause;
    public final TextView exoPosition;
    public final DefaultTimeBar exoProgress;
    public final ImageView exoRew;
    private final ConstraintLayout rootView;
    public final LinearLayout topRightControls;
    public final TextView tvSpeedIndicator;

    private CustomPlayerControlViewBinding(ConstraintLayout rootView, LinearLayout bottomInfo, ImageView btnAirplay, ImageView btnAudioTracks, ImageView btnPip, ImageView btnSubtitle, LinearLayout centerControls, TextView exoDuration, ImageView exoFfwd, ImageView exoPlayPause, TextView exoPosition, DefaultTimeBar exoProgress, ImageView exoRew, LinearLayout topRightControls, TextView tvSpeedIndicator) {
        this.rootView = rootView;
        this.bottomInfo = bottomInfo;
        this.btnAirplay = btnAirplay;
        this.btnAudioTracks = btnAudioTracks;
        this.btnPip = btnPip;
        this.btnSubtitle = btnSubtitle;
        this.centerControls = centerControls;
        this.exoDuration = exoDuration;
        this.exoFfwd = exoFfwd;
        this.exoPlayPause = exoPlayPause;
        this.exoPosition = exoPosition;
        this.exoProgress = exoProgress;
        this.exoRew = exoRew;
        this.topRightControls = topRightControls;
        this.tvSpeedIndicator = tvSpeedIndicator;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static CustomPlayerControlViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CustomPlayerControlViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.custom_player_control_view, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CustomPlayerControlViewBinding bind(View rootView) {
        int i = R.id.bottom_info;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bottom_info);
        if (linearLayout != null) {
            i = R.id.btn_airplay;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_airplay);
            if (imageView != null) {
                i = R.id.btn_audio_tracks;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_audio_tracks);
                if (imageView2 != null) {
                    i = R.id.btn_pip;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_pip);
                    if (imageView3 != null) {
                        i = R.id.btn_subtitle;
                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_subtitle);
                        if (imageView4 != null) {
                            i = R.id.center_controls;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.center_controls);
                            if (linearLayout2 != null) {
                                i = R.id.exo_duration;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.exo_duration);
                                if (textView != null) {
                                    i = R.id.exo_ffwd;
                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.exo_ffwd);
                                    if (imageView5 != null) {
                                        i = R.id.exo_play_pause;
                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.exo_play_pause);
                                        if (imageView6 != null) {
                                            i = R.id.exo_position;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.exo_position);
                                            if (textView2 != null) {
                                                i = R.id.exo_progress;
                                                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) ViewBindings.findChildViewById(rootView, R.id.exo_progress);
                                                if (defaultTimeBar != null) {
                                                    i = R.id.exo_rew;
                                                    ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.exo_rew);
                                                    if (imageView7 != null) {
                                                        i = R.id.top_right_controls;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.top_right_controls);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.tv_speed_indicator;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_speed_indicator);
                                                            if (textView3 != null) {
                                                                return new CustomPlayerControlViewBinding((ConstraintLayout) rootView, linearLayout, imageView, imageView2, imageView3, imageView4, linearLayout2, textView, imageView5, imageView6, textView2, defaultTimeBar, imageView7, linearLayout3, textView3);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

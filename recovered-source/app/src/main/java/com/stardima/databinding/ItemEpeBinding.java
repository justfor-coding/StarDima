package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemEpeBinding implements ViewBinding {
    public final LinearLayout episodeInfo;
    public final TextView episodeTitle;
    public final ImageView eyenoIcon;
    public final FrameLayout playButton;
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final MaterialCardView thumbnailContainer;
    public final ImageView thumbnailImage;

    private ItemEpeBinding(ConstraintLayout rootView, LinearLayout episodeInfo, TextView episodeTitle, ImageView eyenoIcon, FrameLayout playButton, ProgressBar progressBar, MaterialCardView thumbnailContainer, ImageView thumbnailImage) {
        this.rootView = rootView;
        this.episodeInfo = episodeInfo;
        this.episodeTitle = episodeTitle;
        this.eyenoIcon = eyenoIcon;
        this.playButton = playButton;
        this.progressBar = progressBar;
        this.thumbnailContainer = thumbnailContainer;
        this.thumbnailImage = thumbnailImage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemEpeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemEpeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_epe, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemEpeBinding bind(View rootView) {
        int i = R.id.episode_info;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.episode_info);
        if (linearLayout != null) {
            i = R.id.episode_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.episode_title);
            if (textView != null) {
                i = R.id.eyeno_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.eyeno_icon);
                if (imageView != null) {
                    i = R.id.play_button;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.play_button);
                    if (frameLayout != null) {
                        i = R.id.progress_bar;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                        if (progressBar != null) {
                            i = R.id.thumbnail_container;
                            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.thumbnail_container);
                            if (materialCardView != null) {
                                i = R.id.thumbnail_image;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.thumbnail_image);
                                if (imageView2 != null) {
                                    return new ItemEpeBinding((ConstraintLayout) rootView, linearLayout, textView, imageView, frameLayout, progressBar, materialCardView, imageView2);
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

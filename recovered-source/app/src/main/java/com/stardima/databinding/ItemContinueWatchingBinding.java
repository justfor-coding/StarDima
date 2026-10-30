package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemContinueWatchingBinding implements ViewBinding {
    public final ImageView closedeletevideo;
    public final TextView durationText;
    public final FrameLayout playButton;
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final TextView subtitleText;
    public final FrameLayout thumbnailContainer;
    public final ImageView thumbnailImage;
    public final TextView titleText;

    private ItemContinueWatchingBinding(ConstraintLayout rootView, ImageView closedeletevideo, TextView durationText, FrameLayout playButton, ProgressBar progressBar, TextView subtitleText, FrameLayout thumbnailContainer, ImageView thumbnailImage, TextView titleText) {
        this.rootView = rootView;
        this.closedeletevideo = closedeletevideo;
        this.durationText = durationText;
        this.playButton = playButton;
        this.progressBar = progressBar;
        this.subtitleText = subtitleText;
        this.thumbnailContainer = thumbnailContainer;
        this.thumbnailImage = thumbnailImage;
        this.titleText = titleText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemContinueWatchingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemContinueWatchingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_continue_watching, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemContinueWatchingBinding bind(View rootView) {
        int i = R.id.closedeletevideo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.closedeletevideo);
        if (imageView != null) {
            i = R.id.duration_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.duration_text);
            if (textView != null) {
                i = R.id.play_button;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.play_button);
                if (frameLayout != null) {
                    i = R.id.progress_bar;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                    if (progressBar != null) {
                        i = R.id.subtitle_text;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle_text);
                        if (textView2 != null) {
                            i = R.id.thumbnail_container;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.thumbnail_container);
                            if (frameLayout2 != null) {
                                i = R.id.thumbnail_image;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.thumbnail_image);
                                if (imageView2 != null) {
                                    i = R.id.title_text;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title_text);
                                    if (textView3 != null) {
                                        return new ItemContinueWatchingBinding((ConstraintLayout) rootView, imageView, textView, frameLayout, progressBar, textView2, frameLayout2, imageView2, textView3);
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

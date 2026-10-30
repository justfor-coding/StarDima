package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemDownloadedMovieBinding implements ViewBinding {
    public final FrameLayout actionContainer;
    public final CardView cardThumbnail;
    public final ImageView ivActionIcon;
    public final ImageView ivPoster;
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final TextView tvFileSize;
    public final TextView tvStatusText;
    public final TextView tvTitle;
    public final ProgressBar watchProgressBar;

    private ItemDownloadedMovieBinding(ConstraintLayout rootView, FrameLayout actionContainer, CardView cardThumbnail, ImageView ivActionIcon, ImageView ivPoster, ProgressBar progressBar, TextView tvFileSize, TextView tvStatusText, TextView tvTitle, ProgressBar watchProgressBar) {
        this.rootView = rootView;
        this.actionContainer = actionContainer;
        this.cardThumbnail = cardThumbnail;
        this.ivActionIcon = ivActionIcon;
        this.ivPoster = ivPoster;
        this.progressBar = progressBar;
        this.tvFileSize = tvFileSize;
        this.tvStatusText = tvStatusText;
        this.tvTitle = tvTitle;
        this.watchProgressBar = watchProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemDownloadedMovieBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemDownloadedMovieBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_downloaded_movie, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemDownloadedMovieBinding bind(View rootView) {
        int i = R.id.action_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.action_container);
        if (frameLayout != null) {
            i = R.id.card_thumbnail;
            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.card_thumbnail);
            if (cardView != null) {
                i = R.id.iv_action_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_action_icon);
                if (imageView != null) {
                    i = R.id.iv_poster;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_poster);
                    if (imageView2 != null) {
                        i = R.id.progress_bar;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                        if (progressBar != null) {
                            i = R.id.tv_file_size;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_file_size);
                            if (textView != null) {
                                i = R.id.tv_status_text;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_status_text);
                                if (textView2 != null) {
                                    i = R.id.tv_title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_title);
                                    if (textView3 != null) {
                                        i = R.id.watch_progress_bar;
                                        ProgressBar progressBar2 = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.watch_progress_bar);
                                        if (progressBar2 != null) {
                                            return new ItemDownloadedMovieBinding((ConstraintLayout) rootView, frameLayout, cardView, imageView, imageView2, progressBar, textView, textView2, textView3, progressBar2);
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

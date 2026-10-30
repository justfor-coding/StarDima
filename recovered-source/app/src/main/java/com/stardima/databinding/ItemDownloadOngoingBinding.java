package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemDownloadOngoingBinding implements ViewBinding {
    public final ImageView btnCancel;
    public final ImageView btnPauseResume;
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final TextView tvFilename;
    public final TextView tvStats;
    public final TextView tvTitle;

    private ItemDownloadOngoingBinding(ConstraintLayout rootView, ImageView btnCancel, ImageView btnPauseResume, ProgressBar progressBar, TextView tvFilename, TextView tvStats, TextView tvTitle) {
        this.rootView = rootView;
        this.btnCancel = btnCancel;
        this.btnPauseResume = btnPauseResume;
        this.progressBar = progressBar;
        this.tvFilename = tvFilename;
        this.tvStats = tvStats;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemDownloadOngoingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemDownloadOngoingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_download_ongoing, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemDownloadOngoingBinding bind(View rootView) {
        int i = R.id.btn_cancel;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_cancel);
        if (imageView != null) {
            i = R.id.btn_pause_resume;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_pause_resume);
            if (imageView2 != null) {
                i = R.id.progress_bar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                if (progressBar != null) {
                    i = R.id.tv_filename;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_filename);
                    if (textView != null) {
                        i = R.id.tv_stats;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_stats);
                        if (textView2 != null) {
                            i = R.id.tv_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_title);
                            if (textView3 != null) {
                                return new ItemDownloadOngoingBinding((ConstraintLayout) rootView, imageView, imageView2, progressBar, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

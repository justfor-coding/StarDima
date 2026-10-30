package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemDownloadCompletedBinding implements ViewBinding {
    public final ImageView btnOptions;
    private final ConstraintLayout rootView;
    public final ImageView thumbnailImage;
    public final TextView tvFileSize;
    public final TextView tvFilename;
    public final TextView tvTitle;

    private ItemDownloadCompletedBinding(ConstraintLayout rootView, ImageView btnOptions, ImageView thumbnailImage, TextView tvFileSize, TextView tvFilename, TextView tvTitle) {
        this.rootView = rootView;
        this.btnOptions = btnOptions;
        this.thumbnailImage = thumbnailImage;
        this.tvFileSize = tvFileSize;
        this.tvFilename = tvFilename;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemDownloadCompletedBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemDownloadCompletedBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_download_completed, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemDownloadCompletedBinding bind(View rootView) {
        int i = R.id.btn_options;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_options);
        if (imageView != null) {
            i = R.id.thumbnail_image;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.thumbnail_image);
            if (imageView2 != null) {
                i = R.id.tv_file_size;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_file_size);
                if (textView != null) {
                    i = R.id.tv_filename;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_filename);
                    if (textView2 != null) {
                        i = R.id.tv_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_title);
                        if (textView3 != null) {
                            return new ItemDownloadCompletedBinding((ConstraintLayout) rootView, imageView, imageView2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

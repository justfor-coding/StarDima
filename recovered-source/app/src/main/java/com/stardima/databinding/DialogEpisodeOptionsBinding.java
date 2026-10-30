package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogEpisodeOptionsBinding implements ViewBinding {
    public final ImageView btnClose;
    public final LinearLayout btnDetails;
    public final LinearLayout btnDownload;
    public final LinearLayout btnWatch;
    private final LinearLayout rootView;
    public final TextView subtitleOptions;
    public final TextView titleOptions;

    private DialogEpisodeOptionsBinding(LinearLayout rootView, ImageView btnClose, LinearLayout btnDetails, LinearLayout btnDownload, LinearLayout btnWatch, TextView subtitleOptions, TextView titleOptions) {
        this.rootView = rootView;
        this.btnClose = btnClose;
        this.btnDetails = btnDetails;
        this.btnDownload = btnDownload;
        this.btnWatch = btnWatch;
        this.subtitleOptions = subtitleOptions;
        this.titleOptions = titleOptions;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogEpisodeOptionsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogEpisodeOptionsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_episode_options, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogEpisodeOptionsBinding bind(View rootView) {
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
        if (imageView != null) {
            i = R.id.btn_details;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_details);
            if (linearLayout != null) {
                i = R.id.btn_download;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_download);
                if (linearLayout2 != null) {
                    i = R.id.btn_watch;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_watch);
                    if (linearLayout3 != null) {
                        i = R.id.subtitle_options;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle_options);
                        if (textView != null) {
                            i = R.id.title_options;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title_options);
                            if (textView2 != null) {
                                return new DialogEpisodeOptionsBinding((LinearLayout) rootView, imageView, linearLayout, linearLayout2, linearLayout3, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

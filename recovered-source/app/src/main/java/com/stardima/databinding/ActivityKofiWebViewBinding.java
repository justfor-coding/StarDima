package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityKofiWebViewBinding implements ViewBinding {
    public final ImageView btnClose;
    public final ImageView btnOpenExternal;
    public final RelativeLayout headerLayout;
    public final Space jreggres;
    public final FrameLayout popupContainer;
    public final ProgressBar progressBar;
    private final RelativeLayout rootView;
    public final TextView txtTitle;
    public final WebView webview;

    private ActivityKofiWebViewBinding(RelativeLayout rootView, ImageView btnClose, ImageView btnOpenExternal, RelativeLayout headerLayout, Space jreggres, FrameLayout popupContainer, ProgressBar progressBar, TextView txtTitle, WebView webview) {
        this.rootView = rootView;
        this.btnClose = btnClose;
        this.btnOpenExternal = btnOpenExternal;
        this.headerLayout = headerLayout;
        this.jreggres = jreggres;
        this.popupContainer = popupContainer;
        this.progressBar = progressBar;
        this.txtTitle = txtTitle;
        this.webview = webview;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityKofiWebViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityKofiWebViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_kofi_web_view, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityKofiWebViewBinding bind(View rootView) {
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
        if (imageView != null) {
            i = R.id.btn_open_external;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_open_external);
            if (imageView2 != null) {
                i = R.id.header_layout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.header_layout);
                if (relativeLayout != null) {
                    i = R.id.jreggres;
                    Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.jreggres);
                    if (space != null) {
                        i = R.id.popup_container;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.popup_container);
                        if (frameLayout != null) {
                            i = R.id.progress_bar;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                            if (progressBar != null) {
                                i = R.id.txt_title;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_title);
                                if (textView != null) {
                                    i = R.id.webview;
                                    WebView webView = (WebView) ViewBindings.findChildViewById(rootView, R.id.webview);
                                    if (webView != null) {
                                        return new ActivityKofiWebViewBinding((RelativeLayout) rootView, imageView, imageView2, relativeLayout, space, frameLayout, progressBar, textView, webView);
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

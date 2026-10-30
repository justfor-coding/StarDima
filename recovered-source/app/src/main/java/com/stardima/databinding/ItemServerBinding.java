package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemServerBinding implements ViewBinding {
    public final LinearLayout btnDownload;
    public final LinearLayout btnWatch;
    public final FrameLayout downloadContainer;
    public final FrameLayout iconContainer;
    public final ImageView ivDownloadLock;
    public final ImageView ivWatchIcon;
    private final MaterialCardView rootView;
    public final TextView serverName;
    public final TextView serverQuality;
    public final LinearLayout textContainer;
    public final TextView tvVipBadge;
    public final TextView tvWatchText;

    private ItemServerBinding(MaterialCardView rootView, LinearLayout btnDownload, LinearLayout btnWatch, FrameLayout downloadContainer, FrameLayout iconContainer, ImageView ivDownloadLock, ImageView ivWatchIcon, TextView serverName, TextView serverQuality, LinearLayout textContainer, TextView tvVipBadge, TextView tvWatchText) {
        this.rootView = rootView;
        this.btnDownload = btnDownload;
        this.btnWatch = btnWatch;
        this.downloadContainer = downloadContainer;
        this.iconContainer = iconContainer;
        this.ivDownloadLock = ivDownloadLock;
        this.ivWatchIcon = ivWatchIcon;
        this.serverName = serverName;
        this.serverQuality = serverQuality;
        this.textContainer = textContainer;
        this.tvVipBadge = tvVipBadge;
        this.tvWatchText = tvWatchText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemServerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemServerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_server, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemServerBinding bind(View rootView) {
        int i = R.id.btn_download;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_download);
        if (linearLayout != null) {
            i = R.id.btn_watch;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_watch);
            if (linearLayout2 != null) {
                i = R.id.download_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.download_container);
                if (frameLayout != null) {
                    i = R.id.icon_container;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.icon_container);
                    if (frameLayout2 != null) {
                        i = R.id.iv_download_lock;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_download_lock);
                        if (imageView != null) {
                            i = R.id.iv_watch_icon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_watch_icon);
                            if (imageView2 != null) {
                                i = R.id.server_name;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.server_name);
                                if (textView != null) {
                                    i = R.id.server_quality;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.server_quality);
                                    if (textView2 != null) {
                                        i = R.id.text_container;
                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.text_container);
                                        if (linearLayout3 != null) {
                                            i = R.id.tv_vip_badge;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_vip_badge);
                                            if (textView3 != null) {
                                                i = R.id.tv_watch_text;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_watch_text);
                                                if (textView4 != null) {
                                                    return new ItemServerBinding((MaterialCardView) rootView, linearLayout, linearLayout2, frameLayout, frameLayout2, imageView, imageView2, textView, textView2, linearLayout3, textView3, textView4);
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

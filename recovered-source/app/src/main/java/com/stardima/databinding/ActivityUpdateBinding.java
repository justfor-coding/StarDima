package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityUpdateBinding implements ViewBinding {
    public final MaterialCardView bottomSheetCard;
    public final MaterialButton btnManualDownload;
    public final TextView btnSkip;
    public final MaterialButton btnUpdateNow;
    public final MaterialCardView iconCard;
    public final ImageView ivHeaderBg;
    public final LinearLayout layoutProgress;
    public final LinearProgressIndicator progressBar;
    private final ConstraintLayout rootView;
    public final TextView tvProgressPercent;
    public final TextView tvProgressText;
    public final TextView tvUpdateMessage;
    public final TextView tvVersionInfo;

    private ActivityUpdateBinding(ConstraintLayout rootView, MaterialCardView bottomSheetCard, MaterialButton btnManualDownload, TextView btnSkip, MaterialButton btnUpdateNow, MaterialCardView iconCard, ImageView ivHeaderBg, LinearLayout layoutProgress, LinearProgressIndicator progressBar, TextView tvProgressPercent, TextView tvProgressText, TextView tvUpdateMessage, TextView tvVersionInfo) {
        this.rootView = rootView;
        this.bottomSheetCard = bottomSheetCard;
        this.btnManualDownload = btnManualDownload;
        this.btnSkip = btnSkip;
        this.btnUpdateNow = btnUpdateNow;
        this.iconCard = iconCard;
        this.ivHeaderBg = ivHeaderBg;
        this.layoutProgress = layoutProgress;
        this.progressBar = progressBar;
        this.tvProgressPercent = tvProgressPercent;
        this.tvProgressText = tvProgressText;
        this.tvUpdateMessage = tvUpdateMessage;
        this.tvVersionInfo = tvVersionInfo;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityUpdateBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityUpdateBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_update, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityUpdateBinding bind(View rootView) {
        int i = R.id.bottom_sheet_card;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.bottom_sheet_card);
        if (materialCardView != null) {
            i = R.id.btn_manual_download;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_manual_download);
            if (materialButton != null) {
                i = R.id.btn_skip;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_skip);
                if (textView != null) {
                    i = R.id.btn_update_now;
                    MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_update_now);
                    if (materialButton2 != null) {
                        i = R.id.icon_card;
                        MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.icon_card);
                        if (materialCardView2 != null) {
                            i = R.id.iv_header_bg;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_header_bg);
                            if (imageView != null) {
                                i = R.id.layout_progress;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.layout_progress);
                                if (linearLayout != null) {
                                    i = R.id.progress_bar;
                                    LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                                    if (linearProgressIndicator != null) {
                                        i = R.id.tv_progress_percent;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_progress_percent);
                                        if (textView2 != null) {
                                            i = R.id.tv_progress_text;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_progress_text);
                                            if (textView3 != null) {
                                                i = R.id.tv_update_message;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_update_message);
                                                if (textView4 != null) {
                                                    i = R.id.tv_version_info;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_version_info);
                                                    if (textView5 != null) {
                                                        return new ActivityUpdateBinding((ConstraintLayout) rootView, materialCardView, materialButton, textView, materialButton2, materialCardView2, imageView, linearLayout, linearProgressIndicator, textView2, textView3, textView4, textView5);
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

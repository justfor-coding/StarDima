package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityMultiEpisodesDownloaderBinding implements ViewBinding {
    public final ImageView backButton;
    public final MaterialCardView btnDownloadSeason;
    public final TextView btnDownloadSeasonText;
    public final TextView epetitle;
    public final LinearLayout errorLayout;
    public final ImageView exitbtn;
    public final MaterialCardView headerCard;
    public final LinearLayout main;
    public final ImageView nextButton;
    public final TextView progressText;
    private final LinearLayout rootView;
    public final ProgressBar serverLoadingProgress;
    public final RecyclerView serversRecyclerView;
    public final Space spacyya;

    private ActivityMultiEpisodesDownloaderBinding(LinearLayout rootView, ImageView backButton, MaterialCardView btnDownloadSeason, TextView btnDownloadSeasonText, TextView epetitle, LinearLayout errorLayout, ImageView exitbtn, MaterialCardView headerCard, LinearLayout main, ImageView nextButton, TextView progressText, ProgressBar serverLoadingProgress, RecyclerView serversRecyclerView, Space spacyya) {
        this.rootView = rootView;
        this.backButton = backButton;
        this.btnDownloadSeason = btnDownloadSeason;
        this.btnDownloadSeasonText = btnDownloadSeasonText;
        this.epetitle = epetitle;
        this.errorLayout = errorLayout;
        this.exitbtn = exitbtn;
        this.headerCard = headerCard;
        this.main = main;
        this.nextButton = nextButton;
        this.progressText = progressText;
        this.serverLoadingProgress = serverLoadingProgress;
        this.serversRecyclerView = serversRecyclerView;
        this.spacyya = spacyya;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMultiEpisodesDownloaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityMultiEpisodesDownloaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_multi_episodes_downloader, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityMultiEpisodesDownloaderBinding bind(View rootView) {
        int i = R.id.back_button;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.back_button);
        if (imageView != null) {
            i = R.id.btn_download_season;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_download_season);
            if (materialCardView != null) {
                i = R.id.btn_download_season_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_download_season_text);
                if (textView != null) {
                    i = R.id.epetitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.epetitle);
                    if (textView2 != null) {
                        i = R.id.error_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.error_layout);
                        if (linearLayout != null) {
                            i = R.id.exitbtn;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.exitbtn);
                            if (imageView2 != null) {
                                i = R.id.header_card;
                                MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.header_card);
                                if (materialCardView2 != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) rootView;
                                    i = R.id.next_button;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.next_button);
                                    if (imageView3 != null) {
                                        i = R.id.progress_text;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.progress_text);
                                        if (textView3 != null) {
                                            i = R.id.server_loading_progress;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.server_loading_progress);
                                            if (progressBar != null) {
                                                i = R.id.serversRecyclerView;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.serversRecyclerView);
                                                if (recyclerView != null) {
                                                    i = R.id.spacyya;
                                                    Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.spacyya);
                                                    if (space != null) {
                                                        return new ActivityMultiEpisodesDownloaderBinding(linearLayout2, imageView, materialCardView, textView, textView2, linearLayout, imageView2, materialCardView2, linearLayout2, imageView3, textView3, progressBar, recyclerView, space);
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

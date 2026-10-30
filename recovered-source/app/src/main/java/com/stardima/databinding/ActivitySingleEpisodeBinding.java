package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivitySingleEpisodeBinding implements ViewBinding {
    public final MaterialCardView btnDownloadSeason;
    public final MaterialCardView btnOpenRoom;
    public final TextView epetitle;
    public final MaterialCardView episodeControlCard;
    public final ProgressBar episodeProgressBar;
    public final LinearLayout errorLayout;
    public final LinearLayout exitbtn;
    public final TextView lblServers;
    public final RelativeLayout main;
    public final NestedScrollView mainScrollView;
    public final LinearLayout mainprorgress;
    public final LinearLayout mybtnss;
    private final RelativeLayout rootView;
    public final TextView seriesTitleHeader;
    public final ProgressBar serverLoadingProgress;
    public final RecyclerView serversRecyclerView;
    public final RelativeLayout topBar;
    public final LinearLayout townextbacktbs;
    public final TextView tvCurrentTime;
    public final TextView tvTotalDuration;
    public final TextView tvWatchedStatus;

    private ActivitySingleEpisodeBinding(RelativeLayout rootView, MaterialCardView btnDownloadSeason, MaterialCardView btnOpenRoom, TextView epetitle, MaterialCardView episodeControlCard, ProgressBar episodeProgressBar, LinearLayout errorLayout, LinearLayout exitbtn, TextView lblServers, RelativeLayout main, NestedScrollView mainScrollView, LinearLayout mainprorgress, LinearLayout mybtnss, TextView seriesTitleHeader, ProgressBar serverLoadingProgress, RecyclerView serversRecyclerView, RelativeLayout topBar, LinearLayout townextbacktbs, TextView tvCurrentTime, TextView tvTotalDuration, TextView tvWatchedStatus) {
        this.rootView = rootView;
        this.btnDownloadSeason = btnDownloadSeason;
        this.btnOpenRoom = btnOpenRoom;
        this.epetitle = epetitle;
        this.episodeControlCard = episodeControlCard;
        this.episodeProgressBar = episodeProgressBar;
        this.errorLayout = errorLayout;
        this.exitbtn = exitbtn;
        this.lblServers = lblServers;
        this.main = main;
        this.mainScrollView = mainScrollView;
        this.mainprorgress = mainprorgress;
        this.mybtnss = mybtnss;
        this.seriesTitleHeader = seriesTitleHeader;
        this.serverLoadingProgress = serverLoadingProgress;
        this.serversRecyclerView = serversRecyclerView;
        this.topBar = topBar;
        this.townextbacktbs = townextbacktbs;
        this.tvCurrentTime = tvCurrentTime;
        this.tvTotalDuration = tvTotalDuration;
        this.tvWatchedStatus = tvWatchedStatus;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySingleEpisodeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivitySingleEpisodeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_single_episode, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySingleEpisodeBinding bind(View rootView) {
        int i = R.id.btn_download_season;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_download_season);
        if (materialCardView != null) {
            i = R.id.btn_open_room;
            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_open_room);
            if (materialCardView2 != null) {
                i = R.id.epetitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.epetitle);
                if (textView != null) {
                    i = R.id.episode_control_card;
                    MaterialCardView materialCardView3 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.episode_control_card);
                    if (materialCardView3 != null) {
                        i = R.id.episode_progress_bar;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.episode_progress_bar);
                        if (progressBar != null) {
                            i = R.id.error_layout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.error_layout);
                            if (linearLayout != null) {
                                i = R.id.exitbtn;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.exitbtn);
                                if (linearLayout2 != null) {
                                    i = R.id.lbl_servers;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_servers);
                                    if (textView2 != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                        i = R.id.main_scroll_view;
                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.main_scroll_view);
                                        if (nestedScrollView != null) {
                                            i = R.id.mainprorgress;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.mainprorgress);
                                            if (linearLayout3 != null) {
                                                i = R.id.mybtnss;
                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.mybtnss);
                                                if (linearLayout4 != null) {
                                                    i = R.id.series_title_header;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.series_title_header);
                                                    if (textView3 != null) {
                                                        i = R.id.server_loading_progress;
                                                        ProgressBar progressBar2 = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.server_loading_progress);
                                                        if (progressBar2 != null) {
                                                            i = R.id.serversRecyclerView;
                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.serversRecyclerView);
                                                            if (recyclerView != null) {
                                                                i = R.id.top_bar;
                                                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.top_bar);
                                                                if (relativeLayout2 != null) {
                                                                    i = R.id.townextbacktbs;
                                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.townextbacktbs);
                                                                    if (linearLayout5 != null) {
                                                                        i = R.id.tv_current_time;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_current_time);
                                                                        if (textView4 != null) {
                                                                            i = R.id.tv_total_duration;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_total_duration);
                                                                            if (textView5 != null) {
                                                                                i = R.id.tv_watched_status;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_watched_status);
                                                                                if (textView6 != null) {
                                                                                    return new ActivitySingleEpisodeBinding(relativeLayout, materialCardView, materialCardView2, textView, materialCardView3, progressBar, linearLayout, linearLayout2, textView2, relativeLayout, nestedScrollView, linearLayout3, linearLayout4, textView3, progressBar2, recyclerView, relativeLayout2, linearLayout5, textView4, textView5, textView6);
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

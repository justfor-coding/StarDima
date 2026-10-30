package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityMainBinding implements ViewBinding {
    public final ImageView btnCloseUpdate;
    public final TextView btnDownloadUpdate;
    public final RelativeLayout container;
    public final LinearLayout layoutUpdateProgress;
    public final FragmentContainerView navHostFragmentActivityMain;
    public final BottomNavigationView navi;
    public final ImageView navigationBar;
    public final ProgressBar pbUpdateProgress;
    private final RelativeLayout rootView;
    public final ImageView statusBar;
    public final TextView tvUpdatePercentage;
    public final TextView tvUpdateText;
    public final TextView tvUpdateTitle;
    public final CardView updateBannerContainer;

    private ActivityMainBinding(RelativeLayout rootView, ImageView btnCloseUpdate, TextView btnDownloadUpdate, RelativeLayout container, LinearLayout layoutUpdateProgress, FragmentContainerView navHostFragmentActivityMain, BottomNavigationView navi, ImageView navigationBar, ProgressBar pbUpdateProgress, ImageView statusBar, TextView tvUpdatePercentage, TextView tvUpdateText, TextView tvUpdateTitle, CardView updateBannerContainer) {
        this.rootView = rootView;
        this.btnCloseUpdate = btnCloseUpdate;
        this.btnDownloadUpdate = btnDownloadUpdate;
        this.container = container;
        this.layoutUpdateProgress = layoutUpdateProgress;
        this.navHostFragmentActivityMain = navHostFragmentActivityMain;
        this.navi = navi;
        this.navigationBar = navigationBar;
        this.pbUpdateProgress = pbUpdateProgress;
        this.statusBar = statusBar;
        this.tvUpdatePercentage = tvUpdatePercentage;
        this.tvUpdateText = tvUpdateText;
        this.tvUpdateTitle = tvUpdateTitle;
        this.updateBannerContainer = updateBannerContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_main, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityMainBinding bind(View rootView) {
        int i = R.id.btn_close_update;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close_update);
        if (imageView != null) {
            i = R.id.btn_download_update;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_download_update);
            if (textView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) rootView;
                i = R.id.layout_update_progress;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.layout_update_progress);
                if (linearLayout != null) {
                    i = R.id.nav_host_fragment_activity_main;
                    FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(rootView, R.id.nav_host_fragment_activity_main);
                    if (fragmentContainerView != null) {
                        i = R.id.navi;
                        BottomNavigationView bottomNavigationView = (BottomNavigationView) ViewBindings.findChildViewById(rootView, R.id.navi);
                        if (bottomNavigationView != null) {
                            i = R.id.navigation_bar;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.navigation_bar);
                            if (imageView2 != null) {
                                i = R.id.pb_update_progress;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.pb_update_progress);
                                if (progressBar != null) {
                                    i = R.id.status_bar;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.status_bar);
                                    if (imageView3 != null) {
                                        i = R.id.tv_update_percentage;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_update_percentage);
                                        if (textView2 != null) {
                                            i = R.id.tv_update_text;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_update_text);
                                            if (textView3 != null) {
                                                i = R.id.tv_update_title;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_update_title);
                                                if (textView4 != null) {
                                                    i = R.id.update_banner_container;
                                                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.update_banner_container);
                                                    if (cardView != null) {
                                                        return new ActivityMainBinding(relativeLayout, imageView, textView, relativeLayout, linearLayout, fragmentContainerView, bottomNavigationView, imageView2, progressBar, imageView3, textView2, textView3, textView4, cardView);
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

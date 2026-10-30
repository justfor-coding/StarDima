package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentHomeBinding implements ViewBinding {
    public final RelativeLayout addnewtabsbtn;
    public final RelativeLayout btnNotifications;
    public final LinearProgressIndicator centerProgressBar;
    public final RelativeLayout contentContainer;
    public final LinearLayout errorLayout;
    public final TextView errorMessage;
    public final View gradientHeader;
    public final RelativeLayout gridContainer;
    public final FrameLayout islandContainer;
    public final LottieAnimationView loadingMoreAnimation;
    public final ImageView noTabsImage;
    public final LinearLayout noTabsLayout;
    public final TextView noTabsText;
    public final RecyclerView recyclerView;
    public final LinearLayout reloadButton;
    public final LinearLayout reloadTabsButton;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final RecyclerView tabsRecyclerView;
    public final RelativeLayout topAppBar;
    public final TextView txtBadgeCount;

    private FragmentHomeBinding(RelativeLayout rootView, RelativeLayout addnewtabsbtn, RelativeLayout btnNotifications, LinearProgressIndicator centerProgressBar, RelativeLayout contentContainer, LinearLayout errorLayout, TextView errorMessage, View gradientHeader, RelativeLayout gridContainer, FrameLayout islandContainer, LottieAnimationView loadingMoreAnimation, ImageView noTabsImage, LinearLayout noTabsLayout, TextView noTabsText, RecyclerView recyclerView, LinearLayout reloadButton, LinearLayout reloadTabsButton, RelativeLayout rootLayout, RecyclerView tabsRecyclerView, RelativeLayout topAppBar, TextView txtBadgeCount) {
        this.rootView = rootView;
        this.addnewtabsbtn = addnewtabsbtn;
        this.btnNotifications = btnNotifications;
        this.centerProgressBar = centerProgressBar;
        this.contentContainer = contentContainer;
        this.errorLayout = errorLayout;
        this.errorMessage = errorMessage;
        this.gradientHeader = gradientHeader;
        this.gridContainer = gridContainer;
        this.islandContainer = islandContainer;
        this.loadingMoreAnimation = loadingMoreAnimation;
        this.noTabsImage = noTabsImage;
        this.noTabsLayout = noTabsLayout;
        this.noTabsText = noTabsText;
        this.recyclerView = recyclerView;
        this.reloadButton = reloadButton;
        this.reloadTabsButton = reloadTabsButton;
        this.rootLayout = rootLayout;
        this.tabsRecyclerView = tabsRecyclerView;
        this.topAppBar = topAppBar;
        this.txtBadgeCount = txtBadgeCount;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeBinding bind(View rootView) {
        int i = R.id.addnewtabsbtn;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.addnewtabsbtn);
        if (relativeLayout != null) {
            i = R.id.btn_notifications;
            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.btn_notifications);
            if (relativeLayout2 != null) {
                i = R.id.centerProgressBar;
                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.centerProgressBar);
                if (linearProgressIndicator != null) {
                    i = R.id.contentContainer;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.contentContainer);
                    if (relativeLayout3 != null) {
                        i = R.id.error_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.error_layout);
                        if (linearLayout != null) {
                            i = R.id.error_message;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_message);
                            if (textView != null) {
                                i = R.id.gradientHeader;
                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.gradientHeader);
                                if (viewFindChildViewById != null) {
                                    i = R.id.gridContainer;
                                    RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.gridContainer);
                                    if (relativeLayout4 != null) {
                                        i = R.id.islandContainer;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.islandContainer);
                                        if (frameLayout != null) {
                                            i = R.id.loadingMoreAnimation;
                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.loadingMoreAnimation);
                                            if (lottieAnimationView != null) {
                                                i = R.id.noTabsImage;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.noTabsImage);
                                                if (imageView != null) {
                                                    i = R.id.noTabsLayout;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.noTabsLayout);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.noTabsText;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.noTabsText);
                                                        if (textView2 != null) {
                                                            i = R.id.recyclerView;
                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerView);
                                                            if (recyclerView != null) {
                                                                i = R.id.reload_button;
                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.reload_button);
                                                                if (linearLayout3 != null) {
                                                                    i = R.id.reloadTabsButton;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.reloadTabsButton);
                                                                    if (linearLayout4 != null) {
                                                                        RelativeLayout relativeLayout5 = (RelativeLayout) rootView;
                                                                        i = R.id.tabsRecyclerView;
                                                                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.tabsRecyclerView);
                                                                        if (recyclerView2 != null) {
                                                                            i = R.id.topAppBar;
                                                                            RelativeLayout relativeLayout6 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topAppBar);
                                                                            if (relativeLayout6 != null) {
                                                                                i = R.id.txt_badge_count;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_badge_count);
                                                                                if (textView3 != null) {
                                                                                    return new FragmentHomeBinding(relativeLayout5, relativeLayout, relativeLayout2, linearProgressIndicator, relativeLayout3, linearLayout, textView, viewFindChildViewById, relativeLayout4, frameLayout, lottieAnimationView, imageView, linearLayout2, textView2, recyclerView, linearLayout3, linearLayout4, relativeLayout5, recyclerView2, relativeLayout6, textView3);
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

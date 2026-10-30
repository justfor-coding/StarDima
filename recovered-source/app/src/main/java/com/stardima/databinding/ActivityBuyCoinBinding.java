package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityBuyCoinBinding implements ViewBinding {
    public final ImageView btnBack;
    public final RelativeLayout buyCoinRoot;
    public final NestedScrollView contentScroll;
    public final RelativeLayout loadingOverlay;
    public final LinearLayout loadingPackagesContainer;
    private final RelativeLayout rootView;
    public final RecyclerView rvPackages;
    public final TextView stickyTitle;
    public final RelativeLayout topheader;
    public final TextView txtCurrentCoins;
    public final TextView txtLoadingMsg;
    public final MaterialCardView walletHeader;

    private ActivityBuyCoinBinding(RelativeLayout rootView, ImageView btnBack, RelativeLayout buyCoinRoot, NestedScrollView contentScroll, RelativeLayout loadingOverlay, LinearLayout loadingPackagesContainer, RecyclerView rvPackages, TextView stickyTitle, RelativeLayout topheader, TextView txtCurrentCoins, TextView txtLoadingMsg, MaterialCardView walletHeader) {
        this.rootView = rootView;
        this.btnBack = btnBack;
        this.buyCoinRoot = buyCoinRoot;
        this.contentScroll = contentScroll;
        this.loadingOverlay = loadingOverlay;
        this.loadingPackagesContainer = loadingPackagesContainer;
        this.rvPackages = rvPackages;
        this.stickyTitle = stickyTitle;
        this.topheader = topheader;
        this.txtCurrentCoins = txtCurrentCoins;
        this.txtLoadingMsg = txtLoadingMsg;
        this.walletHeader = walletHeader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityBuyCoinBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityBuyCoinBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_buy_coin, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityBuyCoinBinding bind(View rootView) {
        int i = R.id.btn_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_back);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) rootView;
            i = R.id.content_scroll;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
            if (nestedScrollView != null) {
                i = R.id.loading_overlay;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.loading_overlay);
                if (relativeLayout2 != null) {
                    i = R.id.loading_packages_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.loading_packages_container);
                    if (linearLayout != null) {
                        i = R.id.rv_packages;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_packages);
                        if (recyclerView != null) {
                            i = R.id.sticky_title;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.sticky_title);
                            if (textView != null) {
                                i = R.id.topheader;
                                RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topheader);
                                if (relativeLayout3 != null) {
                                    i = R.id.txt_current_coins;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_current_coins);
                                    if (textView2 != null) {
                                        i = R.id.txt_loading_msg;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_loading_msg);
                                        if (textView3 != null) {
                                            i = R.id.wallet_header;
                                            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.wallet_header);
                                            if (materialCardView != null) {
                                                return new ActivityBuyCoinBinding(relativeLayout, imageView, relativeLayout, nestedScrollView, relativeLayout2, linearLayout, recyclerView, textView, relativeLayout3, textView2, textView3, materialCardView);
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

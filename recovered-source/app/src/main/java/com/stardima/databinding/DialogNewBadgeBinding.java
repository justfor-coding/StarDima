package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogNewBadgeBinding implements ViewBinding {
    public final FrameLayout btnClaimBadge;
    public final LinearLayout btnSurface;
    public final ImageView imgBadgeIcon;
    public final LottieAnimationView lottieRays;
    private final ConstraintLayout rootView;
    public final TextView tvBadgeName;

    private DialogNewBadgeBinding(ConstraintLayout rootView, FrameLayout btnClaimBadge, LinearLayout btnSurface, ImageView imgBadgeIcon, LottieAnimationView lottieRays, TextView tvBadgeName) {
        this.rootView = rootView;
        this.btnClaimBadge = btnClaimBadge;
        this.btnSurface = btnSurface;
        this.imgBadgeIcon = imgBadgeIcon;
        this.lottieRays = lottieRays;
        this.tvBadgeName = tvBadgeName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogNewBadgeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogNewBadgeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_new_badge, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogNewBadgeBinding bind(View rootView) {
        int i = R.id.btn_claim_badge;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.btn_claim_badge);
        if (frameLayout != null) {
            i = R.id.btn_surface;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_surface);
            if (linearLayout != null) {
                i = R.id.img_badge_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_badge_icon);
                if (imageView != null) {
                    i = R.id.lottie_rays;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.lottie_rays);
                    if (lottieAnimationView != null) {
                        i = R.id.tv_badge_name;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_badge_name);
                        if (textView != null) {
                            return new DialogNewBadgeBinding((ConstraintLayout) rootView, frameLayout, linearLayout, imageView, lottieAnimationView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

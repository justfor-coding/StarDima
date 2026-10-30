package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogStreakSuccessBinding implements ViewBinding {
    public final FrameLayout btnStreakContinue;
    public final LinearLayout btnSurface;
    public final LottieAnimationView confettiAnimation;
    private final ConstraintLayout rootView;
    public final LottieAnimationView streakFireAnim;
    public final TextView tvStreakCount;
    public final TextView tvStreakMessage;

    private DialogStreakSuccessBinding(ConstraintLayout rootView, FrameLayout btnStreakContinue, LinearLayout btnSurface, LottieAnimationView confettiAnimation, LottieAnimationView streakFireAnim, TextView tvStreakCount, TextView tvStreakMessage) {
        this.rootView = rootView;
        this.btnStreakContinue = btnStreakContinue;
        this.btnSurface = btnSurface;
        this.confettiAnimation = confettiAnimation;
        this.streakFireAnim = streakFireAnim;
        this.tvStreakCount = tvStreakCount;
        this.tvStreakMessage = tvStreakMessage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogStreakSuccessBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogStreakSuccessBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_streak_success, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogStreakSuccessBinding bind(View rootView) {
        int i = R.id.btn_streak_continue;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.btn_streak_continue);
        if (frameLayout != null) {
            i = R.id.btn_surface;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_surface);
            if (linearLayout != null) {
                i = R.id.confetti_animation;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.confetti_animation);
                if (lottieAnimationView != null) {
                    i = R.id.streak_fire_anim;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.streak_fire_anim);
                    if (lottieAnimationView2 != null) {
                        i = R.id.tv_streak_count;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_streak_count);
                        if (textView != null) {
                            i = R.id.tv_streak_message;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_streak_message);
                            if (textView2 != null) {
                                return new DialogStreakSuccessBinding((ConstraintLayout) rootView, frameLayout, linearLayout, lottieAnimationView, lottieAnimationView2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.stardima.ui.tools;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class PremiumSplashHelper {
    public PremiumSplashHelper(Activity activity, View root, ImageView logo, TextView textView, int splashDuration) {
        startAnimations(logo, textView, splashDuration);
    }

    private void startAnimations(final ImageView logo, final TextView textView, int splashDuration) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(logo, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1200L);
        objectAnimatorOfFloat2.setStartDelay(800L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "translationY", 50.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(1200L);
        objectAnimatorOfFloat3.setStartDelay(800L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
        new Handler().postDelayed(new Runnable() { // from class: com.stardima.ui.tools.PremiumSplashHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PremiumSplashHelper.lambda$startAnimations$0(textView, logo);
            }
        }, splashDuration);
    }

    static /* synthetic */ void lambda$startAnimations$0(TextView textView, ImageView imageView) {
        textView.setAlpha(1.0f);
        imageView.setAlpha(1.0f);
    }
}

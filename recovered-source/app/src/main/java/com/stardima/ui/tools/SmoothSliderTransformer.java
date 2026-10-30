package com.stardima.ui.tools;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes3.dex */
public class SmoothSliderTransformer implements ViewPager2.PageTransformer {
    private final float minAlpha;
    private final float minScale;

    public SmoothSliderTransformer(float minScale, float minAlpha) {
        this.minScale = minScale;
        this.minAlpha = minAlpha;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View page, float position) {
        int width = page.getWidth();
        if (position < -1.0f) {
            page.setAlpha(0.0f);
            return;
        }
        if (position <= 1.0f) {
            float fMax = Math.max(this.minScale, 1.0f - (Math.abs(position) * 0.2f));
            page.setScaleX(fMax);
            page.setScaleY(fMax);
            page.setAlpha(Math.max(this.minAlpha, 1.0f - Math.abs(position)));
            page.setTranslationX((-width) * position * 0.3f);
            page.setTranslationZ(-Math.abs(position));
            return;
        }
        page.setAlpha(0.0f);
    }
}

package com.stardima.ui.tools;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes3.dex */
public class CoverFlowPageTransformer implements ViewPager2.PageTransformer {
    private final float minScale;
    private final float overlapFactor;
    private final float unselectedAlpha;

    public CoverFlowPageTransformer(float minScale, float unselectedAlpha, float overlapFactor) {
        this.minScale = minScale;
        this.unselectedAlpha = unselectedAlpha;
        this.overlapFactor = overlapFactor;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View page, float position) {
        page.setTranslationZ(-Math.abs(position));
        if (position < -1.0f) {
            page.setAlpha(0.0f);
            return;
        }
        if (position <= 1.0f) {
            float fMax = Math.max(this.minScale, 1.0f - Math.abs(position));
            page.setScaleX(fMax);
            page.setScaleY(fMax);
            page.setTranslationX((page.getWidth() * (-position)) + (position * page.getWidth() * this.overlapFactor));
            float f = this.unselectedAlpha;
            float f2 = this.minScale;
            page.setAlpha(f + (((fMax - f2) / (1.0f - f2)) * (1.0f - f)));
            return;
        }
        page.setAlpha(0.0f);
    }
}

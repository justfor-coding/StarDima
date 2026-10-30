package com.stardima.ui.tools;

import android.os.Handler;
import android.os.Looper;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes3.dex */
public class AutoSlider {
    private int currentPosition;
    private final long delayMillis;
    private final Handler handler;
    private final Runnable sliderRunnable;
    private final ViewPager2 viewPager;

    public AutoSlider(ViewPager2 viewPager, long interval, int startPosition) {
        this.handler = new Handler(Looper.getMainLooper());
        this.sliderRunnable = new Runnable() { // from class: com.stardima.ui.tools.AutoSlider.1
            @Override // java.lang.Runnable
            public void run() {
                if (AutoSlider.this.viewPager.getAdapter() == null || AutoSlider.this.viewPager.getAdapter().getItemCount() <= 0) {
                    return;
                }
                AutoSlider autoSlider = AutoSlider.this;
                autoSlider.currentPosition = autoSlider.viewPager.getCurrentItem() + 1;
                AutoSlider.this.viewPager.setCurrentItem(AutoSlider.this.currentPosition, true);
                AutoSlider.this.handler.postDelayed(this, AutoSlider.this.delayMillis);
            }
        };
        this.viewPager = viewPager;
        this.delayMillis = interval;
        this.currentPosition = startPosition;
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.stardima.ui.tools.AutoSlider.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                AutoSlider.this.currentPosition = position;
                AutoSlider.this.reset();
            }
        });
    }

    public AutoSlider(ViewPager2 viewPager, long interval) {
        this(viewPager, interval, 0);
    }

    public void start() {
        this.handler.removeCallbacks(this.sliderRunnable);
        this.handler.postDelayed(this.sliderRunnable, this.delayMillis);
    }

    public void stop() {
        this.handler.removeCallbacks(this.sliderRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset() {
        stop();
        start();
    }
}

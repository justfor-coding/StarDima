package com.stardima.ui.tools;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetBaseActivity extends AppCompatActivity {
    private static final int ANIMATION_DURATION = 300;
    private FrameLayout bottomSheetContainer;
    private float initialTouchY;
    private float initialY;
    private boolean isDragging = false;
    private int touchSlop;

    static /* synthetic */ void lambda$onCreate$1(View view) {
    }

    protected abstract int getContentViewLayoutRes();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setContentView(R.layout.fragment_base_bottom_sheet);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        getWindow().addFlags(2);
        getWindow().getAttributes().dimAmount = 0.0f;
        View viewFindViewById = findViewById(R.id.bottom_sheet_root_layout);
        this.bottomSheetContainer = (FrameLayout) findViewById(R.id.sub_content_container);
        LayoutInflater.from(this).inflate(getContentViewLayoutRes(), (ViewGroup) this.bottomSheetContainer, true);
        this.touchSlop = ViewConfiguration.get(this).getScaledTouchSlop();
        setupTouchHandling();
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.BottomSheetBaseActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1695lambda$onCreate$0$comstardimauitoolsBottomSheetBaseActivity(view);
            }
        });
        this.bottomSheetContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.BottomSheetBaseActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetBaseActivity.lambda$onCreate$1(view);
            }
        });
        animateIn();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-tools-BottomSheetBaseActivity, reason: not valid java name */
    /* synthetic */ void m1695lambda$onCreate$0$comstardimauitoolsBottomSheetBaseActivity(View view) {
        closeSheet();
    }

    private void animateIn() {
        this.bottomSheetContainer.post(new Runnable() { // from class: com.stardima.ui.tools.BottomSheetBaseActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m1694lambda$animateIn$2$comstardimauitoolsBottomSheetBaseActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$animateIn$2$com-stardima-ui-tools-BottomSheetBaseActivity, reason: not valid java name */
    /* synthetic */ void m1694lambda$animateIn$2$comstardimauitoolsBottomSheetBaseActivity() {
        FrameLayout frameLayout = this.bottomSheetContainer;
        frameLayout.setTranslationY(frameLayout.getHeight());
        this.bottomSheetContainer.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(300L).start();
    }

    private void setupTouchHandling() {
        this.bottomSheetContainer.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.tools.BottomSheetBaseActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return m1696xdad2e20e(view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupTouchHandling$3$com-stardima-ui-tools-BottomSheetBaseActivity, reason: not valid java name */
    /* synthetic */ boolean m1696xdad2e20e(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.initialY = this.bottomSheetContainer.getTranslationY();
            this.initialTouchY = motionEvent.getRawY();
            this.isDragging = false;
            return true;
        }
        if (action == 1) {
            if (this.isDragging) {
                if (motionEvent.getRawY() - this.initialTouchY > ((double) this.bottomSheetContainer.getHeight()) / 3.0d) {
                    closeSheet();
                } else {
                    snapBack();
                }
            }
            return true;
        }
        if (action != 2) {
            return false;
        }
        float rawY = motionEvent.getRawY() - this.initialTouchY;
        if (!this.isDragging && Math.abs(rawY) > this.touchSlop) {
            this.isDragging = true;
        }
        if (this.isDragging && rawY > 0.0f) {
            this.bottomSheetContainer.setTranslationY(this.initialY + rawY);
        }
        return true;
    }

    private void snapBack() {
        this.bottomSheetContainer.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(150L).start();
    }

    private void closeSheet() {
        this.bottomSheetContainer.animate().translationY(this.bottomSheetContainer.getHeight()).setInterpolator(new DecelerateInterpolator()).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.stardima.ui.tools.BottomSheetBaseActivity.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                BottomSheetBaseActivity.this.finish();
            }
        }).start();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}

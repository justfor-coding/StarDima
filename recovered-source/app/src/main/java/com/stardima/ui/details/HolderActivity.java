package com.stardima.ui.details;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.stardima.R;
import com.stardima.managers.TraceManager;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.details.fragments.DetailsFragment;
import com.stardima.ui.details.fragments.EpisodesFragment;
import com.stardima.ui.details.fragments.ReviewsFragment;

/* JADX INFO: loaded from: classes3.dex */
public class HolderActivity extends BaseActivity {
    private TextView btnDetails;
    private TextView btnEpisodes;
    private TextView btnReviews;
    private int contentId;
    private boolean isToggleVisible = true;
    private ConstraintLayout toggleContainer;
    private View toggleSelector;
    private ViewPager2 viewPager;

    @Override // com.stardima.ui.BaseActivity
    protected int getVideoId() {
        return getIntent().getIntExtra("content_id", -1);
    }

    public void setBottomToggleVisible(boolean visible) {
        ConstraintLayout constraintLayout = this.toggleContainer;
        if (constraintLayout == null || this.isToggleVisible == visible) {
            return;
        }
        this.isToggleVisible = visible;
        if (visible) {
            constraintLayout.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).withStartAction(new Runnable() { // from class: com.stardima.ui.details.HolderActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    m1365x8561acf3();
                }
            }).start();
        } else {
            constraintLayout.animate().translationY(this.toggleContainer.getHeight() + 100).alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: com.stardima.ui.details.HolderActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    m1366xdc7f9dd2();
                }
            }).start();
        }
    }

    /* JADX INFO: renamed from: lambda$setBottomToggleVisible$0$com-stardima-ui-details-HolderActivity, reason: not valid java name */
    /* synthetic */ void m1365x8561acf3() {
        this.toggleContainer.setVisibility(0);
    }

    /* JADX INFO: renamed from: lambda$setBottomToggleVisible$1$com-stardima-ui-details-HolderActivity, reason: not valid java name */
    /* synthetic */ void m1366xdc7f9dd2() {
        this.toggleContainer.setVisibility(8);
    }

    public void changeTxt(String type) {
        if (this.btnEpisodes == null) {
            return;
        }
        if ("فيلم".equals(type)) {
            this.btnEpisodes.setText("فيلم");
        } else {
            this.btnEpisodes.setText("الحلقات");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_holder);
        setupWindowInsets();
        setupWindow();
        this.contentId = getIntent().getIntExtra("content_id", -1);
        this.viewPager = (ViewPager2) findViewById(R.id.view_pager);
        this.toggleContainer = (ConstraintLayout) findViewById(R.id.toggle_container);
        this.toggleSelector = findViewById(R.id.toggle_selector);
        this.btnDetails = (TextView) findViewById(R.id.btn_details);
        this.btnEpisodes = (TextView) findViewById(R.id.btn_epe);
        this.btnReviews = (TextView) findViewById(R.id.btn_review);
        this.viewPager.setAdapter(new ContentTabAdapter(this, this.contentId));
        this.btnDetails.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.HolderActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1362lambda$onCreate$2$comstardimauidetailsHolderActivity(view);
            }
        });
        this.btnEpisodes.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.HolderActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1363lambda$onCreate$3$comstardimauidetailsHolderActivity(view);
            }
        });
        this.btnReviews.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.HolderActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1364lambda$onCreate$4$comstardimauidetailsHolderActivity(view);
            }
        });
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.stardima.ui.details.HolderActivity.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                if (HolderActivity.this.toggleContainer.getWidth() <= 0 || HolderActivity.this.toggleSelector.getWidth() <= 0) {
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) HolderActivity.this.toggleSelector.getLayoutParams();
                float width = (position + positionOffset) * (((HolderActivity.this.toggleContainer.getWidth() - HolderActivity.this.toggleSelector.getWidth()) - (marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd())) / 2.0f);
                if (HolderActivity.this.toggleContainer.getLayoutDirection() == 1) {
                    HolderActivity.this.toggleSelector.setTranslationX(-width);
                } else {
                    HolderActivity.this.toggleSelector.setTranslationX(width);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                HolderActivity.this.updateTabColors(position);
                HolderActivity.this.trackPageEvent(position);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-stardima-ui-details-HolderActivity, reason: not valid java name */
    /* synthetic */ void m1362lambda$onCreate$2$comstardimauidetailsHolderActivity(View view) {
        this.viewPager.setCurrentItem(0, true);
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-stardima-ui-details-HolderActivity, reason: not valid java name */
    /* synthetic */ void m1363lambda$onCreate$3$comstardimauidetailsHolderActivity(View view) {
        this.viewPager.setCurrentItem(1, true);
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-stardima-ui-details-HolderActivity, reason: not valid java name */
    /* synthetic */ void m1364lambda$onCreate$4$comstardimauidetailsHolderActivity(View view) {
        this.viewPager.setCurrentItem(2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTabColors(int position) {
        TextView textView = this.btnDetails;
        int i = ViewCompat.MEASURED_STATE_MASK;
        textView.setTextColor(position == 0 ? -16777216 : -1);
        this.btnEpisodes.setTextColor(position == 1 ? -16777216 : -1);
        TextView textView2 = this.btnReviews;
        if (position != 2) {
            i = -1;
        }
        textView2.setTextColor(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackPageEvent(int position) {
        String str = "DetailsFragment";
        if (position != 0) {
            if (position == 1) {
                str = "EpisodesFragment";
            } else if (position == 2) {
                str = "ReviewsFragment";
            }
        }
        TraceManager.getInstance().trackPage(str, getVideoId(), 0);
    }

    private void setupWindowInsets() {
        View viewFindViewById = findViewById(R.id.main_root);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.HolderActivity$$ExternalSyntheticLambda5
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return m1367x9e59c196(view, windowInsetsCompat);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setupWindowInsets$5$com-stardima-ui-details-HolderActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1367x9e59c196(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        View viewFindViewById = findViewById(R.id.toggle_container);
        if (viewFindViewById != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            marginLayoutParams.bottomMargin = insets.bottom + ((int) (getResources().getDisplayMetrics().density * 30.0f));
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
        return windowInsetsCompat;
    }

    private void setupWindow() {
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            if (getWindow().getInsetsController() != null) {
                getWindow().getInsetsController().setSystemBarsBehavior(2);
            }
        } else {
            getWindow().setFlags(512, 512);
        }
        getWindow().setStatusBarColor(0);
    }

    public class ContentTabAdapter extends FragmentStateAdapter {
        private final int contentId;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return 3;
        }

        public ContentTabAdapter(FragmentActivity fragmentActivity, int contentId) {
            super(fragmentActivity);
            this.contentId = contentId;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment createFragment(int position) {
            if (position == 0) {
                return DetailsFragment.newInstance(this.contentId);
            }
            if (position == 1) {
                return EpisodesFragment.newInstance(this.contentId);
            }
            if (position == 2) {
                return ReviewsFragment.newInstance(this.contentId);
            }
            return DetailsFragment.newInstance(this.contentId);
        }
    }
}

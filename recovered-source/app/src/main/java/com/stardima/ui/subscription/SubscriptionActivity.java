package com.stardima.ui.subscription;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.stardima.R;
import com.stardima.adapters.PlansAdapter;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Plan;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionActivity extends AppCompatActivity {
    private PlansAdapter adapter;
    private View bgLifetime;
    private View bgMonthly;
    private View bgQuarterly;
    private View bgYearly;
    private MaterialButton btnContinue;
    private TextView btnLifetime;
    private TextView btnMonthly;
    private TextView btnQuarterly;
    private TextView btnYearly;
    private ProgressBar loadingBar;
    private RecyclerView recyclerPlans;
    private View toggleSelector;
    private Plan selectedPlan = null;
    private int currentTab = 0;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_subscription);
        setupFullScreen();
        initViews();
        setupToggle();
        fetchPlans();
    }

    private void setupFullScreen() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
        windowInsetsControllerCompat.setAppearanceLightStatusBars(false);
        windowInsetsControllerCompat.setAppearanceLightNavigationBars(false);
        View viewFindViewById = findViewById(R.id.root_layout);
        final View viewFindViewById2 = findViewById(R.id.btn_close);
        final View viewFindViewById3 = findViewById(R.id.txt_disclaimer);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1682x162099fc(viewFindViewById2, viewFindViewById3, view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupFullScreen$0$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1682x162099fc(View view, View view2, View view3, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = insets.top + dpToPx(20);
        view.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        marginLayoutParams2.bottomMargin = insets.bottom + dpToPx(20);
        view2.setLayoutParams(marginLayoutParams2);
        return WindowInsetsCompat.CONSUMED;
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    private void initViews() {
        this.loadingBar = (ProgressBar) findViewById(R.id.loading_bar);
        this.recyclerPlans = (RecyclerView) findViewById(R.id.recycler_plans);
        this.btnContinue = (MaterialButton) findViewById(R.id.btn_continue);
        this.bgMonthly = findViewById(R.id.bg_layer_monthly);
        this.bgQuarterly = findViewById(R.id.bg_layer_quarterly);
        this.bgYearly = findViewById(R.id.bg_layer_yearly);
        this.bgLifetime = findViewById(R.id.bg_layer_lifetime);
        this.toggleSelector = findViewById(R.id.toggle_selector);
        this.btnMonthly = (TextView) findViewById(R.id.btn_monthly);
        this.btnQuarterly = (TextView) findViewById(R.id.btn_quarterly);
        this.btnYearly = (TextView) findViewById(R.id.btn_yearly);
        this.btnLifetime = (TextView) findViewById(R.id.btn_lifetime);
        this.recyclerPlans.setLayoutManager(new LinearLayoutManager(this));
        findViewById(R.id.btn_close).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1680xa5384003(view);
            }
        });
        this.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1681xe8c35dc4(view);
            }
        });
        ImageView imageView = (ImageView) findViewById(R.id.pattern_layer);
        if (imageView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 1.1f, 1.0f);
            objectAnimatorOfFloat.setDuration(20000L);
            objectAnimatorOfFloat2.setDuration(20000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, 50.0f, 0.0f);
            objectAnimatorOfFloat3.setDuration(25000L);
            objectAnimatorOfFloat3.setRepeatCount(-1);
            objectAnimatorOfFloat.start();
            objectAnimatorOfFloat2.start();
            objectAnimatorOfFloat3.start();
        }
    }

    /* JADX INFO: renamed from: lambda$initViews$1$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1680xa5384003(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initViews$2$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1681xe8c35dc4(View view) {
        if (this.selectedPlan != null) {
            Intent intent = new Intent(this, (Class<?>) PaymentActivity.class);
            intent.putExtra("PLAN_DATA", this.selectedPlan);
            startActivity(intent);
        }
    }

    private void setupToggle() {
        this.btnMonthly.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1683x5d1e6c38(view);
            }
        });
        this.btnQuarterly.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1684xa0a989f9(view);
            }
        });
        this.btnYearly.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1685xe434a7ba(view);
            }
        });
        this.btnLifetime.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1686x27bfc57b(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupToggle$3$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1683x5d1e6c38(View view) {
        switchTab(0);
    }

    /* JADX INFO: renamed from: lambda$setupToggle$4$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1684xa0a989f9(View view) {
        switchTab(1);
    }

    /* JADX INFO: renamed from: lambda$setupToggle$5$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1685xe434a7ba(View view) {
        switchTab(2);
    }

    /* JADX INFO: renamed from: lambda$setupToggle$6$com-stardima-ui-subscription-SubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1686x27bfc57b(View view) {
        switchTab(3);
    }

    private void switchTab(int tabIndex) {
        if (this.currentTab == tabIndex) {
            return;
        }
        this.currentTab = tabIndex;
        this.toggleSelector.animate().translationX(-(tabIndex * (((View) this.toggleSelector.getParent()).getWidth() / 4.0f))).setDuration(300L).start();
        animateBackground(tabIndex);
        TextView textView = this.btnMonthly;
        int i = ViewCompat.MEASURED_STATE_MASK;
        textView.setTextColor(tabIndex == 0 ? -16777216 : -1);
        this.btnQuarterly.setTextColor(tabIndex == 1 ? -16777216 : -1);
        this.btnYearly.setTextColor(tabIndex == 2 ? -16777216 : -1);
        TextView textView2 = this.btnLifetime;
        if (tabIndex != 3) {
            i = -1;
        }
        textView2.setTextColor(i);
        PlansAdapter plansAdapter = this.adapter;
        if (plansAdapter != null) {
            plansAdapter.filterByDuration(tabIndex);
            resetButton();
        }
    }

    private void animateBackground(int index) {
        this.bgMonthly.animate().alpha(index == 0 ? 1.0f : 0.0f).setDuration(600L).start();
        this.bgQuarterly.animate().alpha(index == 1 ? 1.0f : 0.0f).setDuration(600L).start();
        this.bgYearly.animate().alpha(index == 2 ? 1.0f : 0.0f).setDuration(600L).start();
        View view = this.bgLifetime;
        if (view != null) {
            view.animate().alpha(index != 3 ? 0.0f : 1.0f).setDuration(600L).start();
        }
    }

    private void resetButton() {
        this.btnContinue.setEnabled(false);
        this.btnContinue.setAlpha(0.5f);
        this.btnContinue.setText("متابعة");
        this.selectedPlan = null;
    }

    private void fetchPlans() {
        this.loadingBar.setVisibility(0);
        ((ApiService) ApiClient.getRetrofit(this).create(ApiService.class)).getPlans("Bearer " + SecureSettingsManager.getInstance(this).getString(FirebaseAuthManager.KEY_TOKEN, "")).enqueue(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.stardima.ui.subscription.SubscriptionActivity$1, reason: invalid class name */
    class AnonymousClass1 implements Callback<List<Plan>> {
        AnonymousClass1() {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<List<Plan>> call, Response<List<Plan>> response) {
            SubscriptionActivity.this.loadingBar.setVisibility(8);
            if (!response.isSuccessful() || response.body() == null) {
                return;
            }
            SubscriptionActivity.this.adapter = new PlansAdapter(response.body(), new PlansAdapter.OnPlanClickListener() { // from class: com.stardima.ui.subscription.SubscriptionActivity$1$$ExternalSyntheticLambda0
                @Override // com.stardima.adapters.PlansAdapter.OnPlanClickListener
                public final void onPlanSelect(Plan plan) {
                    m1687x4575a6eb(plan);
                }
            });
            SubscriptionActivity.this.recyclerPlans.setAdapter(SubscriptionActivity.this.adapter);
            SubscriptionActivity.this.adapter.filterByDuration(0);
        }

        /* JADX INFO: renamed from: lambda$onResponse$0$com-stardima-ui-subscription-SubscriptionActivity$1, reason: not valid java name */
        /* synthetic */ void m1687x4575a6eb(Plan plan) {
            SubscriptionActivity.this.selectedPlan = plan;
            SubscriptionActivity.this.btnContinue.setEnabled(true);
            SubscriptionActivity.this.btnContinue.setAlpha(1.0f);
            SubscriptionActivity.this.btnContinue.setText("اشتراك في " + plan.getName());
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<List<Plan>> call, Throwable t) {
            SubscriptionActivity.this.loadingBar.setVisibility(8);
            Toast.makeText(SubscriptionActivity.this, "فشل جلب خطط الاشتراك", 0).show();
        }
    }
}

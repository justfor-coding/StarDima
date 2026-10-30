package com.stardima.ui.subscription;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SubscriptionBillingManager;
import com.stardima.models.Plan;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.more.AuthViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class PaymentActivity extends BaseActivity implements SubscriptionBillingManager.BillingCallback {
    private SubscriptionBillingManager billingManager;
    private View loadingOverlay;
    private Plan selectedPlan;
    private TextView txtLoadingMsg;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_payment);
        Plan plan = (Plan) getIntent().getSerializableExtra("PLAN_DATA");
        this.selectedPlan = plan;
        if (plan == null) {
            finish();
            return;
        }
        this.billingManager = new SubscriptionBillingManager(this, this);
        setupSafeArea();
        initViews();
        this.billingManager.handleDeepLink(getIntent().getData(), this.selectedPlan.getId(), findViewById(R.id.btn_open_kofi));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.billingManager.handleDeepLink(intent.getData(), this.selectedPlan.getId(), findViewById(R.id.btn_open_kofi));
    }

    private void initViews() {
        this.loadingOverlay = findViewById(R.id.loading_overlay);
        this.txtLoadingMsg = (TextView) findViewById(R.id.txt_loading_msg);
        TextView textView = (TextView) findViewById(R.id.txt_selected_plan_info);
        TextView textView2 = (TextView) findViewById(R.id.txt_price_tag);
        textView.setText(this.selectedPlan.getName());
        textView2.setText(this.selectedPlan.getPrice() + "$");
        findViewById(R.id.btn_back_payment).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.PaymentActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1672lambda$initViews$0$comstardimauisubscriptionPaymentActivity(view);
            }
        });
        findViewById(R.id.btn_open_kofi).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.PaymentActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1673lambda$initViews$1$comstardimauisubscriptionPaymentActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$0$com-stardima-ui-subscription-PaymentActivity, reason: not valid java name */
    /* synthetic */ void m1672lambda$initViews$0$comstardimauisubscriptionPaymentActivity(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initViews$1$com-stardima-ui-subscription-PaymentActivity, reason: not valid java name */
    /* synthetic */ void m1673lambda$initViews$1$comstardimauisubscriptionPaymentActivity(View view) {
        this.billingManager.startSubscription(this.selectedPlan);
    }

    @Override // com.stardima.managers.SubscriptionBillingManager.BillingCallback
    public void onLoading(String message) {
        this.txtLoadingMsg.setText(message);
        this.loadingOverlay.setVisibility(0);
    }

    @Override // com.stardima.managers.SubscriptionBillingManager.BillingCallback
    public void onSuccess(String message) {
        this.loadingOverlay.setVisibility(8);
        Toast.makeText(this, message, 1).show();
        ((AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class)).forceRefreshAll();
        new FirebaseAuthManager(this).updateUserPremiumStatus(true);
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(335544320);
        startActivity(intent);
        finish();
    }

    @Override // com.stardima.managers.SubscriptionBillingManager.BillingCallback
    public void onError(String error) {
        this.loadingOverlay.setVisibility(8);
        Toast.makeText(this, error, 1).show();
    }

    private void setupSafeArea() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(Color.parseColor("#09090b"));
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.payment_root), new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.subscription.PaymentActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return PaymentActivity.lambda$setupSafeArea$2(view, windowInsetsCompat);
            }
        });
    }

    static /* synthetic */ WindowInsetsCompat lambda$setupSafeArea$2(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, 0);
        return WindowInsetsCompat.CONSUMED;
    }
}

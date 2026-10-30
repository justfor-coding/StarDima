package com.stardima.ui.more;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.CoinPackageAdapter;
import com.stardima.databinding.ActivityBuyCoinBinding;
import com.stardima.managers.CoinBillingManager;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.GamificationManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.CoinPackage;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.CoinPackageResponse;
import com.stardima.response.UserStatsResponse;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.utils.ErrorMapper;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class BuyCoinActivity extends BaseActivity implements CoinBillingManager.BillingCallback {
    private CoinPackageAdapter adapter;
    private AuthViewModel authViewModel;
    private CoinBillingManager billingManager;
    private ActivityBuyCoinBinding binding;
    private int selectedPackageId = -1;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityBuyCoinBinding activityBuyCoinBindingInflate = ActivityBuyCoinBinding.inflate(getLayoutInflater());
        this.binding = activityBuyCoinBindingInflate;
        setContentView(activityBuyCoinBindingInflate.getRoot());
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        this.billingManager = new CoinBillingManager(this, this);
        handleSafeAreas();
        setupScrollAnimation();
        setupRecycler();
        this.binding.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1541lambda$onCreate$0$comstardimauimoreBuyCoinActivity(view);
            }
        });
        renderLocalBalance();
        loadPackages();
        refreshCoinsFromServer();
        observeBalance();
        if (getIntent().getData() != null) {
            handleDeepLink(getIntent().getData());
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ void m1541lambda$onCreate$0$comstardimauimoreBuyCoinActivity(View view) {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getData() != null) {
            handleDeepLink(intent.getData());
        }
    }

    private void renderLocalBalance() {
        this.binding.txtCurrentCoins.setText(String.valueOf(SecureSettingsManager.getInstance(this).getLong("coins", 0L)));
    }

    private void refreshCoinsFromServer() {
        String str = "Bearer " + FirebaseAuthManager.getUserToken(this);
        if (str.equals("Bearer null") || str.isEmpty()) {
            return;
        }
        GamificationManager.getInstance(this).refreshStats(str, new GamificationManager.StatsCallback() { // from class: com.stardima.ui.more.BuyCoinActivity.1
            @Override // com.stardima.managers.GamificationManager.StatsCallback
            public void onStatsUpdated(UserStatsResponse stats) {
                if (BuyCoinActivity.this.binding == null) {
                    return;
                }
                SecureSettingsManager.getInstance(BuyCoinActivity.this).putLong("coins", stats.coins);
                BuyCoinActivity.this.binding.txtCurrentCoins.setText(String.valueOf(stats.coins));
            }

            @Override // com.stardima.managers.GamificationManager.StatsCallback
            public void onError(String message) {
                Log.e("BuyCoinActivity", "Failed to refresh wallet: " + message);
            }
        });
    }

    private void setupRecycler() {
        this.adapter = new CoinPackageAdapter(new CoinPackageAdapter.OnPackageClickListener() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda7
            @Override // com.stardima.adapters.CoinPackageAdapter.OnPackageClickListener
            public final void onPackageClick(CoinPackage coinPackage) {
                m1542lambda$setupRecycler$1$comstardimauimoreBuyCoinActivity(coinPackage);
            }
        });
        this.binding.rvPackages.setLayoutManager(new GridLayoutManager(this, 2));
        this.binding.rvPackages.setAdapter(this.adapter);
    }

    /* JADX INFO: renamed from: lambda$setupRecycler$1$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ void m1542lambda$setupRecycler$1$comstardimauimoreBuyCoinActivity(CoinPackage coinPackage) {
        this.selectedPackageId = coinPackage.getId();
        this.billingManager.buyCoins(coinPackage.getPrice(), coinPackage.getCoins(), coinPackage.getBonusCoins());
    }

    private void loadPackages() {
        this.binding.loadingPackagesContainer.setVisibility(0);
        this.binding.rvPackages.setVisibility(8);
        ((ApiService) ApiClient.getRetrofit(this).create(ApiService.class)).getCoinPackages("Bearer " + FirebaseAuthManager.getUserToken(this)).enqueue(new Callback<CoinPackageResponse>() { // from class: com.stardima.ui.more.BuyCoinActivity.2
            @Override // retrofit2.Callback
            public void onResponse(Call<CoinPackageResponse> call, Response<CoinPackageResponse> response) {
                if (BuyCoinActivity.this.binding == null) {
                    return;
                }
                BuyCoinActivity.this.binding.loadingPackagesContainer.setVisibility(8);
                if (response.isSuccessful() && response.body() != null) {
                    BuyCoinActivity.this.binding.rvPackages.setVisibility(0);
                    BuyCoinActivity.this.adapter.submitList(response.body().getPackages());
                } else {
                    Toast.makeText(BuyCoinActivity.this, ErrorMapper.getFriendlyError("فشل تحميل الحزم"), 0).show();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<CoinPackageResponse> call, Throwable t) {
                if (BuyCoinActivity.this.binding == null) {
                    return;
                }
                BuyCoinActivity.this.binding.loadingPackagesContainer.setVisibility(8);
                Toast.makeText(BuyCoinActivity.this, ErrorMapper.getFriendlyError(t), 0).show();
            }
        });
    }

    private void observeBalance() {
        this.authViewModel.getStatusSubscribed().observe(this, new Observer() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1539lambda$observeBalance$2$comstardimauimoreBuyCoinActivity((String) obj);
            }
        });
        this.authViewModel.getAuthState().observe(this, new Observer() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1540lambda$observeBalance$3$comstardimauimoreBuyCoinActivity((AuthViewModel.AuthviewState) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeBalance$2$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ void m1539lambda$observeBalance$2$comstardimauimoreBuyCoinActivity(String str) {
        renderLocalBalance();
    }

    /* JADX INFO: renamed from: lambda$observeBalance$3$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ void m1540lambda$observeBalance$3$comstardimauimoreBuyCoinActivity(AuthViewModel.AuthviewState authviewState) {
        renderLocalBalance();
    }

    private void handleDeepLink(Uri data) {
        if (data == null) {
            return;
        }
        String scheme = data.getScheme();
        String host = data.getHost();
        if (SplashScreen.APP_NAME.equals(scheme) && "coins".equals(host)) {
            String queryParameter = data.getQueryParameter("token");
            if (queryParameter == null) {
                queryParameter = data.getQueryParameter("subscription_id");
            }
            if ("success".equals(data.getQueryParameter("billing")) && queryParameter != null) {
                this.billingManager.verifyAndSync(queryParameter, this.selectedPackageId);
            } else {
                onError("تم إلغاء عملية الدفع.");
            }
        }
    }

    @Override // com.stardima.managers.CoinBillingManager.BillingCallback
    public void onLoading(String message) {
        this.binding.txtLoadingMsg.setText(message);
        this.binding.loadingOverlay.setVisibility(0);
    }

    @Override // com.stardima.managers.CoinBillingManager.BillingCallback
    public void onSuccess(String message) {
        this.binding.loadingOverlay.setVisibility(8);
        MyApp.getInstance().showCustomToast(message, R.drawable.coin);
        refreshCoinsFromServer();
        this.authViewModel.forceRefreshAll();
        showPostPurchaseRedirectDialog();
    }

    private void showPostPurchaseRedirectDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        new IOSDialog.Builder(this).setTitle("تم الشحن بنجاح! 🎉").setMessage("تمت إضافة العملات بنجاح إلى رصيدك. هل ترغب في استخدامها لتفعيل العضوية الذهبية ومتابعة الحلقات بلا إعلانات الآن؟").setPositiveButton("الذهاب لمتجر الاستبدال", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1544x89505f86(dialogInterface, i);
            }
        }).setNegativeButton("ليس الآن", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showPostPurchaseRedirectDialog$4$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ void m1544x89505f86(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        startActivity(new Intent(this, (Class<?>) ShopActivity.class));
        finish();
    }

    @Override // com.stardima.managers.CoinBillingManager.BillingCallback
    public void onError(String error) {
        this.binding.loadingOverlay.setVisibility(8);
        Toast.makeText(this, ErrorMapper.getFriendlyError(error), 1).show();
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1538lambda$handleSafeAreas$6$comstardimauimoreBuyCoinActivity(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$6$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1538lambda$handleSafeAreas$6$comstardimauimoreBuyCoinActivity(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.getLayoutParams().height = insets.top + dpToPx(60);
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), 0);
        this.binding.walletHeader.setTranslationY(insets.top);
        return WindowInsetsCompat.CONSUMED;
    }

    private void setupScrollAnimation() {
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.more.BuyCoinActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1543x4a5d406b(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupScrollAnimation$7$com-stardima-ui-more-BuyCoinActivity, reason: not valid java name */
    /* synthetic */ void m1543x4a5d406b(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        float fMin = Math.min(1.0f, i2 / dpToPx(100));
        this.binding.stickyTitle.setAlpha(fMin);
        this.binding.topheader.getBackground().setAlpha((int) (fMin * 255.0f));
    }

    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(1, dp, getResources().getDisplayMetrics());
    }

    @Override // com.stardima.ui.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        refreshCoinsFromServer();
        this.authViewModel.forceRefreshAll();
    }
}

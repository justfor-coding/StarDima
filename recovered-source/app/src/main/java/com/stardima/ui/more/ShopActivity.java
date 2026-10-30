package com.stardima.ui.more;

import android.content.DialogInterface;
import android.os.Bundle;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.adapters.RedeemAdapter;
import com.stardima.databinding.ActivityShopBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.RedeemOptionsResponse;
import com.stardima.repository.GamificationRepository;
import com.stardima.response.RedeemResponse;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.utils.ErrorMapper;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ShopActivity extends BaseActivity {
    private AuthViewModel authViewModel;
    private ActivityShopBinding binding;
    private GamificationRepository repository;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityShopBinding activityShopBindingInflate = ActivityShopBinding.inflate(getLayoutInflater());
        this.binding = activityShopBindingInflate;
        setContentView(activityShopBindingInflate.getRoot());
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        this.repository = new GamificationRepository(this);
        handleSafeAreas();
        setupScrollAnimation();
        renderLocalBalance();
        this.binding.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1591lambda$onCreate$0$comstardimauimoreShopActivity(view);
            }
        });
        loadRedeemOptions();
        observeBalance();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-more-ShopActivity, reason: not valid java name */
    /* synthetic */ void m1591lambda$onCreate$0$comstardimauimoreShopActivity(View view) {
        finish();
    }

    private void renderLocalBalance() {
        this.binding.txtCurrentCoins.setText(String.valueOf(SecureSettingsManager.getInstance(this).getLong("coins", 0L)));
    }

    private void observeBalance() {
        this.authViewModel.getAuthState().observe(this, new Observer() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1590lambda$observeBalance$1$comstardimauimoreShopActivity((AuthViewModel.AuthviewState) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeBalance$1$com-stardima-ui-more-ShopActivity, reason: not valid java name */
    /* synthetic */ void m1590lambda$observeBalance$1$comstardimauimoreShopActivity(AuthViewModel.AuthviewState authviewState) {
        renderLocalBalance();
    }

    private void loadRedeemOptions() {
        this.binding.loadingShopContainer.setVisibility(0);
        this.binding.rvRedeemOptions.setVisibility(8);
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null) {
            this.binding.loadingShopContainer.setVisibility(8);
        } else {
            this.repository.getRedeemOptions(userToken).enqueue(new Callback<RedeemOptionsResponse>() { // from class: com.stardima.ui.more.ShopActivity.1
                @Override // retrofit2.Callback
                public void onResponse(Call<RedeemOptionsResponse> call, Response<RedeemOptionsResponse> response) {
                    if (ShopActivity.this.binding == null) {
                        return;
                    }
                    ShopActivity.this.binding.loadingShopContainer.setVisibility(8);
                    if (response.isSuccessful() && response.body() != null) {
                        ShopActivity.this.binding.rvRedeemOptions.setVisibility(0);
                        ShopActivity.this.setupRecycler(response.body());
                    } else {
                        Toast.makeText(ShopActivity.this, ErrorMapper.getFriendlyError("فشل جلب خيارات الاستبدال"), 0).show();
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<RedeemOptionsResponse> call, Throwable t) {
                    if (ShopActivity.this.binding == null) {
                        return;
                    }
                    ShopActivity.this.binding.loadingShopContainer.setVisibility(8);
                    Toast.makeText(ShopActivity.this, ErrorMapper.getFriendlyError(t), 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupRecycler(RedeemOptionsResponse data) {
        RedeemAdapter redeemAdapter = new RedeemAdapter(data.options, new RedeemAdapter.OnRedeemClickListener() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda3
            @Override // com.stardima.adapters.RedeemAdapter.OnRedeemClickListener
            public final void onRedeemClick(String str, int i) {
                m1593lambda$setupRecycler$4$comstardimauimoreShopActivity(str, i);
            }
        });
        this.binding.rvRedeemOptions.setLayoutManager(new LinearLayoutManager(this));
        this.binding.rvRedeemOptions.setAdapter(redeemAdapter);
    }

    /* JADX INFO: renamed from: lambda$setupRecycler$4$com-stardima-ui-more-ShopActivity, reason: not valid java name */
    /* synthetic */ void m1593lambda$setupRecycler$4$comstardimauimoreShopActivity(final String str, int i) {
        new IOSDialog.Builder(this).setTitle("تأكيد الاستبدال").setMessage("هل تريد بالتأكيد استبدال " + i + " عملة لتفعيل هذا الاشتراك؟").setPositiveButton("نعم، استبدل الآن", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                m1592lambda$setupRecycler$2$comstardimauimoreShopActivity(str, dialogInterface, i2);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$setupRecycler$2$com-stardima-ui-more-ShopActivity, reason: not valid java name */
    /* synthetic */ void m1592lambda$setupRecycler$2$comstardimauimoreShopActivity(String str, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        executeRedeem(str);
    }

    private void executeRedeem(String optionKey) {
        this.binding.txtLoadingMsg.setText("جاري معالجة طلب الاستبدال...");
        this.binding.loadingOverlay.setVisibility(0);
        this.repository.redeemCoins(FirebaseAuthManager.getUserToken(this), optionKey).enqueue(new Callback<RedeemResponse>() { // from class: com.stardima.ui.more.ShopActivity.2
            @Override // retrofit2.Callback
            public void onResponse(Call<RedeemResponse> call, Response<RedeemResponse> response) {
                if (ShopActivity.this.binding == null) {
                    return;
                }
                ShopActivity.this.binding.loadingOverlay.setVisibility(8);
                if (response.isSuccessful() && response.body() != null) {
                    MyApp.getInstance().showCustomToast(response.body().message, R.drawable.check);
                    ShopActivity.this.authViewModel.forceRefreshAll();
                    ShopActivity.this.finish();
                } else {
                    try {
                        Toast.makeText(ShopActivity.this, ErrorMapper.getFriendlyError(new JSONObject(response.errorBody().string()).optString("message", "فشلت العملية")), 1).show();
                    } catch (Exception unused) {
                        Toast.makeText(ShopActivity.this, ErrorMapper.getFriendlyError("رصيد غير كافٍ للاستبدال"), 1).show();
                    }
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<RedeemResponse> call, Throwable t) {
                if (ShopActivity.this.binding == null) {
                    return;
                }
                ShopActivity.this.binding.loadingOverlay.setVisibility(8);
                Toast.makeText(ShopActivity.this, ErrorMapper.getFriendlyError(t), 0).show();
            }
        });
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1589lambda$handleSafeAreas$5$comstardimauimoreShopActivity(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$5$com-stardima-ui-more-ShopActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1589lambda$handleSafeAreas$5$comstardimauimoreShopActivity(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.getLayoutParams().height = insets.top + dpToPx(60);
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), 0);
        this.binding.walletHeader.setTranslationY(insets.top);
        return WindowInsetsCompat.CONSUMED;
    }

    private void setupScrollAnimation() {
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.more.ShopActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1594lambda$setupScrollAnimation$6$comstardimauimoreShopActivity(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupScrollAnimation$6$com-stardima-ui-more-ShopActivity, reason: not valid java name */
    /* synthetic */ void m1594lambda$setupScrollAnimation$6$comstardimauimoreShopActivity(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        float fMin = Math.min(1.0f, i2 / dpToPx(100));
        this.binding.stickyTitle.setAlpha(fMin);
        this.binding.topheader.getBackground().setAlpha((int) (fMin * 255.0f));
    }

    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(1, dp, getResources().getDisplayMetrics());
    }
}

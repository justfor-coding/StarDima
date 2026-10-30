package com.stardima.ui.subscription;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.SubscriptionStatus;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.tools.IOSDialog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ManageSubscriptionActivity extends BaseActivity {
    private MaterialButton btnRenew;
    private View cardMainStatus;
    private View dividerEndDate;
    private LinearProgressIndicator progressBar;
    private View rowEndDate;
    private TextView txtDaysLeft;
    private TextView txtEndDate;
    private TextView txtPlanTitle;
    private TextView txtStartDate;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_manage_subscription);
        applySafeAreas();
        initViews();
        fetchCurrentStatus();
    }

    private void applySafeAreas() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_manage_sub), new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ManageSubscriptionActivity.lambda$applySafeAreas$0(view, windowInsetsCompat);
            }
        });
    }

    static /* synthetic */ WindowInsetsCompat lambda$applySafeAreas$0(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    private void initViews() {
        this.txtPlanTitle = (TextView) findViewById(R.id.txt_plan_title);
        this.txtDaysLeft = (TextView) findViewById(R.id.txt_days_left);
        this.txtStartDate = (TextView) findViewById(R.id.txt_start_date);
        this.txtEndDate = (TextView) findViewById(R.id.txt_end_date);
        this.progressBar = (LinearProgressIndicator) findViewById(R.id.sub_progress);
        this.cardMainStatus = findViewById(R.id.card_main_status);
        this.btnRenew = (MaterialButton) findViewById(R.id.btn_renew);
        this.rowEndDate = findViewById(R.id.row_end_date);
        this.dividerEndDate = findViewById(R.id.divider_end_date);
        findViewById(R.id.btn_back).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1667x2b17c7c8(view);
            }
        });
        this.btnRenew.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1668x50abd0c9(view);
            }
        });
        findViewById(R.id.btn_cancel_request).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1669x763fd9ca(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$1$com-stardima-ui-subscription-ManageSubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1667x2b17c7c8(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initViews$2$com-stardima-ui-subscription-ManageSubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1668x50abd0c9(View view) {
        startActivity(new Intent(this, (Class<?>) SubscriptionActivity.class));
    }

    /* JADX INFO: renamed from: lambda$initViews$3$com-stardima-ui-subscription-ManageSubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1669x763fd9ca(View view) {
        showCancelConfirmationDialog();
    }

    private void fetchCurrentStatus() {
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null) {
            finish();
        } else {
            ((ApiService) ApiClient.getRetrofit(this).create(ApiService.class)).getSubscriptionStatus("Bearer " + userToken).enqueue(new Callback<SubscriptionStatus>() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity.1
                @Override // retrofit2.Callback
                public void onResponse(Call<SubscriptionStatus> call, Response<SubscriptionStatus> response) {
                    if (!response.isSuccessful() || response.body() == null) {
                        return;
                    }
                    ManageSubscriptionActivity.this.updateUI(response.body());
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<SubscriptionStatus> call, Throwable t) {
                    Toast.makeText(ManageSubscriptionActivity.this, "حدث خطأ في الاتصال", 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUI(SubscriptionStatus status) {
        this.txtPlanTitle.setText(status.plan + ("waiting".equals(status.status) ? " ⏳" : " 🚀"));
        if (status.plan != null && (status.plan.contains("مدى الحياة") || status.plan.toLowerCase().contains("lifetime"))) {
            TextView textView = this.txtStartDate;
            if (textView != null) {
                textView.setText(status.starts_at != null ? status.starts_at.split(" ")[0] : "---");
            }
            View view = this.rowEndDate;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.dividerEndDate;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            LinearProgressIndicator linearProgressIndicator = this.progressBar;
            if (linearProgressIndicator != null) {
                linearProgressIndicator.setVisibility(8);
            }
            this.txtDaysLeft.setText("عضوية مفعلة مدى الحياة! ♾️");
            this.txtDaysLeft.setTextColor(-1);
            return;
        }
        View view3 = this.rowEndDate;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.dividerEndDate;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        LinearProgressIndicator linearProgressIndicator2 = this.progressBar;
        if (linearProgressIndicator2 != null) {
            linearProgressIndicator2.setVisibility(0);
        }
        TextView textView2 = this.txtStartDate;
        if (textView2 != null) {
            textView2.setText(status.starts_at != null ? status.starts_at.split(" ")[0] : "---");
        }
        TextView textView3 = this.txtEndDate;
        if (textView3 != null) {
            textView3.setText(status.ends_at != null ? status.ends_at.split(" ")[0] : "---");
        }
        if ("waiting".equals(status.status)) {
            this.txtDaysLeft.setText("بانتظار تأكيد الإدارة... خليك صبور! ☕");
            this.txtDaysLeft.setTextColor(InputDeviceCompat.SOURCE_ANY);
            this.progressBar.setIndeterminate(true);
        } else {
            if (status.starts_at == null || status.ends_at == null) {
                return;
            }
            this.progressBar.setIndeterminate(false);
            calculateTimeLeft(status.starts_at, status.ends_at);
        }
    }

    private void calculateTimeLeft(String startStr, String endStr) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            Date date = simpleDateFormat.parse(startStr);
            Date date2 = simpleDateFormat.parse(endStr);
            Date date3 = new Date();
            long time = date2.getTime() - date.getTime();
            long time2 = date2.getTime() - date3.getTime();
            if (time2 > 0) {
                long days = TimeUnit.MILLISECONDS.toDays(time2);
                this.txtDaysLeft.setText("باقي لك " + days + " يوم من المتعة! 🍿");
                this.txtDaysLeft.setTextColor(-1);
                if (time > 0) {
                    this.progressBar.setProgress((int) ((time2 * 100) / time));
                }
                if (days < 3) {
                    this.txtDaysLeft.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.txtDaysLeft.setText("أوه! باقي " + days + " أيام فقط. لا تخلي المتعة تنتهي! 😱");
                    return;
                }
                return;
            }
            this.txtDaysLeft.setText("انتهى اشتراكك. الميزات مقفلة حالياً 🔒");
            this.txtDaysLeft.setTextColor(Color.parseColor("#FF3B30"));
            this.progressBar.setProgress(0);
            this.btnRenew.setText("إعادة تفعيل الميزات ⚡");
            this.btnRenew.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.brand_red));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showCancelConfirmationDialog() {
        new IOSDialog.Builder(this).setTitle("إلغاء الاشتراك؟ 😢").setMessage("هل أنت متأكد؟ ستفقد الوصول إلى كافة ميزات VIP فوراً.").setCancelable(true).setPositiveButton("نعم، إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1670x265891fb(dialogInterface, i);
            }
        }).setNegativeButton("تراجع", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showCancelConfirmationDialog$4$com-stardima-ui-subscription-ManageSubscriptionActivity, reason: not valid java name */
    /* synthetic */ void m1670x265891fb(DialogInterface dialogInterface, int i) {
        performCancellation();
    }

    private void performCancellation() {
        Toast.makeText(this, "جاري معالجة الطلب...", 0).show();
        String str = "Bearer " + FirebaseAuthManager.getUserToken(this);
        ApiService apiService = (ApiService) ApiClient.getRetrofit(this).create(ApiService.class);
        Log.e("subs token", str);
        Log.e("subs ", apiService.toString());
        apiService.cancelSubscription(str).enqueue(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.stardima.ui.subscription.ManageSubscriptionActivity$2, reason: invalid class name */
    class AnonymousClass2 implements Callback<ResponseBody> {
        AnonymousClass2() {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
            Log.e("subs " + response, response.message());
            if (response.isSuccessful()) {
                new IOSDialog.Builder(ManageSubscriptionActivity.this).setTitle("تم الإلغاء").setMessage("تم إلغاء اشتراكك بنجاح.").setPositiveButton("حسناً", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.subscription.ManageSubscriptionActivity$2$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        m1671xb63d5131(dialogInterface, i);
                    }
                }).show();
            } else {
                Log.i("SUB", "subs " + response);
            }
        }

        /* JADX INFO: renamed from: lambda$onResponse$0$com-stardima-ui-subscription-ManageSubscriptionActivity$2, reason: not valid java name */
        /* synthetic */ void m1671xb63d5131(DialogInterface dialogInterface, int i) {
            Intent intent = new Intent(ManageSubscriptionActivity.this, (Class<?>) MainActivity.class);
            intent.addFlags(335544320);
            ManageSubscriptionActivity.this.startActivity(intent);
            ManageSubscriptionActivity.this.finish();
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<ResponseBody> call, Throwable t) {
            Log.i("SUB", "subs " + t.toString());
            Toast.makeText(ManageSubscriptionActivity.this, "خطأ في الاتصال", 0).show();
        }
    }
}

package com.stardima.ui.more;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.adapters.QuestAdapter;
import com.stardima.databinding.ActivityQuestsBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.QuestManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.QuestItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class QuestsActivity extends AppCompatActivity {
    private AuthViewModel authViewModel;
    private ActivityQuestsBinding binding;
    private QuestAdapter questAdapter;
    private QuestManager questManager;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        ActivityQuestsBinding activityQuestsBindingInflate = ActivityQuestsBinding.inflate(getLayoutInflater());
        this.binding = activityQuestsBindingInflate;
        setContentView(activityQuestsBindingInflate.getRoot());
        this.questManager = QuestManager.getInstance(this);
        handleSafeAreas();
        setupScrollAnimation();
        setupRecycler();
        this.binding.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.QuestsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1583lambda$onCreate$0$comstardimauimoreQuestsActivity(view);
            }
        });
        loadQuestsData();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-more-QuestsActivity, reason: not valid java name */
    /* synthetic */ void m1583lambda$onCreate$0$comstardimauimoreQuestsActivity(View view) {
        finish();
    }

    private void setupRecycler() {
        this.questAdapter = new QuestAdapter(new QuestAdapter.OnClaimListener() { // from class: com.stardima.ui.more.QuestsActivity$$ExternalSyntheticLambda1
            @Override // com.stardima.adapters.QuestAdapter.OnClaimListener
            public final void onClaim(QuestItem questItem) {
                m1584lambda$setupRecycler$1$comstardimauimoreQuestsActivity(questItem);
            }
        });
        this.binding.rvQuests.setLayoutManager(new LinearLayoutManager(this));
        this.binding.rvQuests.setAdapter(this.questAdapter);
    }

    /* JADX INFO: renamed from: lambda$setupRecycler$1$com-stardima-ui-more-QuestsActivity, reason: not valid java name */
    /* synthetic */ void m1584lambda$setupRecycler$1$comstardimauimoreQuestsActivity(QuestItem questItem) {
        String userToken = getUserToken();
        if (userToken == null) {
            Toast.makeText(this, "يجب تسجيل الدخول", 0).show();
        } else {
            this.questManager.claimReward(userToken, questItem, new QuestManager.QuestCallback() { // from class: com.stardima.ui.more.QuestsActivity.1
                @Override // com.stardima.managers.QuestManager.QuestCallback
                public void onQuestsLoaded(List<QuestItem> quests) {
                }

                @Override // com.stardima.managers.QuestManager.QuestCallback
                public void onRewardClaimed(int progressId, int coinsEarned) {
                    MyApp.getInstance().showCustomToast("حصلت على " + coinsEarned + " عملة!", R.drawable.coin);
                    QuestsActivity.this.loadQuestsData();
                    if (QuestsActivity.this.authViewModel != null) {
                        QuestsActivity.this.authViewModel.fetchSubscriptionStatus();
                    }
                }

                @Override // com.stardima.managers.QuestManager.QuestCallback
                public void onError(String message) {
                    Toast.makeText(QuestsActivity.this, "فشل الاستلام: " + message, 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadQuestsData() {
        String userToken = getUserToken();
        if (userToken == null) {
            showEmptyState();
        } else {
            this.binding.loadingRooms.setVisibility(0);
            this.questManager.loadQuests(userToken, new QuestManager.QuestCallback() { // from class: com.stardima.ui.more.QuestsActivity.2
                @Override // com.stardima.managers.QuestManager.QuestCallback
                public void onRewardClaimed(int id, int c) {
                }

                @Override // com.stardima.managers.QuestManager.QuestCallback
                public void onQuestsLoaded(List<QuestItem> quests) {
                    if (QuestsActivity.this.binding == null) {
                        return;
                    }
                    QuestsActivity.this.binding.loadingRooms.setVisibility(8);
                    if (quests != null && !quests.isEmpty()) {
                        QuestsActivity.this.binding.rvQuests.setVisibility(0);
                        QuestsActivity.this.binding.emptyState.setVisibility(8);
                        QuestsActivity.this.questAdapter.submitList(quests);
                        return;
                    }
                    QuestsActivity.this.showEmptyState();
                }

                @Override // com.stardima.managers.QuestManager.QuestCallback
                public void onError(String msg) {
                    QuestsActivity.this.binding.loadingRooms.setVisibility(8);
                    QuestsActivity.this.showEmptyState();
                    Toast.makeText(QuestsActivity.this, msg, 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEmptyState() {
        this.binding.rvQuests.setVisibility(8);
        this.binding.emptyState.setVisibility(0);
    }

    private String getUserToken() {
        return SecureSettingsManager.getInstance(this).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.more.QuestsActivity$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1582lambda$handleSafeAreas$2$comstardimauimoreQuestsActivity(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$2$com-stardima-ui-more-QuestsActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1582lambda$handleSafeAreas$2$comstardimauimoreQuestsActivity(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        int iDpToPx = insets.top + dpToPx(60);
        view.getLayoutParams().height = iDpToPx;
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), 0);
        this.binding.largeHeaderContainer.setPadding(this.binding.largeHeaderContainer.getPaddingLeft(), iDpToPx + dpToPx(20), this.binding.largeHeaderContainer.getPaddingRight(), this.binding.largeHeaderContainer.getPaddingBottom());
        return WindowInsetsCompat.CONSUMED;
    }

    private void setupScrollAnimation() {
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.more.QuestsActivity$$ExternalSyntheticLambda3
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1585xa0c9b557(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupScrollAnimation$3$com-stardima-ui-more-QuestsActivity, reason: not valid java name */
    /* synthetic */ void m1585xa0c9b557(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        float f = i2;
        float fMin = Math.min(1.0f, f / dpToPx(100));
        this.binding.stickyTitle.setAlpha(fMin);
        this.binding.topheader.getBackground().setAlpha((int) (255.0f * fMin));
        this.binding.largeHeaderContainer.setAlpha(1.0f - fMin);
        this.binding.largeHeaderContainer.setTranslationY(f * 0.5f);
    }

    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(1, dp, getResources().getDisplayMetrics());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        loadQuestsData();
    }
}

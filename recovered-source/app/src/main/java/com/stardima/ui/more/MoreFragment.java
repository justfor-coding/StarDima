package com.stardima.ui.more;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.Glide;
import com.stardima.MainActivity;
import com.stardima.MyApp;
import com.stardima.SplashScreen;
import com.stardima.adapters.BadgeAdapter;
import com.stardima.adapters.QuestAdapter;
import com.stardima.databinding.FragmentNotificationsBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.GamificationManager;
import com.stardima.managers.QuestManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.managers.WatchPartyManager;
import com.stardima.response.UserStatsResponse;
import com.stardima.response.WatchPartyResponses;
import com.stardima.ui.auth.EditProfileActivity;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.dashboard.UpdateActivity;
import com.stardima.ui.subscription.ManageSubscriptionActivity;
import com.stardima.ui.subscription.SubscriptionActivity;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.ui.tools.StreakDialog;
import com.stardima.ui.tools.UiDialogs;
import com.stardima.ui.watchparty.MyRoomsActivity;
import com.stardima.utils.PlayerManager;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class MoreFragment extends Fragment {
    private AuthViewModel authViewModel;
    private BadgeAdapter badgeAdapter;
    private FragmentNotificationsBinding binding;
    private GamificationManager gamificationManager;
    private QuestAdapter questAdapter;
    private QuestManager questManager;

    static /* synthetic */ boolean lambda$setupShop$3(View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FragmentNotificationsBinding fragmentNotificationsBindingInflate = FragmentNotificationsBinding.inflate(inflater, container, false);
        this.binding = fragmentNotificationsBindingInflate;
        return fragmentNotificationsBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.authViewModel = (AuthViewModel) new ViewModelProvider(requireActivity()).get(AuthViewModel.class);
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) requireActivity()).hideStatusBar();
        }
        this.gamificationManager = GamificationManager.getInstance(requireContext());
        this.questManager = QuestManager.getInstance(requireContext());
        handleSafeAreas();
        initScrollBehavior();
        setupClickListeners();
        observeAuthState();
        loadUpdateInfo();
        setupShop();
        setupQuestList();
        setupBadgeRecycler();
        setupGamificationListener();
        observeSubscriptionState();
        renderLocalGamificationStats();
        animateEnterViews();
    }

    private void animateEnterViews() {
        animateSingleView(this.binding.statsContainer, 100);
        animateSingleView(this.binding.gamistat, 200);
    }

    private void animateSingleView(View view, int delay) {
        if (view == null) {
            return;
        }
        view.setAlpha(0.0f);
        view.setTranslationY(60.0f);
        view.animate().alpha(1.0f).translationY(0.0f).setStartDelay(delay).setDuration(500L).setInterpolator(new DecelerateInterpolator(1.5f)).start();
    }

    private void renderLocalGamificationStats() {
        if (this.binding == null) {
            return;
        }
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(requireContext());
        long j = secureSettingsManager.getLong("coins", 0L);
        long j2 = secureSettingsManager.getLong("xp", 0L);
        int i = secureSettingsManager.getInt("streak_count", 0);
        this.binding.tvCoinsVal.setText(String.format(Locale.getDefault(), "%, d", Long.valueOf(j)));
        this.binding.tvStreakVal.setText(String.valueOf(i));
        int i2 = ((int) (j2 / 1000)) + 1;
        int i3 = (int) (j2 % 1000);
        this.binding.tvUserLevel.setText("LVL " + i2);
        this.binding.tvXpVal.setText(i3 + " / 1000 XP");
        int i4 = i3 / 10;
        this.binding.xpProgressBar.setProgress(i4, false);
        this.binding.profileLevelProgress.setProgress(i4, false);
    }

    private void setupBadgeRecycler() {
        this.badgeAdapter = new BadgeAdapter();
        this.binding.rvBadges.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        this.binding.rvBadges.setAdapter(this.badgeAdapter);
    }

    private void setupGamificationListener() {
        this.gamificationManager.setEventListener(new GamificationManager.GamificationEventListener() { // from class: com.stardima.ui.more.MoreFragment.1
            @Override // com.stardima.managers.GamificationManager.GamificationEventListener
            public void onStreakIncreased(int newCount) {
                StreakDialog.show(MoreFragment.this.requireContext(), newCount);
            }

            @Override // com.stardima.managers.GamificationManager.GamificationEventListener
            public void onCoinsEarned(int amount) {
                UiDialogs.showCoinsReward(MoreFragment.this.requireContext(), amount);
            }

            @Override // com.stardima.managers.GamificationManager.GamificationEventListener
            public void onBadgeUnlocked(UserStatsResponse.BadgeItem badge) {
                UiDialogs.showBadgeUnlocked(MoreFragment.this.requireContext(), badge);
            }
        });
    }

    private void loadUpdateInfo() {
        try {
            String string = SecureSettingsManager.getInstance(requireContext()).getString(CryptoManager.decrypt("sZmDG0bwb8UprowJ/6DATQ=="), null);
            if (string == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            showUpdateInUI(jSONObject.optString("latest_version", "1.0.0"), jSONObject.optString("minimum_version", "1.0.0"), jSONObject.optString("message", "تحديث جديد متوفر"), jSONObject.optString("update_url", ""), jSONObject.optBoolean("is_required", false), jSONObject.optBoolean("can_skip", true));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showUpdateInUI(final String latestVersion, final String minimumVersion, final String message, final String updateUrl, final boolean isRequired, final boolean canSkip) {
        try {
            final String str = requireActivity().getPackageManager().getPackageInfo(requireActivity().getPackageName(), 0).versionName;
            this.binding.tvAppVersion.setText("الإصدار الحالي: " + str);
            int iCompareVersions = compareVersions(str, latestVersion);
            if (iCompareVersions < 0) {
                this.binding.tvAppLastVersion.setTextColor(ContextCompat.getColor(requireContext(), R.color.holo_red_light));
                if (compareVersions(str, minimumVersion) < 0) {
                    this.binding.tvAppLastVersion.setText("تحديث إجباري متوفر: " + latestVersion);
                } else {
                    this.binding.tvAppLastVersion.setText("يوجد تحديث جديد: " + latestVersion);
                }
                this.binding.serviceAppInfo.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m1574lambda$showUpdateInUI$0$comstardimauimoreMoreFragment(message, updateUrl, latestVersion, str, minimumVersion, isRequired, canSkip, view);
                    }
                });
                return;
            }
            if (iCompareVersions > 0) {
                this.binding.tvAppLastVersion.setTextColor(ContextCompat.getColor(requireContext(), R.color.holo_blue_light));
                this.binding.tvAppLastVersion.setText("إصدار تجريبي (أحدث من المتوفر): " + str);
                this.binding.serviceAppInfo.setOnClickListener(null);
            } else {
                this.binding.tvAppLastVersion.setTextColor(ContextCompat.getColor(requireContext(), R.color.holo_green_light));
                this.binding.tvAppLastVersion.setText("أنت تستخدم أحدث إصدار ✔️");
                this.binding.serviceAppInfo.setOnClickListener(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: lambda$showUpdateInUI$0$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1574lambda$showUpdateInUI$0$comstardimauimoreMoreFragment(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, View view) {
        Intent intent = new Intent(requireContext(), (Class<?>) UpdateActivity.class);
        intent.putExtra("message", str);
        intent.putExtra("update_url", str2);
        intent.putExtra("latest_version", str3);
        intent.putExtra("is_forced", compareVersions(str4, str5) < 0 || (z && !z2));
        startActivity(intent);
    }

    private int compareVersions(String version1, String version2) {
        String[] strArrSplit = version1.split("\\.");
        String[] strArrSplit2 = version2.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (i < iMax) {
            int i2 = i < strArrSplit.length ? Integer.parseInt(strArrSplit[i].replaceAll("\\D", "")) : 0;
            int i3 = i < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i].replaceAll("\\D", "")) : 0;
            if (i2 < i3) {
                return -1;
            }
            if (i2 > i3) {
                return 1;
            }
            i++;
        }
        return 0;
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1552lambda$handleSafeAreas$1$comstardimauimoreMoreFragment(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$1$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1552lambda$handleSafeAreas$1$comstardimauimoreMoreFragment(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), view.getPaddingBottom());
        view.getLayoutParams().height = insets.top + ((int) TypedValue.applyDimension(1, 60.0f, getResources().getDisplayMetrics()));
        return windowInsetsCompat;
    }

    private void initScrollBehavior() {
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 120.0f, getResources().getDisplayMetrics());
        this.binding.mainScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                m1553lambda$initScrollBehavior$2$comstardimauimoreMoreFragment(iApplyDimension, view, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$2$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1553lambda$initScrollBehavior$2$comstardimauimoreMoreFragment(int i, View view, int i2, int i3, int i4, int i5) {
        float fMin = Math.min(1.0f, i3 / i);
        int i6 = i3 - i5;
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            if (i6 > 15) {
                mainActivity.hideBottomNav();
            } else if (i6 < -15) {
                mainActivity.showBottomNav();
            }
        }
        this.binding.topheader.setAlpha(fMin);
        this.binding.profileImageContainer.setAlpha(1.0f - (fMin * 0.8f));
    }

    private void observeUserStats() {
        String string = SecureSettingsManager.getInstance(requireContext()).getString(FirebaseAuthManager.KEY_TOKEN, null);
        if (string == null) {
            return;
        }
        this.gamificationManager.refreshStats(string, new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.stardima.ui.more.MoreFragment$2, reason: invalid class name */
    class AnonymousClass2 implements GamificationManager.StatsCallback {
        @Override // com.stardima.managers.GamificationManager.StatsCallback
        public void onError(String message) {
        }

        AnonymousClass2() {
        }

        @Override // com.stardima.managers.GamificationManager.StatsCallback
        public void onStatsUpdated(UserStatsResponse stats) {
            if (MoreFragment.this.binding == null) {
                return;
            }
            SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(MoreFragment.this.requireContext());
            secureSettingsManager.putLong("coins", stats.coins);
            secureSettingsManager.putLong("xp", stats.xp);
            secureSettingsManager.putInt("streak_count", stats.streak.count);
            MoreFragment.this.binding.countComments.setText(String.valueOf(stats.commentsCount));
            MoreFragment.this.binding.countLibrary.setText(String.valueOf(stats.libraryCount));
            MoreFragment.this.binding.countWatching.setText(String.valueOf(stats.watchingCount));
            if (stats.bio != null) {
                MoreFragment.this.binding.tvBio.setText(stats.bio);
            } else {
                MoreFragment.this.binding.tvBio.setVisibility(8);
            }
            MoreFragment.this.binding.jointxt.setText("انضم في " + stats.joinedYear);
            if (stats.coverPhoto != null) {
                Glide.with(MoreFragment.this.requireActivity()).load(stats.coverPhoto).placeholder(com.stardima.R.color.shimmer_background).into(MoreFragment.this.binding.ivCoverPhoto);
            }
            if (stats.isVerified) {
                MoreFragment.this.binding.icVerified.setVisibility(0);
            }
            if (stats.isPremium) {
                MoreFragment.this.binding.icPremiumBadge.setVisibility(0);
            }
            MoreFragment.this.binding.usernameHandleText.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$2$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1575lambda$onStatsUpdated$0$comstardimauimoreMoreFragment$2(view);
                }
            });
            MoreFragment.this.binding.tvCoinsVal.setText(String.format(Locale.getDefault(), "%, d", Integer.valueOf(stats.coins)));
            MoreFragment.this.binding.tvStreakVal.setText(String.valueOf(stats.streak.count));
            int i = (stats.xp / 1000) + 1;
            int i2 = stats.xp % 1000;
            MoreFragment.this.binding.tvUserLevel.setText("LVL " + String.valueOf(i));
            MoreFragment.this.binding.tvXpVal.setText(i2 + " / 1000 XP");
            if (stats.badges != null) {
                MoreFragment.this.badgeAdapter.submitList(stats.badges);
            }
            int i3 = i2 / 10;
            MoreFragment.this.binding.xpProgressBar.setProgress(i3, true);
            MoreFragment.this.binding.profileLevelProgress.setProgress(i3, true);
        }

        /* JADX INFO: renamed from: lambda$onStatsUpdated$0$com-stardima-ui-more-MoreFragment$2, reason: not valid java name */
        /* synthetic */ void m1575lambda$onStatsUpdated$0$comstardimauimoreMoreFragment$2(View view) {
            String string = MoreFragment.this.binding.usernameHandleText.getText().toString();
            if (!string.startsWith("@")) {
                string = "@" + string;
            }
            ((ClipboardManager) MoreFragment.this.requireContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("username", string));
            MyApp.getInstance().showCustomToast("تم نسخ " + string, com.stardima.R.drawable.check);
        }
    }

    private void setupShop() {
        this.binding.btnOpenShop.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MoreFragment.lambda$setupShop$3(view, motionEvent);
            }
        });
        this.binding.btnOpenShop.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1572lambda$setupShop$4$comstardimauimoreMoreFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupShop$4$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1572lambda$setupShop$4$comstardimauimoreMoreFragment(View view) {
        if (getUserToken() == null) {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(requireContext(), (Class<?>) ShopActivity.class));
        }
    }

    private String getUserToken() {
        return SecureSettingsManager.getInstance(requireContext()).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    private void setupQuestList() {
        this.binding.btnOpenQuests.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1571lambda$setupQuestList$5$comstardimauimoreMoreFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupQuestList$5$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1571lambda$setupQuestList$5$comstardimauimoreMoreFragment(View view) {
        if (getUserToken() == null) {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(requireContext(), (Class<?>) QuestsActivity.class));
        }
    }

    private void setupClickListeners() {
        this.binding.loginshow.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1565lambda$setupClickListeners$6$comstardimauimoreMoreFragment(view);
            }
        });
        this.binding.logoutButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1566lambda$setupClickListeners$7$comstardimauimoreMoreFragment(view);
            }
        });
        this.binding.btnEditProfile.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1567lambda$setupClickListeners$8$comstardimauimoreMoreFragment(view);
            }
        });
        this.binding.btnMyRooms.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1568lambda$setupClickListeners$9$comstardimauimoreMoreFragment(view);
            }
        });
        this.binding.btnOpenBuycoin.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1558lambda$setupClickListeners$10$comstardimauimoreMoreFragment(view);
            }
        });
        this.binding.serviceInstagram.setVisibility(8);
        final String pref = getPref(CryptoManager.decrypt("h1KA0az1PBvldUhTbAtL6Q=="), "https://jcartoon.top");
        final String str = "https://stardima.com/social/telegram.php";
        this.binding.serviceTelegram.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1559lambda$setupClickListeners$11$comstardimauimoreMoreFragment(str, view);
            }
        });
        final String str2 = "https://www.instagram.com/myjcartoon";
        this.binding.serviceInstagram.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1560lambda$setupClickListeners$12$comstardimauimoreMoreFragment(str2, view);
            }
        });
        final String str3 = "https://stardima.com/social/tiktok.php";
        this.binding.serviceTiktok.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1561lambda$setupClickListeners$13$comstardimauimoreMoreFragment(str3, view);
            }
        });
        final String str4 = "https://stardima.com/social/facebook.php";
        this.binding.serviceFacebook.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1562lambda$setupClickListeners$14$comstardimauimoreMoreFragment(str4, view);
            }
        });
        this.binding.serviceAppInfo.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1563lambda$setupClickListeners$15$comstardimauimoreMoreFragment(pref, view);
            }
        });
        final String str5 = "https://t.me/+j0-7cMsBrHYyYjU0";
        this.binding.contactustelegram.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1564lambda$setupClickListeners$16$comstardimauimoreMoreFragment(str5, view);
            }
        });
        setupPlayerChoice();
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$6$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1565lambda$setupClickListeners$6$comstardimauimoreMoreFragment(View view) {
        startActivity(new Intent(requireActivity(), (Class<?>) LoginActivity.class));
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$7$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1566lambda$setupClickListeners$7$comstardimauimoreMoreFragment(View view) {
        showLogoutConfirmationDialog();
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$8$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1567lambda$setupClickListeners$8$comstardimauimoreMoreFragment(View view) {
        startActivity(new Intent(requireActivity(), (Class<?>) EditProfileActivity.class));
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$9$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1568lambda$setupClickListeners$9$comstardimauimoreMoreFragment(View view) {
        startActivity(new Intent(requireActivity(), (Class<?>) MyRoomsActivity.class));
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$10$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1558lambda$setupClickListeners$10$comstardimauimoreMoreFragment(View view) {
        if (getUserToken() == null) {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(requireActivity(), (Class<?>) BuyCoinActivity.class));
        }
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$11$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1559lambda$setupClickListeners$11$comstardimauimoreMoreFragment(String str, View view) {
        openUrlInBrowser(str);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$12$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1560lambda$setupClickListeners$12$comstardimauimoreMoreFragment(String str, View view) {
        openUrlInBrowser(str);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$13$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1561lambda$setupClickListeners$13$comstardimauimoreMoreFragment(String str, View view) {
        openUrlInBrowser(str);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$14$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1562lambda$setupClickListeners$14$comstardimauimoreMoreFragment(String str, View view) {
        openUrlInBrowser(str);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$15$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1563lambda$setupClickListeners$15$comstardimauimoreMoreFragment(String str, View view) {
        openUrlInBrowser(str);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$16$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1564lambda$setupClickListeners$16$comstardimauimoreMoreFragment(String str, View view) {
        openUrlInBrowser(str);
    }

    private void setupPlayerChoice() {
        updateCurrentPlayerUI();
        this.binding.settingsPlayerChoice.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1570lambda$setupPlayerChoice$18$comstardimauimoreMoreFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupPlayerChoice$18$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1570lambda$setupPlayerChoice$18$comstardimauimoreMoreFragment(View view) {
        PlayerManager.showPlayerSelectionDialogWithReset(requireContext(), new PlayerManager.PlayerSelectionCallback() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda6
            @Override // com.stardima.utils.PlayerManager.PlayerSelectionCallback
            public final void onPlayerSelected(String str) {
                m1569lambda$setupPlayerChoice$17$comstardimauimoreMoreFragment(str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupPlayerChoice$17$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1569lambda$setupPlayerChoice$17$comstardimauimoreMoreFragment(String str) {
        if (str != null) {
            PlayerManager.setAsDefault(requireContext(), str);
        }
        updateCurrentPlayerUI();
        Toast.makeText(requireContext(), "تم تحديث الإعدادات بنجاح", 0).show();
    }

    private void updateCurrentPlayerUI() {
        String string = requireContext().getSharedPreferences("player_prefs", 0).getString("default_player_pkg", null);
        if (string == null) {
            this.binding.tvCurrentPlayer.setText("تلقائي (سؤال دائماً)");
        } else if (PlayerManager.PLAYER_LITE.equals(string)) {
            this.binding.tvCurrentPlayer.setText("Playvoro (الأساسي)");
        } else if (PlayerManager.PLAYER_PRO.equals(string)) {
            this.binding.tvCurrentPlayer.setText("WiPlayer Pro (المتقدم)");
        }
    }

    private void observeSubscriptionState() {
        this.authViewModel.getIsSubscribed().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1556xc58718e3((Boolean) obj);
            }
        });
        this.authViewModel.getStatusSubscribed().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1557x2c5fd8a4((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeSubscriptionState$20$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1556xc58718e3(final Boolean bool) {
        if (this.binding == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.binding.profileLevelProgress.setIndicatorColor(Color.parseColor("#FFD700"));
            this.binding.profileLevelProgress.setTrackColor(Color.parseColor("#33FFD700"));
            this.binding.tvUserLevel.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFD700")));
            this.binding.tvUserLevel.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            this.binding.icPremiumBadge.setVisibility(0);
            this.binding.nameTextView.setTextColor(Color.parseColor("#FFD700"));
        } else {
            this.binding.profileLevelProgress.setIndicatorColor(Color.parseColor("#3B82F6"));
            this.binding.profileLevelProgress.setTrackColor(Color.parseColor("#22FFFFFF"));
            this.binding.tvUserLevel.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
            this.binding.tvUserLevel.setTextColor(-1);
            this.binding.icPremiumBadge.setVisibility(8);
            this.binding.nameTextView.setTextColor(-1);
        }
        this.binding.accountsub.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1555xeee69e4d(bool, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeSubscriptionState$19$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1555xeee69e4d(Boolean bool, View view) {
        Log.d("AccountClick", "Account clicked. isSubscribed = " + bool);
        try {
            if (bool.booleanValue()) {
                Log.d("AccountClick", "Starting ManageSubscriptionActivity");
                startActivity(new Intent(requireActivity(), (Class<?>) ManageSubscriptionActivity.class));
            } else {
                Log.d("AccountClick", "Starting SubscriptionActivity");
                startActivity(new Intent(requireActivity(), (Class<?>) SubscriptionActivity.class));
            }
        } catch (Exception e) {
            Log.e("AccountClick", "Failed to start activity", e);
        }
    }

    /* JADX INFO: renamed from: lambda$observeSubscriptionState$21$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1557x2c5fd8a4(String str) {
        String str2;
        if (this.binding == null || str == null) {
            return;
        }
        String lowerCase = str.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "active":
                str2 = "مشترك";
                break;
            case "free":
                str2 = "مجاني";
                break;
            case "waiting":
                str2 = "في الانتظار";
                break;
            default:
                str2 = str;
                break;
        }
        this.binding.subscripstatutte.setText(str2);
        if (str.equalsIgnoreCase("active")) {
            this.binding.subscripstatutte.setTextColor(Color.parseColor("#FFD700"));
        } else {
            this.binding.subscripstatutte.setTextColor(Color.parseColor("#A0A0A0"));
        }
    }

    private void observeAuthState() {
        this.authViewModel.getAuthState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1554lambda$observeAuthState$22$comstardimauimoreMoreFragment((AuthViewModel.AuthviewState) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeAuthState$22$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1554lambda$observeAuthState$22$comstardimauimoreMoreFragment(AuthViewModel.AuthviewState authviewState) {
        if (this.binding == null) {
            return;
        }
        boolean z = authviewState != null && authviewState.isAuthenticated;
        this.binding.loginshow.setVisibility(z ? 8 : 0);
        this.binding.logoutButton.setVisibility(z ? 0 : 8);
        this.binding.accountsub.setVisibility(z ? 0 : 8);
        this.binding.btnEditProfile.setVisibility(z ? 0 : 8);
        this.binding.usernameHandleText.setVisibility(z ? 0 : 8);
        this.binding.gamistat.setVisibility(z ? 0 : 8);
        this.binding.profileLevelProgress.setVisibility(z ? 0 : 8);
        this.binding.nameTextView.setVisibility(z ? 0 : 8);
        this.binding.tvUserLevel.setVisibility(z ? 0 : 8);
        this.binding.statsContainer.setVisibility(z ? 0 : 8);
        this.binding.rvBadges.setVisibility(z ? 0 : 8);
        this.binding.userInfoLayout.setVisibility(z ? 0 : 8);
        this.binding.roomsDivider.setVisibility(z ? 0 : 8);
        this.binding.btnOpenBuycoin.setVisibility(z ? 0 : 8);
        this.binding.btnOpenShop.setVisibility(z ? 0 : 8);
        this.binding.btnOpenQuests.setVisibility(z ? 0 : 8);
        if (z && SplashScreen.isUserSubscribed(requireContext())) {
            this.binding.btnMyRooms.setVisibility(0);
            loadUserRoomsCount();
        }
        this.binding.nameTextView.setVisibility(z ? 0 : 8);
        if (z) {
            this.binding.nameTextView.setText(authviewState.displayName != null ? authviewState.displayName : "مستخدم");
            this.binding.nameTextSmall.setText(authviewState.displayName != null ? authviewState.displayName : "مستخدم");
            this.binding.usernameHandleText.setText(authviewState.username != null ? "@" + authviewState.username : "@user");
            Glide.with(this).load(authviewState.avatar).placeholder(com.stardima.R.color.shimmer_background).into(this.binding.profimg);
            Glide.with(this).load(authviewState.avatar).placeholder(com.stardima.R.color.shimmer_background).into(this.binding.profimgSmall);
            observeUserStats();
            return;
        }
        this.binding.profimg.setImageResource(com.stardima.R.drawable.profile);
        this.binding.profimgSmall.setImageResource(com.stardima.R.drawable.profile);
    }

    private void loadUserRoomsCount() {
        WatchPartyManager.getInstance(requireContext()).getMyRooms(new Callback<WatchPartyResponses.RoomsListResponse>() { // from class: com.stardima.ui.more.MoreFragment.3
            @Override // retrofit2.Callback
            public void onResponse(Call<WatchPartyResponses.RoomsListResponse> call, Response<WatchPartyResponses.RoomsListResponse> response) {
                if (MoreFragment.this.binding == null || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                List<WatchPartyResponses.CreateResponse.RoomData> list = response.body().data;
                MoreFragment.this.binding.tvRoomsCount.setText(String.valueOf(list != null ? list.size() : 0));
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<WatchPartyResponses.RoomsListResponse> call, Throwable t) {
                Log.e("derrr", t.toString());
                if (MoreFragment.this.binding != null) {
                    MoreFragment.this.binding.tvRoomsCount.setText("0");
                }
            }
        });
    }

    private void showLogoutConfirmationDialog() {
        new IOSDialog.Builder(requireContext()).setTitle("تسجيل الخروج").setMessage("هل أنت متأكد أنك تريد تسجيل الخروج؟").setPositiveButton("نعم", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1573xc611bcba(dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.MoreFragment$$ExternalSyntheticLambda16
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showLogoutConfirmationDialog$23$com-stardima-ui-more-MoreFragment, reason: not valid java name */
    /* synthetic */ void m1573xc611bcba(DialogInterface dialogInterface, int i) {
        this.authViewModel.logout();
        dialogInterface.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        renderLocalGamificationStats();
        AuthViewModel authViewModel = this.authViewModel;
        if (authViewModel != null) {
            authViewModel.forceRefreshAll();
        }
    }

    private String getPref(String key, String defaultValue) {
        return getContext() == null ? defaultValue : SecureSettingsManager.getInstance(requireContext()).getString(key, defaultValue);
    }

    private void openUrlInBrowser(String url) {
        try {
            try {
                CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                builder.setShowTitle(true);
                builder.setUrlBarHidingEnabled(true);
                builder.build().launchUrl(requireContext(), Uri.parse(url));
            } catch (ActivityNotFoundException unused) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            }
        } catch (ActivityNotFoundException unused2) {
            Toast.makeText(getContext(), "لا يوجد متصفح مثبت.", 1).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }
}

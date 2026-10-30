package com.stardima.managers;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import com.stardima.R;
import com.stardima.repository.GamificationRepository;
import com.stardima.response.UserStatsResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class GamificationManager {
    private static final String PREF_BADGE_COUNT = "user_badge_count";
    private static final String PREF_COINS = "user_coins";
    private static final String PREF_COMMENTS = "comments_count";
    private static final String PREF_LIBRARY = "library_count";
    private static final String PREF_STREAK = "user_streak";
    private static final String PREF_WATCHING = "watching_count";
    private static GamificationManager instance;
    private final Context context;
    private GamificationEventListener eventListener;
    private final GamificationRepository repository;
    private final SecureSettingsManager secureSettings;

    public interface GamificationEventListener {
        void onBadgeUnlocked(UserStatsResponse.BadgeItem badge);

        void onCoinsEarned(int amount);

        void onStreakIncreased(int newCount);
    }

    public interface StatsCallback {
        void onError(String message);

        void onStatsUpdated(UserStatsResponse stats);
    }

    public void setEventListener(GamificationEventListener listener) {
        this.eventListener = listener;
    }

    private GamificationManager(Context context) {
        this.context = context.getApplicationContext();
        this.repository = new GamificationRepository(context);
        this.secureSettings = SecureSettingsManager.getInstance(context);
    }

    public static synchronized GamificationManager getInstance(Context context) {
        if (instance == null) {
            instance = new GamificationManager(context);
        }
        return instance;
    }

    public void refreshStats(String token, final StatsCallback callback) {
        this.repository.getUserStats(token).enqueue(new Callback<UserStatsResponse>() { // from class: com.stardima.managers.GamificationManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<UserStatsResponse> call, Response<UserStatsResponse> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    return;
                }
                GamificationManager.this.handleLogic(response.body());
                StatsCallback statsCallback = callback;
                if (statsCallback != null) {
                    statsCallback.onStatsUpdated(response.body());
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<UserStatsResponse> call, Throwable t) {
                StatsCallback statsCallback = callback;
                if (statsCallback != null) {
                    statsCallback.onError(t.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleLogic(final UserStatsResponse stats) {
        int i = this.secureSettings.getInt(PREF_COINS, 0);
        int i2 = this.secureSettings.getInt(PREF_STREAK, 0);
        int i3 = this.secureSettings.getInt(PREF_BADGE_COUNT, 0);
        if (stats.coins > i) {
            final int i4 = stats.coins - i;
            if (this.eventListener != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.managers.GamificationManager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1093lambda$handleLogic$0$comstardimamanagersGamificationManager(i4);
                    }
                });
            }
            playRewardSound();
        }
        if (stats.badges != null && stats.badges.size() > i3) {
            final UserStatsResponse.BadgeItem badgeItem = stats.badges.get(stats.badges.size() - 1);
            if (this.eventListener != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.managers.GamificationManager$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1094lambda$handleLogic$1$comstardimamanagersGamificationManager(badgeItem);
                    }
                });
            }
        }
        if (stats.streak.count > i2 && this.eventListener != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.managers.GamificationManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    m1095lambda$handleLogic$2$comstardimamanagersGamificationManager(stats);
                }
            });
        }
        this.secureSettings.putInt(PREF_COINS, stats.coins);
        this.secureSettings.putInt(PREF_STREAK, stats.streak.count);
        this.secureSettings.putInt(PREF_BADGE_COUNT, stats.badges != null ? stats.badges.size() : 0);
        this.secureSettings.putInt(PREF_COMMENTS, stats.commentsCount);
        this.secureSettings.putInt(PREF_LIBRARY, stats.libraryCount);
        this.secureSettings.putInt(PREF_WATCHING, stats.watchingCount);
    }

    /* JADX INFO: renamed from: lambda$handleLogic$0$com-stardima-managers-GamificationManager, reason: not valid java name */
    /* synthetic */ void m1093lambda$handleLogic$0$comstardimamanagersGamificationManager(int i) {
        this.eventListener.onCoinsEarned(i);
    }

    /* JADX INFO: renamed from: lambda$handleLogic$1$com-stardima-managers-GamificationManager, reason: not valid java name */
    /* synthetic */ void m1094lambda$handleLogic$1$comstardimamanagersGamificationManager(UserStatsResponse.BadgeItem badgeItem) {
        this.eventListener.onBadgeUnlocked(badgeItem);
    }

    /* JADX INFO: renamed from: lambda$handleLogic$2$com-stardima-managers-GamificationManager, reason: not valid java name */
    /* synthetic */ void m1095lambda$handleLogic$2$comstardimamanagersGamificationManager(UserStatsResponse userStatsResponse) {
        this.eventListener.onStreakIncreased(userStatsResponse.streak.count);
    }

    private void playRewardSound() {
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.context, R.raw.coin_sound);
            if (mediaPlayerCreate != null) {
                mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.stardima.managers.GamificationManager$$ExternalSyntheticLambda0
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        mediaPlayer.release();
                    }
                });
                mediaPlayerCreate.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getLocalCoins() {
        return this.secureSettings.getInt(PREF_COINS, 0);
    }

    public int getLocalStreak() {
        return this.secureSettings.getInt(PREF_STREAK, 0);
    }
}

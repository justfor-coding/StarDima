package com.stardima.managers;

import android.content.Context;
import com.stardima.models.QuestItem;
import com.stardima.repository.QuestRepository;
import com.stardima.response.ClaimRewardResponse;
import com.stardima.response.QuestListResponse;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class QuestManager {
    private static QuestManager instance;
    private final Context context;
    private final QuestRepository repository;

    public interface QuestCallback {
        void onError(String message);

        void onQuestsLoaded(List<QuestItem> quests);

        void onRewardClaimed(int progressId, int coinsEarned);
    }

    private QuestManager(Context context) {
        this.context = context.getApplicationContext();
        this.repository = new QuestRepository(context);
    }

    public static synchronized QuestManager getInstance(Context context) {
        if (instance == null) {
            instance = new QuestManager(context);
        }
        return instance;
    }

    public void loadQuests(String token, final QuestCallback callback) {
        this.repository.getDailyQuests(token).enqueue(new Callback<QuestListResponse>() { // from class: com.stardima.managers.QuestManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<QuestListResponse> call, Response<QuestListResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    QuestCallback questCallback = callback;
                    if (questCallback != null) {
                        questCallback.onQuestsLoaded(response.body().quests);
                        return;
                    }
                    return;
                }
                QuestCallback questCallback2 = callback;
                if (questCallback2 != null) {
                    questCallback2.onError("Failed to load quests");
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<QuestListResponse> call, Throwable t) {
                QuestCallback questCallback = callback;
                if (questCallback != null) {
                    questCallback.onError(t.getMessage());
                }
            }
        });
    }

    public void claimReward(final String token, final QuestItem quest, final QuestCallback callback) {
        this.repository.claimReward(token, quest.progressId).enqueue(new Callback<ClaimRewardResponse>() { // from class: com.stardima.managers.QuestManager.2
            @Override // retrofit2.Callback
            public void onResponse(Call<ClaimRewardResponse> call, Response<ClaimRewardResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().success) {
                    ClaimRewardResponse claimRewardResponseBody = response.body();
                    QuestCallback questCallback = callback;
                    if (questCallback != null) {
                        questCallback.onRewardClaimed(quest.progressId, claimRewardResponseBody.newCoins);
                    }
                    GamificationManager.getInstance(QuestManager.this.context).refreshStats(token, null);
                    return;
                }
                QuestCallback questCallback2 = callback;
                if (questCallback2 != null) {
                    questCallback2.onError("Already claimed or invalid");
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ClaimRewardResponse> call, Throwable t) {
                QuestCallback questCallback = callback;
                if (questCallback != null) {
                    questCallback.onError(t.getMessage());
                }
            }
        });
    }
}

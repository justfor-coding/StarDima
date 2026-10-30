package com.stardima.ui.details.Episodes;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.stardima.models.Episode;
import com.stardima.response.ServerResponse;
import com.stardima.ui.details.ContentViewModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SeasonBatchLoader {
    private final ExecutorService executor = Executors.newFixedThreadPool(4);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ContentViewModel viewModel;

    public interface BatchLoadCallback {
        void onComplete(List<Episode> episodesWithServers);

        void onError(String error);

        void onProgress(int loaded, int total);
    }

    public SeasonBatchLoader(ContentViewModel viewModel) {
        this.viewModel = viewModel;
    }

    public void loadServersForEpisodes(final List<Episode> episodes, final BatchLoadCallback callback) {
        this.executor.execute(new Runnable() { // from class: com.stardima.ui.details.Episodes.SeasonBatchLoader$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                m1301xcb1af585(episodes, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadServersForEpisodes$2$com-stardima-ui-details-Episodes-SeasonBatchLoader, reason: not valid java name */
    /* synthetic */ void m1301xcb1af585(List list, final BatchLoadCallback batchLoadCallback) {
        final ArrayList arrayList = new ArrayList();
        final int size = list.size();
        int[] iArr = {0};
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Episode episode = (Episode) it.next();
            try {
                Response<ServerResponse> responseExecute = this.viewModel.getServerCall(episode.getId()).execute();
                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                    episode.setServers(responseExecute.body().getServers());
                } else {
                    Log.e("BatchLoader", "Failed for ep: " + episode.getId() + " Code: " + responseExecute.code());
                }
            } catch (IOException e) {
                Log.e("BatchLoader", "Network error for ep: " + episode.getId(), e);
            }
            arrayList.add(episode);
            synchronized (iArr) {
                final int i = iArr[0] + 1;
                iArr[0] = i;
                this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.SeasonBatchLoader$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        batchLoadCallback.onProgress(i, size);
                    }
                });
            }
        }
        this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.SeasonBatchLoader$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                batchLoadCallback.onComplete(arrayList);
            }
        });
    }

    public void shutdown() {
        this.executor.shutdown();
    }
}

package com.stardima.network;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.util.Locale;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class TmdbRatingManager {
    private static final String API_KEY = "";
    private final OkHttpClient client = new OkHttpClient();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public interface TmdbCallback {
        void onError(String message);

        void onSuccess(double rating, int voteCount);
    }

    public void getRating(String type, String tmdbId, TmdbCallback callback) {
        if (tmdbId == null || tmdbId.isEmpty() || tmdbId.equals("0")) {
            callback.onError("Invalid ID");
        } else {
            this.client.newCall(new Request.Builder().url("https://api.themoviedb.org/3/" + ("series".equalsIgnoreCase(type) ? "tv" : "movie") + "/" + tmdbId + "?api_key=7ee6665aca1f0ec30abb779045e867cd&language=ar").build()).enqueue(new AnonymousClass1(callback));
        }
    }

    /* JADX INFO: renamed from: com.stardima.network.TmdbRatingManager$1, reason: invalid class name */
    class AnonymousClass1 implements Callback {
        final /* synthetic */ TmdbCallback val$callback;

        AnonymousClass1(final TmdbCallback val$callback) {
            this.val$callback = val$callback;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, final IOException e) {
            Handler handler = TmdbRatingManager.this.mainHandler;
            final TmdbCallback tmdbCallback = this.val$callback;
            handler.post(new Runnable() { // from class: com.stardima.network.TmdbRatingManager$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    tmdbCallback.onError(e.getMessage());
                }
            });
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, final Response response) throws IOException {
            try {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONObject jSONObject = new JSONObject(response.body().string());
                        final double dOptDouble = jSONObject.optDouble("vote_average", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        final int iOptInt = jSONObject.optInt("vote_count", 0);
                        Handler handler = TmdbRatingManager.this.mainHandler;
                        final TmdbCallback tmdbCallback = this.val$callback;
                        handler.post(new Runnable() { // from class: com.stardima.network.TmdbRatingManager$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                tmdbCallback.onSuccess(dOptDouble, iOptInt);
                            }
                        });
                    } else {
                        Handler handler2 = TmdbRatingManager.this.mainHandler;
                        final TmdbCallback tmdbCallback2 = this.val$callback;
                        handler2.post(new Runnable() { // from class: com.stardima.network.TmdbRatingManager$1$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                tmdbCallback2.onError("Server error: " + response.code());
                            }
                        });
                    }
                    if (response != null) {
                        response.close();
                    }
                } catch (Throwable th) {
                    if (response != null) {
                        try {
                            response.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                Handler handler3 = TmdbRatingManager.this.mainHandler;
                final TmdbCallback tmdbCallback3 = this.val$callback;
                handler3.post(new Runnable() { // from class: com.stardima.network.TmdbRatingManager$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        tmdbCallback3.onError(e.getMessage());
                    }
                });
            }
        }
    }

    public static String formatVotes(int count) {
        if (count < 1000) {
            return String.valueOf(count);
        }
        double d = count;
        int iLog = (int) (Math.log(d) / Math.log(1000.0d));
        return String.format(Locale.US, "%.1f%c", Double.valueOf(d / Math.pow(1000.0d, iLog)), Character.valueOf("kMGTPE".charAt(iLog - 1)));
    }
}

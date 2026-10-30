package com.stardima.managers;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.repository.WatchPartyRepository;
import com.stardima.response.WatchPartyResponses;
import java.util.List;
import retrofit2.Callback;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyManager {
    private static WatchPartyManager instance;
    private final Context context;
    private final WatchPartyRepository repository;

    private WatchPartyManager(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.repository = new WatchPartyRepository((ApiService) ApiClient.getRetrofit(applicationContext).create(ApiService.class));
    }

    public static synchronized WatchPartyManager getInstance(Context context) {
        if (instance == null) {
            instance = new WatchPartyManager(context);
        }
        return instance;
    }

    public String getUserToken() {
        return SecureSettingsManager.getInstance(this.context).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    public String getUserID() {
        return String.valueOf(SecureSettingsManager.getInstance(this.context).getInt(FirebaseAuthManager.USER_ID, 0));
    }

    public WatchPartyRepository getRepository() {
        return this.repository;
    }

    public void search(String query, Callback<WatchPartyResponses.UserSearchResponse> callback) {
        String userToken = getUserToken();
        if (userToken != null) {
            this.repository.searchUsers(userToken, query).enqueue(callback);
        }
    }

    public void join(String code, Callback<WatchPartyResponses.JoinResponse> callback) {
        String userToken = getUserToken();
        if (userToken != null) {
            this.repository.joinRoom(userToken, code).enqueue(callback);
        }
    }

    public void getMyRooms(Callback<WatchPartyResponses.RoomsListResponse> callback) {
        String userToken = getUserToken();
        if (userToken != null) {
            this.repository.getMyRooms(userToken).enqueue(callback);
        }
    }

    public void inviteMembers(String roomCode, String title, int videoId, List<Long> userIds, Callback<WatchPartyResponses.BaseResponse> callback) {
        String userToken = getUserToken();
        if (userToken != null) {
            this.repository.inviteMore(userToken, roomCode, title, videoId, userIds).enqueue(callback);
        }
    }

    public void leaveRoom(int partyId, Callback<Void> callback) {
        String userToken = getUserToken();
        if (userToken != null) {
            this.repository.leaveRoom(userToken, partyId).enqueue(callback);
        }
    }

    public void destroyRoom(int partyId, Callback<Void> callback) {
        String userToken = getUserToken();
        if (userToken != null) {
            this.repository.destroyRoom(userToken, partyId).enqueue(callback);
        }
    }
}

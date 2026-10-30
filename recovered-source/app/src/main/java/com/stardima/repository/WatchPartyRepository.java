package com.stardima.repository;

import com.stardima.network.ApiService;
import com.stardima.request.WatchPartyCreateRequest;
import com.stardima.request.WatchPartyInviteRequest;
import com.stardima.response.WatchPartyResponses;
import java.util.List;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyRepository {
    private final ApiService apiService;

    public WatchPartyRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public Call<WatchPartyResponses.UserSearchResponse> searchUsers(String token, String query) {
        return this.apiService.searchUsersToInvite("Bearer " + token, query);
    }

    public Call<WatchPartyResponses.CreateResponse> createRoom(String token, WatchPartyCreateRequest request) {
        return this.apiService.createWatchParty("Bearer " + token, request);
    }

    public Call<WatchPartyResponses.JoinResponse> joinRoom(String token, String code) {
        return this.apiService.joinWatchParty("Bearer " + token, code);
    }

    public Call<WatchPartyResponses.BaseResponse> inviteMore(String token, String roomCode, String title, int videoId, List<Long> userIds) {
        return this.apiService.inviteMoreUsers("Bearer " + token, new WatchPartyInviteRequest(roomCode, title, videoId, userIds));
    }

    public Call<WatchPartyResponses.RoomsListResponse> getMyRooms(String token) {
        return this.apiService.getMyRooms("Bearer " + token);
    }

    public Call<Void> leaveRoom(String token, int partyId) {
        return this.apiService.leaveWatchParty("Bearer " + token, partyId);
    }

    public Call<Void> destroyRoom(String token, int partyId) {
        return this.apiService.destroyWatchParty("Bearer " + token, partyId);
    }
}

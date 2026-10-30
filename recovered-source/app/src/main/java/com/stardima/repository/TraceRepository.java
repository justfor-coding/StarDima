package com.stardima.repository;

import com.stardima.network.ApiService;
import com.stardima.request.TraceRequest;
import com.stardima.response.TraceResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class TraceRepository {
    private ApiService apiService;

    public TraceRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public void sendTrace(String token, TraceRequest request) {
        this.apiService.trackActivity(token, request).enqueue(new Callback<TraceResponse>() { // from class: com.stardima.repository.TraceRepository.1
            @Override // retrofit2.Callback
            public void onFailure(Call<TraceResponse> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<TraceResponse> call, Response<TraceResponse> response) {
            }
        });
    }
}

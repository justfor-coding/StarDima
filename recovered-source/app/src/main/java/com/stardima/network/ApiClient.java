package com.stardima.network;

import android.content.Context;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
public class ApiClient {
    private static ApiService one2AuthService;
    private static Retrofit retrofit;

    public static Retrofit getRetrofit(Context context) {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder().baseUrl("https://placeholder.com/").client(new OkHttpClient.Builder().addInterceptor(new BaseUrlInterceptor(context.getApplicationContext())).addInterceptor(new NetworkInterceptor()).build()).addConverterFactory(GsonConverterFactory.create()).build();
        }
        return retrofit;
    }

    public static ApiService getOne2AuthRetrofit() {
        if (one2AuthService == null) {
            one2AuthService = (ApiService) new Retrofit.Builder().baseUrl("https://v2.one2auth.com/").addConverterFactory(GsonConverterFactory.create()).client(new OkHttpClient()).build().create(ApiService.class);
        }
        return one2AuthService;
    }
}

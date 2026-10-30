package com.stardima.network;

import com.google.android.gms.actions.SearchIntents;
import com.stardima.models.Plan;
import com.stardima.models.RedeemOptionsResponse;
import com.stardima.models.ReviewStats;
import com.stardima.models.SubscriptionStatus;
import com.stardima.models.User;
import com.stardima.request.CoinPurchaseRequest;
import com.stardima.request.CommentRequest;
import com.stardima.request.GoogleLoginRequest;
import com.stardima.request.LoginRequest;
import com.stardima.request.One2AuthLoginRequest;
import com.stardima.request.ReadNotificationRequest;
import com.stardima.request.RegisterRequest;
import com.stardima.request.ReportRequest;
import com.stardima.request.ReviewRequest;
import com.stardima.request.TraceRequest;
import com.stardima.request.UpdateRequest;
import com.stardima.request.VoteRequest;
import com.stardima.request.WatchPartyCreateRequest;
import com.stardima.request.WatchPartyInviteRequest;
import com.stardima.request.WatchProgressRequest;
import com.stardima.request.WriteReviewRequest;
import com.stardima.response.ClaimRewardResponse;
import com.stardima.response.CoinPackageResponse;
import com.stardima.response.CoinPurchaseResponse;
import com.stardima.response.CoinVerifyResponse;
import com.stardima.response.CommentListResponse;
import com.stardima.response.CommentResponse;
import com.stardima.response.ContinueVIDEOResponse;
import com.stardima.response.ContinueWatchingResponse;
import com.stardima.response.DownloadLimitResponse;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.HomeResponse;
import com.stardima.response.LibraryResponse;
import com.stardima.response.LoginResponse;
import com.stardima.response.NotificationResponse;
import com.stardima.response.OAuthResponse;
import com.stardima.response.PreparePaymentResponse;
import com.stardima.response.QuestListResponse;
import com.stardima.response.RedeemResponse;
import com.stardima.response.RegisterResponse;
import com.stardima.response.ReviewListResponse;
import com.stardima.response.SearchByOptionResponse;
import com.stardima.response.SearchResponses;
import com.stardima.response.SeasonServersResponse;
import com.stardima.response.ServerResponse;
import com.stardima.response.ServerVIPResponse;
import com.stardima.response.SyncResponse;
import com.stardima.response.ToggleResponse;
import com.stardima.response.TraceResponse;
import com.stardima.response.UpdateResponse;
import com.stardima.response.UserLibraryCheckResponse;
import com.stardima.response.UserStatsResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.response.VoteResponse;
import com.stardima.response.WatchPartyResponses;
import com.stardima.response.recommendationsResponse;
import java.util.List;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
public interface ApiService {
    @POST("api/comments")
    Call<CommentResponse> addComment(@Header("Authorization") String token, @Body CommentRequest commentRequest);

    @POST("/api/reviews")
    Call<ResponseBody> addReview(@Header("Authorization") String token, @Body WriteReviewRequest request);

    @POST("/api/subscriptions/cancel")
    Call<ResponseBody> cancelSubscription(@Header("Authorization") String token);

    @POST("api/content-rating/vote")
    Call<VoteResponse> castVote(@Header("Authorization") String token, @Body VoteRequest request);

    @FormUrlEncoded
    @POST("/api/subscriptions/check-download")
    Call<DownloadLimitResponse> checkDownloadLimit(@Header("Authorization") String token, @Field("episode_id") int episodeId, @Field("video_id") int video_id);

    @GET("api/library/check")
    Call<UserLibraryCheckResponse> checkLibrary(@Header("Authorization") String token, @Query("video_id") String videoId);

    @GET("api/library/recommendations/check")
    Call<recommendationsResponse> checkRecommendation(@Header("Authorization") String token, @Query("video_id") String video_id);

    @GET
    Call<ResponseBody> checkSubscription(@Url String url, @Header("Authorization") String authHeader);

    @FormUrlEncoded
    @POST("/api/quests/claim")
    Call<ClaimRewardResponse> claimQuestReward(@Header("Authorization") String token, @Field("progress_id") int progressId);

    @FormUrlEncoded
    @POST("/api/subscriptions")
    Call<ResponseBody> createSubscription(@Field("plan_id") int planId, @Field("payment_method_id") int paymentMethodId, @Field("transaction_id") String transactionId, @Header("Authorization") String token);

    @POST("/api/watch-parties/create")
    Call<WatchPartyResponses.CreateResponse> createWatchParty(@Header("Authorization") String token, @Body WatchPartyCreateRequest request);

    @POST("api/watchlater/all")
    Call<Void> deleteAllContinueWatching(@Header("Authorization") String token);

    @FormUrlEncoded
    @POST("/api/cloud-downloads/delete")
    Call<ResponseBody> deleteCloudDownload(@Header("Authorization") String token, @Field("video_id") int videoId, @Field("episode_id") Integer episodeId);

    @DELETE("api/comments/{id}")
    Call<Void> deleteComment(@Header("Authorization") String token, @Path("id") int commentId);

    @DELETE("api/watchlater/{id}")
    Call<Void> deleteCountinuwatching(@Header("Authorization") String token, @Path("id") int itemId);

    @DELETE("api/library/{id}")
    Call<Void> deleteLibraryItem(@Header("Authorization") String token, @Path("id") int itemId);

    @DELETE("/api/reviews/{id}")
    Call<Void> deleteReview(@Header("Authorization") String token, @Path("id") int reviewId);

    @DELETE("/api/watch-parties/room/{id}")
    Call<Void> destroyWatchParty(@Header("Authorization") String token, @Path("id") int partyId);

    @FormUrlEncoded
    @POST("api/v1/mobile/token")
    Call<OAuthResponse> exchangeToken(@Field("grant_type") String grantType, @Field("client_id") String clientId, @Field("client_secret") String clientSecret, @Field("redirect_uri") String redirectUri, @Field("code") String code);

    @GET
    Call<ResponseBody> fetchServerInfo(@Url String url);

    @GET("/api/seasons/{id}/servers")
    Call<SeasonServersResponse> getAllSeasonServers(@Path("id") int seasonId);

    @GET("/api/cloud-downloads")
    Call<ResponseBody> getCloudDownloads(@Header("Authorization") String token);

    @Headers({"Accept: application/json"})
    @GET("/api/billing/coins/packages")
    Call<CoinPackageResponse> getCoinPackages(@Header("Authorization") String stardimaToken);

    @GET("api/comments/video/{videoId}")
    Call<CommentListResponse> getCommentsByVideo(@Header("Authorization") String token, @Path("videoId") int videoId, @Query("page") int page, @Query("per_page") int perPage, @Query("sort") String sort);

    @GET("/api/watchlater")
    Call<ContinueWatchingResponse> getCountinuwatching(@Header("Authorization") String token, @Query("page") int page, @Query("per_page") int perPage);

    @GET("/api/watchlater/{videoId}")
    Call<ContinueVIDEOResponse> getCountinuwatchingByVideoID(@Header("Authorization") String token, @Path("videoId") int videoId);

    @GET("/api/quests")
    Call<QuestListResponse> getDailyQuests(@Header("Authorization") String token);

    @GET("/api/episodes/{id}/servers")
    Call<ServerResponse> getEpisodeServers(@Path("id") int episodeId);

    @GET("/api/episodes/{id}/serversvip")
    Call<ServerVIPResponse> getEpisodeServersVIP(@Path("id") int episodeId, @Header("Authorization") String token);

    @GET("/api/episodes")
    Call<SearchResponses> getEpisodes(@Query("page") int page, @Query("per_page") int perPage);

    @GET("/api/episodes/{seasonId}")
    Call<EpisodeResponse> getEpisodesForSeason(@Path("seasonId") int seasonId, @Query("page") int page, @Query("per_page") int perPage, @Query("q") String searchQuery);

    @GET("api/library")
    Call<LibraryResponse> getLibrary(@Header("Authorization") String token, @Query("page") int page);

    @GET("api/library/type/{type}")
    Call<LibraryResponse> getLibraryByType(@Header("Authorization") String token, @Path("type") String type, @Query("page") int page);

    @GET("/api/movies")
    Call<SearchResponses> getMovies(@Query("page") int page, @Query("per_page") int perPage);

    @GET("/api/watch-parties/myrooms")
    Call<WatchPartyResponses.RoomsListResponse> getMyRooms(@Header("Authorization") String token);

    @GET("api/notifications")
    Call<NotificationResponse> getNotifications(@Header("Authorization") String token, @Query("page") int page);

    @GET("/api/subscriptions/plans")
    Call<List<Plan>> getPlans(@Header("Authorization") String token);

    @GET("/api/gamification/redeem-options")
    Call<RedeemOptionsResponse> getRedeemOptions(@Header("Authorization") String token);

    @GET("/api/reviews/{videoId}")
    Call<ReviewListResponse> getReviews(@Header("Authorization") String token, @Path("videoId") int videoId, @Query("page") int page, @Query("sort") String sort);

    @GET("/api/series")
    Call<SearchResponses> getSeries(@Query("page") int page, @Query("per_page") int perPage);

    @GET("/api/subscriptions/status")
    Call<SubscriptionStatus> getSubscriptionStatus(@Header("Authorization") String token);

    @GET("/api/tabs")
    Call<HomeResponse> getTabs(@Query("all") boolean includeAll);

    @GET("api/notifications/count")
    Call<NotificationResponse> getUnreadCount(@Header("Authorization") String token);

    @GET("api/v1/mobile/me")
    Call<User> getUserProfile(@Header("Authorization") String token);

    @GET("/api/user/stats")
    Call<UserStatsResponse> getUserStats(@Header("Authorization") String token);

    @GET("/api/video/{id}")
    Call<VideoDetailResponse> getVideoDetails(@Path("id") int id, @Header("Authorization") String token);

    @GET("/api/video/{id}/rating-stats")
    Call<ReviewStats> getVideoRatingStats(@Path("id") int videoId);

    @POST("/api/google-login")
    Call<LoginResponse> googleLogin(@Body GoogleLoginRequest request);

    @POST("/api/watch-parties/invite-more")
    Call<WatchPartyResponses.BaseResponse> inviteMoreUsers(@Header("Authorization") String token, @Body WatchPartyInviteRequest request);

    @POST("/api/watch-parties/join/{code}")
    Call<WatchPartyResponses.JoinResponse> joinWatchParty(@Header("Authorization") String token, @Path("code") String code);

    @POST("/api/watch-parties/leave/{id}")
    Call<Void> leaveWatchParty(@Header("Authorization") String token, @Path("id") int partyId);

    @POST("/api/reviews/{id}/like")
    Call<ToggleResponse> likeReview(@Header("Authorization") String token, @Path("id") int reviewId);

    @POST("/api/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    @POST("/api/logout")
    Call<Void> logout(@Header("Authorization") String token);

    @POST("api/notifications/read")
    Call<Void> markAllRead(@Header("Authorization") String token);

    @POST("api/notifications/read")
    Call<Void> markOneRead(@Header("Authorization") String token, @Body ReadNotificationRequest request);

    @POST("api/one2authLogin")
    Call<LoginResponse> one2authBackendLogin(@Body One2AuthLoginRequest request);

    @FormUrlEncoded
    @POST("/api/subscriptions/prepare")
    Call<PreparePaymentResponse> preparePayment(@Field("plan_id") int planId, @Header("Authorization") String token);

    @Headers({"Accept: application/json"})
    @POST("api/v1/mobile/billing/coins/purchase")
    Call<CoinPurchaseResponse> purchaseCoins(@Header("Authorization") String one2AuthToken, @Body CoinPurchaseRequest request);

    @FormUrlEncoded
    @POST("/api/gamification/redeem")
    Call<RedeemResponse> redeemCoins(@Header("Authorization") String token, @Field("option") String optionKey);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/subscriptions/redeem-vip")
    Call<RedeemResponse> redeemVipWithCoins(@Header("Authorization") String stardimaToken, @Field("option") String optionKey);

    @POST("/api/register")
    Call<RegisterResponse> registerUser(@Body RegisterRequest request);

    @POST("api/comments/{commentId}/report")
    Call<ToggleResponse> reportComment(@Header("Authorization") String token, @Path("commentId") int commentId, @Body ReportRequest reportRequest);

    @POST("api/v1/mobile/logout")
    Call<Void> revokeToken(@Header("Authorization") String token);

    @FormUrlEncoded
    @POST("/api/cloud-downloads")
    Call<ResponseBody> saveCloudDownload(@Header("Authorization") String token, @Field("video_id") int videoId, @Field("episode_id") Integer episodeId);

    @GET("/api/searchByOption")
    Call<SearchByOptionResponse> searchByOption(@Query("type") String type, @Query(SearchIntents.EXTRA_QUERY) String query, @Query("options") String options, @Query("per_page") Integer perPage, @Query("page") Integer page, @Query("subscription_user") Boolean subscriptionUser);

    @GET("/api/watch-parties/search-users")
    Call<WatchPartyResponses.UserSearchResponse> searchUsersToInvite(@Header("Authorization") String token, @Query(SearchIntents.EXTRA_QUERY) String query);

    @GET("/api/search")
    Call<SearchResponses> searchVideos(@Query("categories[]") List<String> categories, @Query(SearchIntents.EXTRA_QUERY) String query, @Query("language") String language, @Query("media") String media, @Query("status") String status, @Query("premium") String premium, @Query("per_page") Integer perPage, @Query("page") Integer page, @Query("gener") String gener, @Query("sort") String sort, @Query("year") String year);

    @POST("/api/video/rate")
    Call<ResponseBody> submitReview(@Header("Authorization") String token, @Body ReviewRequest request);

    @Headers({"Accept: application/json"})
    @POST("api/v1/mobile/billing/subscribe")
    Call<ResponseBody> subscribeToPlan(@Header("Authorization") String one2AuthToken, @Body RequestBody requestBody);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/billing/coins/verify-sync")
    Call<ResponseBody> syncCoinsWithStardima(@Header("Authorization") String stardimaToken, @Field("order_id") String orderId, @Field("package_id") int packageId, @Field("one2auth_token") String one2authToken);

    @POST("api/watchlater/sync")
    Call<SyncResponse> syncWatchProgress(@Header("Authorization") String token, @Body List<WatchProgressRequest> progressList);

    @POST("api/library/toggle/{type}")
    Call<ToggleResponse> toggleLibrary(@Header("Authorization") String token, @Path("type") String type, @Query("video_id") String videoId);

    @POST("api/comments/{commentId}/toggle-like")
    Call<ToggleResponse> toggleLikeComment(@Header("Authorization") String token, @Path("commentId") int commentId);

    @GET("api/library/recommendations/toggle")
    Call<ToggleResponse> toggletawsia(@Header("Authorization") String token, @Query("video_id") String videoId);

    @POST("/api/trace/activity")
    Call<TraceResponse> trackActivity(@Header("Authorization") String token, @Body TraceRequest request);

    @PUT("api/comments/{commentId}")
    Call<CommentResponse> updateComment(@Header("Authorization") String token, @Path("commentId") int commentId, @Body CommentRequest commentRequest);

    @POST("/api/user/update")
    Call<UpdateResponse> updateUser(@Header("Authorization") String token, @Body UpdateRequest request);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/mobile/billing/coins/verify")
    Call<CoinVerifyResponse> verifyCoinPayment(@Header("Authorization") String one2AuthToken, @Field("order_id") String orderId);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/verify-mobile-payment")
    Call<ResponseBody> verifyMobilePayment(@Header("Authorization") String stardimaToken, @Field("subscription_id") String subscriptionId, @Field("plan_id") int planId, @Field("one2auth_token") String one2authToken);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/mobile/billing/verify")
    Call<ResponseBody> verifySubscription(@Header("Authorization") String one2AuthToken, @Field("subscription_id") String subscriptionId);
}

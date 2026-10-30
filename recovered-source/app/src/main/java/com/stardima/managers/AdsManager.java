package com.stardima.managers;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.stardima.extractor.model.VideoQuality;
import com.startapp.sdk.adsbase.Ad;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.adlisteners.AdEventListener;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class AdsManager {
    private static final boolean TEST_MODE = false;
    private static final String UNITY_AD_UNIT_ID = "Interstitial_Android";
    private static final String UNITY_GAME_ID = "5999300";
    private static AdsManager instance;
    private StartAppAd mStartAppAd;
    private boolean isUnityLoaded = false;
    private boolean isAdLoading = false;

    private AdsManager() {
    }

    public static synchronized AdsManager getInstance() {
        if (instance == null) {
            instance = new AdsManager();
        }
        return instance;
    }

    public void init(Context context) {
        UnityAds.initialize(context, UNITY_GAME_ID, false, new IUnityAdsInitializationListener() { // from class: com.stardima.managers.AdsManager.1
            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationComplete() {
                Log.d("AdsManager", "Unity Ads Initialized Successfully");
                AdsManager.this.loadUnityAds();
            }

            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError error, String message) {
                Log.e("AdsManager", "Unity Ads Init Failed: " + message);
            }
        });
    }

    public void loadInterstitial(Context context) {
        loadUnityAds();
    }

    private void loadStartIo(Context context) {
        if (this.mStartAppAd == null) {
            this.mStartAppAd = new StartAppAd(context);
        }
        if (this.mStartAppAd.isReady() || this.isAdLoading) {
            return;
        }
        this.isAdLoading = true;
        this.mStartAppAd.loadAd(new AdEventListener() { // from class: com.stardima.managers.AdsManager.2
            @Override // com.startapp.sdk.adsbase.adlisteners.AdEventListener
            public void onReceiveAd(Ad ad) {
                AdsManager.this.isAdLoading = false;
                Log.d("AdsManager", "Start.io Ad Loaded");
            }

            @Override // com.startapp.sdk.adsbase.adlisteners.AdEventListener
            public void onFailedToReceiveAd(Ad ad) {
                AdsManager.this.isAdLoading = false;
                Log.e("AdsManager", "Start.io Failed: " + (ad != null ? ad.getErrorMessage() : VideoQuality.UNKNOWN));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadUnityAds() {
        if (!UnityAds.isInitialized() || this.isUnityLoaded) {
            return;
        }
        UnityAds.load(UNITY_AD_UNIT_ID, new IUnityAdsLoadListener() { // from class: com.stardima.managers.AdsManager.3
            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public void onUnityAdsAdLoaded(String placementId) {
                AdsManager.this.isUnityLoaded = true;
                Log.d("AdsManager", "Unity Ad Loaded");
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
                AdsManager.this.isUnityLoaded = false;
                Log.e("AdsManager", "Unity Ad Failed: " + message);
            }
        });
    }

    public void showInterstitial(Activity activity, Runnable onAdClosedAction) {
        if (this.isUnityLoaded) {
            showUnityAd(activity, onAdClosedAction);
            return;
        }
        Log.d("AdsManager", "No Ads Ready, proceeding...");
        loadInterstitial(activity);
        if (onAdClosedAction != null) {
            onAdClosedAction.run();
        }
    }

    private void showUnityAd(final Activity activity, final Runnable onAdClosedAction) {
        Log.d("AdsManager", "Showing Unity Ad");
        UnityAds.show(activity, UNITY_AD_UNIT_ID, new IUnityAdsShowListener() { // from class: com.stardima.managers.AdsManager.4
            @Override // com.unity3d.ads.IUnityAdsShowListener
            public void onUnityAdsShowClick(String placementId) {
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                Log.e("AdsManager", "Unity Show Failed: " + message);
                AdsManager.this.isUnityLoaded = false;
                AdsManager.this.loadInterstitial(activity);
                Runnable runnable = onAdClosedAction;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public void onUnityAdsShowStart(String placementId) {
                AdsManager.this.isUnityLoaded = false;
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                AdsManager.this.loadInterstitial(activity);
                Runnable runnable = onAdClosedAction;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
    }
}

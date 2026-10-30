package com.stardima.extractor;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.callback.ExtractorCallback;
import com.stardima.extractor.callback.ExtractorListener;
import com.stardima.extractor.engine.ExtractorEngine;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Earnvids.EarnvidsFactory;
import com.stardima.extractor.server.ServerFactory;
import com.stardima.extractor.server.darkibox.darkiboxFactory;
import com.stardima.extractor.server.doodstream.DoodstreamFactory;
import com.stardima.extractor.server.firestream.FirestreamFactory;
import com.stardima.extractor.server.forafile.ForafileFactory;
import com.stardima.extractor.server.goodstream.GoodstreamFactory;
import com.stardima.extractor.server.googledrive.GoogleDriveFactory;
import com.stardima.extractor.server.krakenfiles.KrakenfilesFactory;
import com.stardima.extractor.server.lulustream.LulustreamFactory;
import com.stardima.extractor.server.megatuk.MegatukFactory;
import com.stardima.extractor.server.mixdrop.MixdropFactory;
import com.stardima.extractor.server.mp4upload.Mp4UploadFactory;
import com.stardima.extractor.server.odysee.OdyseeFactory;
import com.stardima.extractor.server.savefiles.SavefilesFactory;
import com.stardima.extractor.server.streamhg.StreamhgFactory;
import com.stardima.extractor.server.theytube.TheyTubeFactory;
import com.stardima.extractor.server.uqload.UqloadFactory;
import com.stardima.extractor.server.vedia.VideaFactory;
import com.stardima.extractor.server.vidguard.VidGuardFactory;
import com.stardima.extractor.server.vidtube.VidTubeFactory;
import com.stardima.extractor.server.vk.VKFactory;
import com.stardima.utils.ErrorMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class LinkExtractor {
    private static final String TAG = "LinkExtractor";
    private static LinkExtractor instance;
    private final Context context;
    private ExtractorEngine engine;
    private boolean isInitialized = false;
    private Map<String, String> defaultHeaders = new HashMap();
    private int timeoutMs = 10000;
    private final Executor executor = Executors.newSingleThreadExecutor();

    private LinkExtractor(Context context) {
        this.context = context.getApplicationContext();
        initializeEngine();
    }

    public static LinkExtractor getInstance(Context context) {
        if (instance == null) {
            synchronized (LinkExtractor.class) {
                if (instance == null) {
                    instance = new LinkExtractor(context);
                }
            }
        }
        return instance;
    }

    private void initializeEngine() {
        this.executor.execute(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                m1043lambda$initializeEngine$0$comstardimaextractorLinkExtractor();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initializeEngine$0$com-stardima-extractor-LinkExtractor, reason: not valid java name */
    /* synthetic */ void m1043lambda$initializeEngine$0$comstardimaextractorLinkExtractor() {
        try {
            this.defaultHeaders.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new UqloadFactory(this.context));
            arrayList.add(new MixdropFactory(this.context));
            arrayList.add(new GoodstreamFactory(this.context));
            arrayList.add(new darkiboxFactory(this.context));
            arrayList.add(new VideaFactory(this.context));
            arrayList.add(new StreamhgFactory(this.context));
            arrayList.add(new ForafileFactory(this.context));
            arrayList.add(new VidGuardFactory(this.context));
            arrayList.add(new DoodstreamFactory(this.context));
            arrayList.add(new LulustreamFactory(this.context));
            arrayList.add(new Mp4UploadFactory(this.context));
            arrayList.add(new VidTubeFactory(this.context));
            arrayList.add(new MegatukFactory(this.context));
            arrayList.add(new OdyseeFactory(this.context));
            arrayList.add(new VKFactory(this.context));
            arrayList.add(new GoogleDriveFactory(this.context));
            arrayList.add(new TheyTubeFactory(this.context));
            arrayList.add(new KrakenfilesFactory(this.context));
            arrayList.add(new FirestreamFactory(this.context));
            arrayList.add(new SavefilesFactory(this.context));
            arrayList.add(new EarnvidsFactory(this.context));
            this.engine = new ExtractorEngine.Builder().setServerFactories(arrayList).setDefaultHeaders(this.defaultHeaders).setTimeout(this.timeoutMs).build();
            this.isInitialized = true;
            Log.d(TAG, "Extractor engine initialized successfully");
        } catch (Exception e) {
            Log.e(TAG, "Failed to initialize extractor engine", e);
        }
    }

    public void extractLinks(final String url, final ExtractorListener listener) {
        if (!this.isInitialized) {
            listener.onError(ErrorMapper.getFriendlyError("Extractor not initialized yet"));
        } else {
            listener.onLoading();
            this.executor.execute(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    m1040lambda$extractLinks$3$comstardimaextractorLinkExtractor(url, listener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$extractLinks$3$com-stardima-extractor-LinkExtractor, reason: not valid java name */
    /* synthetic */ void m1040lambda$extractLinks$3$comstardimaextractorLinkExtractor(String str, final ExtractorListener extractorListener) {
        try {
            final List<ExtractorLink> listExtract = this.engine.extract(str);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    LinkExtractor.lambda$extractLinks$1(listExtract, extractorListener);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Error extracting links", e);
            final String friendlyError = ErrorMapper.getFriendlyError(e);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    LinkExtractor.lambda$extractLinks$2(extractorListener, friendlyError);
                }
            });
        }
    }

    static /* synthetic */ void lambda$extractLinks$1(List list, ExtractorListener extractorListener) {
        if (list != null && !list.isEmpty()) {
            extractorListener.onSuccess(list);
        } else {
            extractorListener.onError(ErrorMapper.getFriendlyError("No video links found"));
        }
    }

    static /* synthetic */ void lambda$extractLinks$2(ExtractorListener extractorListener, String str) {
        if (extractorListener != null) {
            try {
                extractorListener.onError(str);
            } catch (Exception e) {
                Log.w(TAG, "Failed to report error to UI (Activity likely destroyed): " + e.getMessage());
            }
        }
    }

    public void extractLinks(final String url, final ExtractorCallback callback) {
        if (!this.isInitialized) {
            callback.onError(ErrorMapper.getFriendlyError("Extractor not initialized yet"));
        } else {
            callback.onLoading();
            this.executor.execute(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    m1041lambda$extractLinks$6$comstardimaextractorLinkExtractor(url, callback);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$extractLinks$6$com-stardima-extractor-LinkExtractor, reason: not valid java name */
    /* synthetic */ void m1041lambda$extractLinks$6$comstardimaextractorLinkExtractor(String str, final ExtractorCallback extractorCallback) {
        try {
            final List<ExtractorLink> listExtract = this.engine.extract(str);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LinkExtractor.lambda$extractLinks$4(listExtract, extractorCallback);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Error extracting links", e);
            final String friendlyError = ErrorMapper.getFriendlyError(e);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    LinkExtractor.lambda$extractLinks$5(extractorCallback, friendlyError);
                }
            });
        }
    }

    static /* synthetic */ void lambda$extractLinks$4(List list, ExtractorCallback extractorCallback) {
        if (list != null && !list.isEmpty()) {
            extractorCallback.onSuccess(list);
        } else {
            extractorCallback.onError(ErrorMapper.getFriendlyError("No video links found (Empty)"));
        }
    }

    static /* synthetic */ void lambda$extractLinks$5(ExtractorCallback extractorCallback, String str) {
        try {
            extractorCallback.onError(str);
        } catch (Exception e) {
            Log.e(TAG, "Error updating UI", e);
        }
    }

    public void extractLinksFromMultiple(final List<String> urls, final ExtractorListener<List<List<ExtractorLink>>> listener) {
        if (!this.isInitialized) {
            listener.onError("Extractor not initialized yet");
        } else {
            listener.onLoading();
            this.executor.execute(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    m1042xda41be4b(urls, listener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$extractLinksFromMultiple$9$com-stardima-extractor-LinkExtractor, reason: not valid java name */
    /* synthetic */ void m1042xda41be4b(List list, final ExtractorListener extractorListener) {
        try {
            final ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    List<ExtractorLink> listExtract = this.engine.extract(str);
                    if (listExtract != null) {
                        arrayList.add(listExtract);
                    } else {
                        arrayList.add(new ArrayList());
                    }
                } catch (Exception e) {
                    Log.e(TAG, "Failed to extract individual batch URL: " + str, e);
                    arrayList.add(new ArrayList());
                }
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    extractorListener.onSuccess(arrayList);
                }
            });
        } catch (Exception e2) {
            Log.e(TAG, "Error during batch extraction execution", e2);
            final String message = e2.getMessage();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    extractorListener.onError(message);
                }
            });
        }
    }

    public void isUrlSupported(final String url, final ExtractorListener<Boolean> listener) {
        if (!this.isInitialized) {
            listener.onError("Extractor not initialized yet");
        } else {
            this.executor.execute(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    m1044lambda$isUrlSupported$11$comstardimaextractorLinkExtractor(url, listener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$isUrlSupported$11$com-stardima-extractor-LinkExtractor, reason: not valid java name */
    /* synthetic */ void m1044lambda$isUrlSupported$11$comstardimaextractorLinkExtractor(String str, final ExtractorListener extractorListener) {
        final boolean zIsUrlSupported = this.engine.isUrlSupported(str);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stardima.extractor.LinkExtractor$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                extractorListener.onSuccess(Boolean.valueOf(zIsUrlSupported));
            }
        });
    }

    public void setDefaultHeaders(Map<String, String> headers) {
        HashMap map = new HashMap(headers);
        this.defaultHeaders = map;
        ExtractorEngine extractorEngine = this.engine;
        if (extractorEngine != null) {
            extractorEngine.setDefaultHeaders(map);
        }
    }

    public void setTimeout(int timeoutMs) {
        this.timeoutMs = timeoutMs;
        ExtractorEngine extractorEngine = this.engine;
        if (extractorEngine != null) {
            extractorEngine.setTimeout(timeoutMs);
        }
    }

    public void addServerFactory(ServerFactory factory) {
        ExtractorEngine extractorEngine = this.engine;
        if (extractorEngine != null) {
            extractorEngine.addServerFactory(factory);
        }
    }
}

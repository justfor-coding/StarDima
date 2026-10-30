package com.stardima.extractor.server.vidtube;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import com.stardima.extractor.util.PatternHelper;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class VidTubeFactory implements ServerFactory {
    private final Context context;

    public VidTubeFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        Pattern pattern = PatternHelper.getPattern(this.context, PatternHelper.KEY_VIDTUBE);
        if (url.contains("vidtube.one") || url.contains("vidtube.pro") || url.contains("vidtube.cam")) {
            return true;
        }
        return pattern.matcher(url).find();
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new VidTubeServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "VidTube";
    }
}

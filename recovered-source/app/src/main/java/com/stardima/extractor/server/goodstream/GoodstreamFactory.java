package com.stardima.extractor.server.goodstream;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import com.stardima.extractor.util.PatternHelper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class GoodstreamFactory implements ServerFactory {
    private final Context context;

    public GoodstreamFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return PatternHelper.getPattern(this.context, PatternHelper.KEY_GOODSTREAM).matcher(url).find();
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new GoodstreamServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "Goodstream";
    }
}

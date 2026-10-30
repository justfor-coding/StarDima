package com.stardima.extractor.server.Earnvids;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import com.stardima.extractor.util.PatternHelper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class EarnvidsFactory implements ServerFactory {
    private final Context context;

    public EarnvidsFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return PatternHelper.getPattern(this.context, PatternHelper.KEY_EARNVIDS).matcher(url).find();
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new EarnvidsServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "Earnvids";
    }
}

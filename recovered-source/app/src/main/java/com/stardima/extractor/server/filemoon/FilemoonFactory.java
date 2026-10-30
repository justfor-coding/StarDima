package com.stardima.extractor.server.filemoon;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class FilemoonFactory implements ServerFactory {
    private final Context context;

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return false;
    }

    public FilemoonFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new FilemoonServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "Filemoon";
    }
}

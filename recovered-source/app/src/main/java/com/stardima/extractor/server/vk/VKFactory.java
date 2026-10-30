package com.stardima.extractor.server.vk;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class VKFactory implements ServerFactory {
    private final Context context;

    public VKFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return url.contains("vk.com") || url.contains("vk.ru");
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new VKServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "VK";
    }
}

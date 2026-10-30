package com.stardima.extractor.server;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface ServerFactory {
    Server createServer(String url, Map<String, String> headers, int timeoutMs);

    String getName();

    boolean isSupported(String url);
}

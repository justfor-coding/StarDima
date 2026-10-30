package com.stardima.extractor.server;

import com.stardima.extractor.model.ExtractorLink;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Server {
    protected Map<String, String> headers;
    protected int timeoutMs;
    protected String url;

    public abstract List<ExtractorLink> extract() throws Exception;

    public Server(String url, Map<String, String> headers, int timeoutMs) {
        this.url = url;
        this.headers = headers;
        this.timeoutMs = timeoutMs;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public void setTimeoutMs(int timeoutMs) {
        this.timeoutMs = timeoutMs;
    }
}

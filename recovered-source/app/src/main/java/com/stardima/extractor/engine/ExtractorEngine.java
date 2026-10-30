package com.stardima.extractor.engine;

import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.ServerFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ExtractorEngine {
    private Map<String, String> defaultHeaders;
    private List<ServerFactory> serverFactories;
    private int timeoutMs;

    private ExtractorEngine(List<ServerFactory> serverFactories, Map<String, String> defaultHeaders, int timeoutMs) {
        this.serverFactories = serverFactories;
        this.defaultHeaders = defaultHeaders;
        this.timeoutMs = timeoutMs;
    }

    public List<ExtractorLink> extract(String url) throws Exception {
        for (ServerFactory serverFactory : this.serverFactories) {
            if (serverFactory.isSupported(url)) {
                return serverFactory.createServer(url, this.defaultHeaders, this.timeoutMs).extract();
            }
        }
        throw new Exception("No server found for URL: " + url);
    }

    public List<ExtractorLink> extractFromMultiple(List<String> urls) throws Exception {
        Iterator<String> it = urls.iterator();
        while (it.hasNext()) {
            try {
                List<ExtractorLink> listExtract = extract(it.next());
                if (listExtract != null && !listExtract.isEmpty()) {
                    return listExtract;
                }
            } catch (Exception unused) {
            }
        }
        throw new Exception("No valid server found for any of the URLs");
    }

    public boolean isUrlSupported(String url) {
        Iterator<ServerFactory> it = this.serverFactories.iterator();
        while (it.hasNext()) {
            if (it.next().isSupported(url)) {
                return true;
            }
        }
        return false;
    }

    public void setDefaultHeaders(Map<String, String> headers) {
        this.defaultHeaders = new HashMap(headers);
    }

    public void setTimeout(int timeoutMs) {
        this.timeoutMs = timeoutMs;
    }

    public void addServerFactory(ServerFactory factory) {
        this.serverFactories.add(factory);
    }

    public static class Builder {
        private List<ServerFactory> serverFactories = new ArrayList();
        private Map<String, String> defaultHeaders = new HashMap();
        private int timeoutMs = 10000;

        public Builder setServerFactories(List<ServerFactory> factories) {
            this.serverFactories = new ArrayList(factories);
            return this;
        }

        public Builder addServerFactory(ServerFactory factory) {
            this.serverFactories.add(factory);
            return this;
        }

        public Builder setDefaultHeaders(Map<String, String> headers) {
            this.defaultHeaders = new HashMap(headers);
            return this;
        }

        public Builder setTimeout(int timeoutMs) {
            this.timeoutMs = timeoutMs;
            return this;
        }

        public ExtractorEngine build() {
            return new ExtractorEngine(this.serverFactories, this.defaultHeaders, this.timeoutMs);
        }
    }
}

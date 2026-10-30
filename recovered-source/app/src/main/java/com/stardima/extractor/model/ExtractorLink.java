package com.stardima.extractor.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ExtractorLink {
    private Map<String, String> headers;
    private String name;
    private String quality;
    private String source;
    private String url;

    public ExtractorLink(String source, String name, String url, String quality, Map<String, String> headers) {
        this.source = source;
        this.name = name;
        this.url = url;
        this.quality = quality;
        this.headers = headers != null ? new HashMap(headers) : new HashMap();
    }

    public String getSource() {
        return this.source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getQuality() {
        return this.quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers != null ? new HashMap(headers) : new HashMap();
    }

    public void addHeader(String key, String value) {
        this.headers.put(key, value);
    }

    public String toString() {
        return "ExtractorLink{source='" + this.source + "', name='" + this.name + "', url='" + this.url + "', quality='" + this.quality + "'}";
    }
}

package com.stardima.extractor.server.goodstream;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class GoodstreamServer extends Server {
    private static final String TAG = "GoodstreamServer";
    private static final Pattern MASTER_M3U8_PATTERN = Pattern.compile("file\\s*:\\s*[\"'](https?://[^\"']+/master\\.m3u8[^\"']*)[\"']", 2);
    private static final Pattern VARIANT_M3U8_PATTERN = Pattern.compile("(#EXT-X-STREAM-INF:[^\\r\\n]*)\\r?\\n(https?://[^\\s\"]+\\.m3u8[^\\s\\r\\n]*)", 2);
    private static final Pattern RESOLUTION_PATTERN = Pattern.compile("RESOLUTION=\\d+x(\\d+)", 2);
    private static final Pattern NAME_PATTERN = Pattern.compile("NAME=\"([^\"]+)\"", 2);

    public GoodstreamServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        String origin = getOrigin(url);
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.ORIGIN, origin);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36");
        this.headers.remove(HttpHeaders.COOKIE);
    }

    private static String getOrigin(String rawUrl) {
        try {
            URL url = new URL(rawUrl);
            int port = url.getPort();
            return url.getProtocol() + "://" + url.getHost() + ((port == -1 || port == url.getDefaultPort()) ? "" : ":" + port);
        } catch (MalformedURLException unused) {
            return rawUrl;
        }
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strGroup;
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Resolving redirects for embed URL: " + this.url);
        String finalUrl = getFinalUrl(this.url, this.headers, this.timeoutMs);
        Log.d(TAG, "Resolved Final embed URL: " + finalUrl);
        this.headers.put(HttpHeaders.REFERER, finalUrl);
        this.headers.put(HttpHeaders.ORIGIN, getOrigin(finalUrl));
        String str = HttpClient.get(finalUrl, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Empty response from Goodstream embed page.");
        }
        Matcher matcher = MASTER_M3U8_PATTERN.matcher(str);
        if (!matcher.find()) {
            throw new Exception("Master M3U8 URL not found in embed page.");
        }
        String strGroup2 = matcher.group(1);
        String origin = getOrigin(strGroup2);
        HashMap map = new HashMap();
        map.put(HttpHeaders.REFERER, finalUrl);
        map.put(HttpHeaders.ORIGIN, origin);
        map.put(HttpHeaders.USER_AGENT, this.headers.get(HttpHeaders.USER_AGENT));
        String str2 = HttpClient.get(strGroup2, map, this.timeoutMs);
        if (str2 == null || str2.isEmpty()) {
            throw new Exception("Empty response from master M3U8 URL.");
        }
        Matcher matcher2 = VARIANT_M3U8_PATTERN.matcher(str2);
        boolean z = false;
        while (matcher2.find()) {
            String strTrim = matcher2.group(1).trim();
            String strTrim2 = matcher2.group(2).trim();
            Matcher matcher3 = RESOLUTION_PATTERN.matcher(strTrim);
            if (matcher3.find()) {
                strGroup = matcher3.group(1) + "p";
            } else {
                Matcher matcher4 = NAME_PATTERN.matcher(strTrim);
                strGroup = matcher4.find() ? matcher4.group(1) : VideoQuality.AUTO;
            }
            if (strGroup.equals(VideoQuality.AUTO) || strGroup.equals("HLS")) {
                if (strTrim2.contains("_l/")) {
                    strGroup = VideoQuality.P360;
                } else if (strTrim2.contains("_n/")) {
                    strGroup = VideoQuality.P480;
                } else if (strTrim2.contains("_h/")) {
                    strGroup = VideoQuality.P720;
                } else if (strTrim2.contains("_x/")) {
                    strGroup = VideoQuality.P1080;
                }
            }
            arrayList.add(new ExtractorLink("Goodstream", "Goodstream", strTrim2, strGroup, new HashMap(map)));
            z = true;
        }
        if (!z) {
            Log.d(TAG, "No adaptive variant links parsed from master, falling back to master.m3u8 directly.");
            arrayList.add(new ExtractorLink("Goodstream", "Goodstream", strGroup2, VideoQuality.AUTO, new HashMap(map)));
        }
        return arrayList;
    }

    private static String getFinalUrl(String urlString, Map<String, String> headers, int timeoutMs) {
        String headerField;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(urlString).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(timeoutMs);
            httpURLConnection.setReadTimeout(timeoutMs);
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 300 && responseCode <= 308 && (headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION)) != null) {
                if (!headerField.startsWith(ProxyConfig.MATCH_HTTP)) {
                    URL url = new URL(urlString);
                    headerField = url.getProtocol() + "://" + url.getHost() + headerField;
                }
                httpURLConnection.disconnect();
                return getFinalUrl(headerField, headers, timeoutMs);
            }
            httpURLConnection.disconnect();
            return urlString;
        } catch (Exception unused) {
        }
    }
}

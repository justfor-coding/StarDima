package com.stardima.extractor.server.lulustream;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class LulustreamServer extends Server {
    private static final String TAG = "Lulustream";
    private static final Pattern MASTER_URL_PATTERN = Pattern.compile("(https?://[^\\s\"']+\\.m3u8(?:\\?[^\\s\"']*)?)", 2);
    private static final Pattern EXT_X_STREAM_INF = Pattern.compile("#EXT-X-STREAM-INF:(?:.*?)RESOLUTION=(\\d+x\\d+)(?:.*?)*\\r?\\n(.*?\\.m3u8[^\\r\\n]*)", 2);

    public LulustreamServer(String url, Map<String, String> headers, int timeoutMs) {
        super(normalizeLulustreamURL(url), headers, timeoutMs);
        this.headers.put(HttpHeaders.REFERER, this.url);
        this.headers.put(HttpHeaders.ORIGIN, getOrigin(this.url));
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    }

    public static String normalizeLulustreamURL(String inputURL) {
        Matcher matcher = Pattern.compile("(?:e/|embed-|embed/)?([a-zA-Z0-9]{12})").matcher(inputURL);
        if (!matcher.find()) {
            return inputURL;
        }
        String strGroup = matcher.group(1);
        try {
            String host = new URL(inputURL).getHost();
            if (host == null || host.isEmpty()) {
                host = "luluvdo.com";
            }
            return "https://" + host + "/e/" + strGroup;
        } catch (Exception unused) {
            return "https://luluvdo.com/e/" + strGroup;
        }
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Resolving redirects for URL: " + this.url);
        String finalUrl = getFinalUrl(this.url, this.headers, this.timeoutMs);
        Log.d(TAG, "Resolved Final landing URL: " + finalUrl);
        String origin = getOrigin(finalUrl);
        this.headers.put(HttpHeaders.REFERER, finalUrl);
        this.headers.put(HttpHeaders.ORIGIN, origin);
        String str = HttpClient.get(finalUrl, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Lulustream: Empty response from page.");
        }
        String strUnpackDeanEdwards = unpackDeanEdwards(str);
        if (strUnpackDeanEdwards != null && !strUnpackDeanEdwards.isEmpty()) {
            str = strUnpackDeanEdwards;
        }
        Matcher matcher = MASTER_URL_PATTERN.matcher(str);
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup == null) {
            throw new Exception("Lulustream: Could not find master playlist URL.");
        }
        Log.d(TAG, "Found Master URL: " + strGroup);
        HashMap map = new HashMap(this.headers);
        String str2 = HttpClient.get(strGroup, map, this.timeoutMs);
        if (str2 != null && str2.contains("#EXT-X-STREAM-INF")) {
            Matcher matcher2 = EXT_X_STREAM_INF.matcher(str2);
            boolean z = false;
            while (matcher2.find()) {
                HashMap map2 = map;
                map = map2;
                arrayList.add(new ExtractorLink(TAG, getQualityFromResolution(matcher2.group(1)), resolveUrl(strGroup, matcher2.group(2).trim()), "m3u8", map2));
                z = true;
            }
            if (!z) {
                arrayList.add(new ExtractorLink(TAG, VideoQuality.AUTO, strGroup, "m3u8", map));
            }
            return arrayList;
        }
        arrayList.add(new ExtractorLink(TAG, VideoQuality.AUTO, strGroup, "m3u8", map));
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
            return urlString;
        }
    }

    private static String unpackDeanEdwards(String html) {
        try {
            Matcher matcher = Pattern.compile("eval\\(function\\(p,a,c,k,e,[rd]\\)\\{.*return p;?\\}\\('(.*?)',\\s*(\\d+),\\s*(\\d+),\\s*'(.*?)'\\.split\\('\\|'\\)", 32).matcher(html);
            if (!matcher.find()) {
                return null;
            }
            String strGroup = matcher.group(1);
            int i = Integer.parseInt(matcher.group(2));
            int i2 = Integer.parseInt(matcher.group(3));
            String[] strArrSplit = matcher.group(4).split("\\|");
            String strReplace = strGroup.replace("\\'", "'").replace("\\\\", "\\");
            while (true) {
                int i3 = i2 - 1;
                if (i2 <= 0) {
                    return strReplace;
                }
                String str = strArrSplit[i3];
                if (str != null && !str.isEmpty()) {
                    strReplace = strReplace.replaceAll("\\b" + getBase62String(i3, i) + "\\b", Matcher.quoteReplacement(strArrSplit[i3]));
                }
                i2 = i3;
            }
        } catch (Exception e) {
            Log.e(TAG, "Unpacking failed: " + e.getMessage());
            return null;
        }
    }

    private static String getBase62String(int value, int base) {
        if (base <= 36) {
            return Integer.toString(value, base);
        }
        if (value == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (value > 0) {
            sb.insert(0, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(value % base));
            value /= base;
        }
        return sb.toString();
    }

    private String getOrigin(String urlString) {
        try {
            URL url = new URL(urlString);
            return url.getProtocol() + "://" + url.getHost();
        } catch (Exception unused) {
            return urlString;
        }
    }

    private String getQualityFromResolution(String resolution) {
        if (resolution == null) {
            return VideoQuality.UNKNOWN;
        }
        return resolution.contains("x") ? resolution.split("x")[1] + "p" : resolution;
    }

    private String resolveUrl(String baseUrl, String relativeUrl) {
        if (!relativeUrl.startsWith(ProxyConfig.MATCH_HTTP)) {
            try {
                if (relativeUrl.startsWith("/")) {
                    URL url = new URL(baseUrl);
                    return url.getProtocol() + "://" + url.getHost() + relativeUrl;
                }
                return baseUrl.substring(0, baseUrl.lastIndexOf("/") + 1) + relativeUrl;
            } catch (Exception unused) {
            }
        }
        return relativeUrl;
    }
}

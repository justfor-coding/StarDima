package com.stardima.extractor.server.streamhg;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class StreamhgServer extends Server {
    private static final String TAG = "StreamHG";
    private static final Pattern PACKED_JS_PATTERN = Pattern.compile("eval\\(function\\(p,a,c,k,e,d\\)\\{.*?\\.split\\('\\|'\\)\\)\\)", 34);
    private static final Pattern SOURCE_URL_PATTERN = Pattern.compile("(?:file|source|src)\\s*:\\s*[\"'](https?://[^\"']*?(?:master\\.txt|master\\.m3u8|\\.m3u8)[^\"']*?)[\"']", 2);
    private static final Pattern EXT_X_STREAM_INF = Pattern.compile("#EXT-X-STREAM-INF:(?:.*?)RESOLUTION=(\\d+x\\d+)[^\\r\\n]*\\r?\\n([^\\r\\n]+)", 2);

    public StreamhgServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strGroup;
        ArrayList arrayList = new ArrayList();
        try {
            if (this.url.contains("davioad.com") || this.url.contains("auvexiug.com") || this.url.contains("guxhag.com")) {
                String str = this.url;
                this.url = this.url.replaceAll("https?://(www\\.)?(davioad|auvexiug|guxhag)\\.com", "https://haxloppd.com");
                Log.d(TAG, "Swapped domain: " + str + " -> " + this.url);
            }
            this.headers.put(HttpHeaders.REFERER, this.url);
            Log.d(TAG, "Resolving redirects for StreamHG URL: " + this.url);
            String finalUrl = getFinalUrl(this.url, this.headers, this.timeoutMs);
            Log.d(TAG, "Resolved StreamHG Final URL: " + finalUrl);
            this.headers.put(HttpHeaders.REFERER, finalUrl);
            String str2 = HttpClient.get(finalUrl, this.headers, this.timeoutMs);
            if (str2 == null || str2.isEmpty()) {
                throw new Exception("StreamHG: Empty response from embed page.");
            }
            Matcher matcher = PACKED_JS_PATTERN.matcher(str2);
            boolean z = false;
            String strUnpackDeanEdwards = matcher.find() ? unpackDeanEdwards(matcher.group(0)) : str2;
            if (strUnpackDeanEdwards == null || strUnpackDeanEdwards.isEmpty()) {
                throw new Exception("StreamHG: Failed to unpack JavaScript or content is empty.");
            }
            Matcher matcher2 = SOURCE_URL_PATTERN.matcher(strUnpackDeanEdwards);
            if (matcher2.find()) {
                strGroup = matcher2.group(1);
            } else {
                Matcher matcher3 = Pattern.compile("[\"'](https?://[^\"']+\\.m3u8[^\"']*)[\"']").matcher(strUnpackDeanEdwards);
                if (matcher3.find()) {
                    strGroup = matcher3.group(1);
                } else {
                    Matcher matcher4 = Pattern.compile("[\"'](https?://[^\"']+/master\\.txt[^\"']*)[\"']").matcher(strUnpackDeanEdwards);
                    strGroup = matcher4.find() ? matcher4.group(1) : null;
                }
            }
            String str3 = strGroup;
            if (str3 == null) {
                if (!str2.contains("File was deleted") && !str2.contains("Not Found")) {
                    throw new Exception("StreamHG: Could not find video URL in JavaScript.");
                }
                throw new Exception("StreamHG: File deleted or not found.");
            }
            Log.d(TAG, "Found master URL: " + str3);
            HashMap map = new HashMap(this.headers);
            map.put(HttpHeaders.REFERER, finalUrl);
            String str4 = HttpClient.get(str3, map, this.timeoutMs);
            if (str4 == null || str4.isEmpty()) {
                throw new Exception("StreamHG: Empty response from master playlist.");
            }
            if (str4.contains("#EXT-X-STREAM-INF")) {
                Matcher matcher5 = EXT_X_STREAM_INF.matcher(str4);
                while (matcher5.find()) {
                    String strGroup2 = matcher5.group(1);
                    String strResolveUrl = resolveUrl(str3, matcher5.group(2).trim());
                    String qualityFromResolution = getQualityFromResolution(strGroup2);
                    HashMap map2 = map;
                    arrayList.add(new ExtractorLink(TAG, qualityFromResolution, strResolveUrl, qualityFromResolution, map2));
                    z = true;
                    map = map2;
                }
                HashMap map3 = map;
                if (!z) {
                    arrayList.add(new ExtractorLink(TAG, VideoQuality.AUTO, str3, VideoQuality.AUTO, map3));
                }
            } else {
                arrayList.add(new ExtractorLink(TAG, VideoQuality.AUTO, str3, VideoQuality.AUTO, map));
            }
            if (arrayList.isEmpty()) {
                throw new Exception("StreamHG: No video streams found.");
            }
            return arrayList;
        } catch (SocketTimeoutException e) {
            Log.e(TAG, "Timeout extracting StreamHG: " + e.getMessage());
            throw new Exception("Connection timed out while extracting StreamHG link.");
        } catch (IOException e2) {
            Log.e(TAG, "IO Error extracting StreamHG: " + e2.getMessage());
            throw new Exception("Network error: " + e2.getMessage());
        }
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

    private String getQualityFromResolution(String resolution) {
        if (resolution == null) {
            return VideoQuality.UNKNOWN;
        }
        if (resolution.contains("x")) {
            resolution = resolution.split("x")[1];
        }
        return resolution + "p";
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

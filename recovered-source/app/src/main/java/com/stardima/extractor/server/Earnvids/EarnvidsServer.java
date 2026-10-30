package com.stardima.extractor.server.Earnvids;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class EarnvidsServer extends Server {
    private static final String TAG = "EarnvidsServer";
    private static final Pattern PACKED_JS_PATTERN = Pattern.compile("eval\\(function\\(p,a,c,k,e,d\\)\\{.*?\\.split\\('\\|'\\)\\)\\)", 34);
    private static final Pattern MEDIA_URL_PATTERN = Pattern.compile("(?:file|source|src)\\s*:\\s*[\"'](https?://[^\"']*?\\.(?:m3u8|mp4|txt)[^\"']*?)[\"']", 2);
    private static final Pattern M3U8_VARIANT_PATTERN = Pattern.compile("#EXT-X-STREAM-INF:.*?RESOLUTION=(\\d+x\\d+).*?\\n(.*?)$", 10);

    public EarnvidsServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.ORIGIN, getOrigin(url));
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Fetching page: " + this.url);
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Earnvids: Empty response from page.");
        }
        Matcher matcher = PACKED_JS_PATTERN.matcher(str);
        boolean z = false;
        if (matcher.find()) {
            try {
                String strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matcher.group(0));
                if (strUnpackAndCombine != null && !strUnpackAndCombine.isEmpty()) {
                    str = strUnpackAndCombine;
                }
            } catch (Exception e) {
                Log.e(TAG, "Unpacker failed", e);
            }
        }
        Matcher matcher2 = MEDIA_URL_PATTERN.matcher(str);
        String strGroup = matcher2.find() ? matcher2.group(1) : null;
        if (strGroup == null) {
            Matcher matcher3 = Pattern.compile("[\"'](https?://[^\"']+/hls2/[^\"']+)[\"']").matcher(str);
            if (matcher3.find()) {
                strGroup = matcher3.group(1);
            }
        }
        String str2 = strGroup;
        if (str2 == null) {
            throw new Exception("Earnvids: Could not find master URL.");
        }
        Log.d(TAG, "Found Master URL: " + str2);
        if (str2.contains(".mp4") && !str2.contains(".m3u8")) {
            arrayList.add(new ExtractorLink("Earnvids", "Direct", str2, "Normal", this.headers));
            return arrayList;
        }
        HashMap map = new HashMap(this.headers);
        map.put(HttpHeaders.REFERER, "https://movearnpre.com/");
        map.put(HttpHeaders.ORIGIN, "https://movearnpre.com");
        String str3 = HttpClient.get(str2, map, this.timeoutMs);
        if (str3 != null && str3.contains("#EXT-X-STREAM-INF")) {
            Matcher matcher4 = M3U8_VARIANT_PATTERN.matcher(str3);
            while (matcher4.find()) {
                HashMap map2 = map;
                arrayList.add(new ExtractorLink("Earnvids", getQualityFromResolution(matcher4.group(1)), resolveUrl(str2, matcher4.group(2).trim()), "HLS", map2));
                z = true;
                map = map2;
            }
            HashMap map3 = map;
            if (!z) {
                arrayList.add(new ExtractorLink("Earnvids", VideoQuality.AUTO, str2, "HLS", map3));
            }
        } else {
            arrayList.add(new ExtractorLink("Earnvids", VideoQuality.AUTO, str2, "HLS", map));
        }
        return arrayList;
    }

    private String getQualityFromResolution(String resolution) {
        if (resolution == null) {
            return VideoQuality.UNKNOWN;
        }
        if (!resolution.contains("x")) {
            return resolution;
        }
        String[] strArrSplit = resolution.split("x");
        return strArrSplit.length > 1 ? strArrSplit[1] + "p" : resolution;
    }

    private String resolveUrl(String baseUrl, String relativeUrl) {
        if (!relativeUrl.startsWith(ProxyConfig.MATCH_HTTP)) {
            try {
                URL url = new URL(baseUrl);
                if (relativeUrl.startsWith("/")) {
                    return url.getProtocol() + "://" + url.getHost() + relativeUrl;
                }
                return baseUrl.substring(0, baseUrl.lastIndexOf("/") + 1) + relativeUrl;
            } catch (Exception unused) {
            }
        }
        return relativeUrl;
    }

    private String getOrigin(String urlString) {
        try {
            URL url = new URL(urlString);
            return url.getProtocol() + "://" + url.getHost();
        } catch (Exception unused) {
            return "https://movearnpre.com";
        }
    }
}

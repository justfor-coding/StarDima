package com.stardima.extractor.server.filemoon;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class FilemoonServer extends Server {
    private static final String TAG = "FilemoonServer";
    private static final Pattern PACKED_JS_PATTERN = Pattern.compile("eval\\(function\\(p,a,c,k,e,d\\)\\{.*?\\.split\\('\\|'\\)\\)\\)", 34);
    private static final Pattern IFRAME_PATTERN = Pattern.compile("<iframe\\s+[^>]*src=[\"'](https?://[^\"']+)[\"'][^>]*>", 2);
    private static final Pattern M3U8_URL_PATTERN = Pattern.compile("(https?://[^\\s\"']+\\.m3u8(?:\\?[^\\s\"']*)?)", 2);
    private static final Pattern EXT_X_STREAM_INF = Pattern.compile("#EXT-X-STREAM-INF:(?:.*?)RESOLUTION=(\\d+x\\d+)(?:.*?)?\\n(.*?\\.m3u8[^\\n]*)", 2);

    public FilemoonServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36");
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.ORIGIN, "https://filemoon.sx");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strUnpackAndCombine;
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Fetching page: " + this.url);
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Filemoon: Empty response.");
        }
        Matcher matcher = IFRAME_PATTERN.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            Log.d(TAG, "Found iframe, following: " + strGroup);
            str = HttpClient.get(strGroup, this.headers, this.timeoutMs);
            if (str == null || str.isEmpty()) {
                throw new Exception("Filemoon: Empty response from iframe.");
            }
        }
        Matcher matcher2 = PACKED_JS_PATTERN.matcher(str);
        if (matcher2.find()) {
            strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matcher2.group(0));
        } else {
            strUnpackAndCombine = null;
        }
        if (strUnpackAndCombine != null && !strUnpackAndCombine.isEmpty()) {
            str = strUnpackAndCombine;
        }
        Matcher matcher3 = M3U8_URL_PATTERN.matcher(str);
        String strGroup2 = matcher3.find() ? matcher3.group(1) : null;
        if (strGroup2 == null) {
            Matcher matcher4 = Pattern.compile("file\\s*:\\s*[\"']([^\"']+)[\"']").matcher(str);
            if (matcher4.find()) {
                strGroup2 = matcher4.group(1);
            }
        }
        String str2 = strGroup2;
        if (str2 == null) {
            throw new Exception("Filemoon: Could not find M3U8 URL in JavaScript.");
        }
        Log.d(TAG, "Found Master URL: " + str2);
        HashMap map = new HashMap(this.headers);
        map.put(HttpHeaders.REFERER, this.url);
        map.put(HttpHeaders.ORIGIN, "https://filemoon.sx");
        String str3 = HttpClient.get(str2, map, this.timeoutMs);
        if (str3 == null || str3.isEmpty()) {
            throw new Exception("Filemoon: Empty response from master playlist.");
        }
        if (str3.contains("#EXT-X-STREAM-INF")) {
            Matcher matcher5 = EXT_X_STREAM_INF.matcher(str3);
            while (matcher5.find()) {
                String strGroup3 = matcher5.group(1);
                String strTrim = matcher5.group(2).trim();
                if (!strTrim.startsWith(ProxyConfig.MATCH_HTTP)) {
                    strTrim = str2.substring(0, str2.lastIndexOf("/") + 1) + strTrim;
                }
                String str4 = strGroup3.split("x")[1] + "p";
                HashMap map2 = map;
                arrayList.add(new ExtractorLink("Filemoon", str4, strTrim, str4, map2));
                map = map2;
            }
        } else {
            arrayList.add(new ExtractorLink("Filemoon", VideoQuality.AUTO, str2, "m3u8", map));
        }
        if (arrayList.isEmpty()) {
            throw new Exception("Filemoon: No video streams found.");
        }
        return arrayList;
    }
}

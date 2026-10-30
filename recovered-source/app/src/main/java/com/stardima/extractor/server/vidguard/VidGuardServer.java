package com.stardima.extractor.server.vidguard;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class VidGuardServer extends Server {
    private static final String TAG = "VidGuardServer";
    private static final Pattern EVAL_SCRIPT_PATTERN = Pattern.compile("<script\\b[^>]*>((?:(?!</script>).)*?eval\\((?:(?!</script>).)*)</script>", 34);
    private static final Pattern STREAM_URL_PATTERN = Pattern.compile("(?:stream|file)\\s*:\\s*[\"']([^\"']+)[\"']", 2);
    private static final Pattern EXT_X_STREAM_INF = Pattern.compile("#EXT-X-STREAM-INF:(?:.*?)RESOLUTION=(\\d+x\\d+)(?:.*?)?\\n(.*?\\.m3u8[^\\n]*)", 2);
    private static final Pattern DIRECT_URL_PATTERN = Pattern.compile("(?:src|source|video)\\s*:\\s*[\"']((?!data:)[^\"']+\\.(?:m3u8|mp4|mpd)[^\"']*)[\"']", 2);

    public VidGuardServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.ACCEPT, "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        this.headers.put(HttpHeaders.ACCEPT_LANGUAGE, "en-US,en;q=0.5");
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.ORIGIN, getOrigin(url));
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strUnpackAndCombine;
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Fetching embed page: " + this.url);
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("VidGuard: Empty response from embed page.");
        }
        Matcher matcher = EVAL_SCRIPT_PATTERN.matcher(str);
        if (matcher.find()) {
            strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matcher.group(1));
        } else {
            strUnpackAndCombine = null;
        }
        if (strUnpackAndCombine == null || strUnpackAndCombine.isEmpty()) {
            Log.w(TAG, "No unpacked JS, using raw content. Raw length: " + str.length());
        } else {
            Log.d(TAG, "Unpacked JS length: " + strUnpackAndCombine.length());
            Log.d(TAG, "Unpacked JS preview: " + strUnpackAndCombine.substring(0, Math.min(500, strUnpackAndCombine.length())));
            str = strUnpackAndCombine;
        }
        Matcher matcher2 = STREAM_URL_PATTERN.matcher(str);
        String strGroup = matcher2.find() ? matcher2.group(1) : null;
        if (strGroup == null) {
            Matcher matcher3 = DIRECT_URL_PATTERN.matcher(str);
            if (matcher3.find()) {
                strGroup = matcher3.group(1);
                Log.d(TAG, "Found direct URL: " + strGroup);
            } else {
                throw new Exception("VidGuard: Could not find stream URL in JavaScript.");
            }
        }
        if (strGroup == null) {
            Log.e(TAG, "Could not find stream URL. Preview of unpacked JS: " + str.substring(0, Math.min(500, str.length())));
            throw new Exception("VidGuard: Could not find stream URL in JavaScript.");
        }
        Log.d(TAG, "Found Obfuscated URL: " + strGroup);
        String strDecodeSig = decodeSig(strGroup);
        Log.d(TAG, "Decoded Playable URL: " + strDecodeSig);
        HashMap map = new HashMap(this.headers);
        map.put(HttpHeaders.REFERER, this.url);
        String str2 = HttpClient.get(strDecodeSig, map, this.timeoutMs);
        if (str2 == null || str2.isEmpty()) {
            throw new Exception("VidGuard: Empty response from master playlist.");
        }
        if (str2.contains("#EXT-X-STREAM-INF")) {
            Matcher matcher4 = EXT_X_STREAM_INF.matcher(str2);
            while (matcher4.find()) {
                String strGroup2 = matcher4.group(1);
                String strResolveUrl = resolveUrl(strDecodeSig, matcher4.group(2).trim());
                String qualityFromResolution = getQualityFromResolution(strGroup2);
                HashMap map2 = map;
                arrayList.add(new ExtractorLink("VidGuard", qualityFromResolution, strResolveUrl, qualityFromResolution, map2));
                map = map2;
            }
        } else {
            arrayList.add(new ExtractorLink("VidGuard", VideoQuality.AUTO, strDecodeSig, "m3u8", map));
        }
        if (arrayList.isEmpty()) {
            throw new Exception("VidGuard: No video streams found.");
        }
        return arrayList;
    }

    private String decodeSig(String url) {
        try {
            Matcher matcher = Pattern.compile("sig=([^&]+)").matcher(url);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                StringBuilder sb = new StringBuilder();
                int i = 0;
                while (i < strGroup.length()) {
                    int i2 = i + 2;
                    sb.append((char) (Integer.parseInt(strGroup.substring(i, i2), 16) ^ 2));
                    i = i2;
                }
                String str = new String(Base64.getDecoder().decode(sb.toString()), StandardCharsets.UTF_8);
                if (str.length() > 5) {
                    char[] charArray = new StringBuilder(str.substring(0, str.length() - 5)).reverse().toString().toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3 += 2) {
                        int i4 = i3 + 1;
                        if (i4 < charArray.length) {
                            char c = charArray[i3];
                            charArray[i3] = charArray[i4];
                            charArray[i4] = c;
                        }
                    }
                    String str2 = new String(charArray);
                    if (str2.length() > 5) {
                        return url.replace(strGroup, str2.substring(0, str2.length() - 5));
                    }
                }
            }
            return url;
        } catch (Exception e) {
            Log.e(TAG, "Error decoding VidGuard sig: " + e.getMessage());
            return url;
        }
    }

    private String getOrigin(String rawUrl) {
        try {
            URL url = new URL(rawUrl);
            return url.getProtocol() + "://" + url.getHost();
        } catch (Exception unused) {
            return rawUrl;
        }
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

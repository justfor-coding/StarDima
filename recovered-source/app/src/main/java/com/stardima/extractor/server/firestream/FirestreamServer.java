package com.stardima.extractor.server.firestream;

import androidx.webkit.Profile;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class FirestreamServer extends Server {
    public FirestreamServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        String strNormalizeUrl = normalizeUrl(this.url);
        String host = getHost(strNormalizeUrl);
        HashMap map = new HashMap(this.headers);
        map.put(HttpHeaders.REFERER, "https://" + host + "/");
        map.put(HttpHeaders.ORIGIN, "https://" + host);
        String str = HttpClient.get(strNormalizeUrl, map, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Empty response from Firestream");
        }
        Matcher matcher = Pattern.compile("<script\\s+id=[\"']video-data[\"']\\s+type=[\"']application/json[\"']>(.*?)</script>", 32).matcher(str);
        if (!matcher.find()) {
            throw new Exception("Firestream: video-data script tag not found");
        }
        JSONObject jSONObject = new JSONObject(matcher.group(1)).getJSONObject("video");
        String strOptString = jSONObject.optString("encodingStatus");
        if (!"completed".equals(strOptString)) {
            throw new Exception("Firestream: video still encoding (status: " + strOptString + ", progress: " + jSONObject.optInt("encodingProgress", 0) + "%)");
        }
        String strOptString2 = jSONObject.optString("signedVideoUrl");
        if (strOptString2.isEmpty()) {
            strOptString2 = resolveViaTokenAPI(strNormalizeUrl, str, host);
        }
        String str2 = strOptString2;
        if (str2 == null || str2.isEmpty()) {
            throw new Exception("Firestream: no video URL found");
        }
        HashMap map2 = new HashMap();
        map2.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        map2.put(HttpHeaders.REFERER, "https://" + host + "/");
        map2.put(HttpHeaders.ORIGIN, "https://" + host);
        arrayList.add(new ExtractorLink("Firestream", "Firestream", str2, Profile.DEFAULT_PROFILE_NAME, map2));
        return arrayList;
    }

    private String resolveViaTokenAPI(String pageUrl, String html, String host) throws Exception {
        Matcher matcher = Pattern.compile("<script\\s+id=[\"']token-blob[\"']\\s+type=[\"']text/plain[\"']>(.*?)</script>", 32).matcher(html);
        if (!matcher.find()) {
            return null;
        }
        String strTrim = matcher.group(1).trim();
        Matcher matcher2 = Pattern.compile("/e/([a-zA-Z0-9_-]+)").matcher(pageUrl);
        if (!matcher2.find()) {
            return null;
        }
        String str = "https://" + host + "/api/videos/" + matcher2.group(1) + "/resolve";
        HashMap map = new HashMap();
        map.put(HttpHeaders.REFERER, pageUrl);
        map.put(HttpHeaders.ORIGIN, "https://" + host);
        map.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
        String strPostJson = HttpClient.postJson(str, new JSONObject().put("blob", strTrim).toString(), map, this.timeoutMs);
        if (strPostJson != null) {
            return new JSONObject(strPostJson).optString("signedVideoUrl");
        }
        return null;
    }

    private String normalizeUrl(String inputUrl) {
        Matcher matcher = Pattern.compile("/(?:e|v|d)/([a-zA-Z0-9_-]+)").matcher(inputUrl);
        if (!matcher.find()) {
            return !inputUrl.startsWith(ProxyConfig.MATCH_HTTP) ? "https://firestream.to/e/" + inputUrl.replace("/", "") : inputUrl;
        }
        String strGroup = matcher.group(1);
        String host = getHost(inputUrl);
        if (!host.isEmpty()) {
            return "https://" + host + "/e/" + strGroup;
        }
        return "https://firestream.to/e/" + strGroup;
    }

    private String getHost(String url) {
        try {
            return new URI(url).getHost();
        } catch (Exception unused) {
            return "firestream.to";
        }
    }
}

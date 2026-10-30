package com.stardima.extractor.server.savefiles;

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

/* JADX INFO: loaded from: classes3.dex */
public class SavefilesServer extends Server {
    public SavefilesServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        String strNormalizeUrl = normalizeUrl(this.url);
        String strExtractId = extractId(strNormalizeUrl);
        if (strExtractId == null || strExtractId.isEmpty()) {
            throw new Exception("Savefiles: failed to extract file code");
        }
        String host = getHost(strNormalizeUrl);
        HashMap map = new HashMap();
        map.put(HttpHeaders.REFERER, strNormalizeUrl);
        map.put(HttpHeaders.ORIGIN, "https://" + host);
        map.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        map.put("Content-Type", "application/x-www-form-urlencoded");
        String strPost = HttpClient.post("https://" + host + "/dl", map, "op=embed&file_code=" + strExtractId + "&auto=1&referer=" + strNormalizeUrl, this.timeoutMs);
        if (strPost == null || strPost.isEmpty()) {
            throw new Exception("Savefiles: empty response from player page");
        }
        Matcher matcher = Pattern.compile("sources:\\s*\\[\\s*\\{\\s*file:\\s*[\"']([^\"']+)[\"']").matcher(strPost);
        if (!matcher.find()) {
            throw new Exception("Savefiles: video source link not found");
        }
        String strGroup = matcher.group(1);
        HashMap map2 = new HashMap();
        map2.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        map2.put(HttpHeaders.REFERER, "https://" + host + "/");
        map2.put(HttpHeaders.ORIGIN, "https://" + host);
        arrayList.add(new ExtractorLink("Savefiles", "Savefiles", strGroup, Profile.DEFAULT_PROFILE_NAME, map2));
        return arrayList;
    }

    private String normalizeUrl(String inputUrl) {
        Matcher matcher = Pattern.compile("/(?:e|v|d)/([a-zA-Z0-9_-]+)").matcher(inputUrl);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            String host = getHost(inputUrl);
            if (!host.isEmpty()) {
                return "https://" + host + "/e/" + strGroup;
            }
            return "https://savefiles.com/e/" + strGroup;
        }
        if (inputUrl.startsWith(ProxyConfig.MATCH_HTTP)) {
            return inputUrl;
        }
        return inputUrl.startsWith("//") ? "https:" + inputUrl : "https://savefiles.com/e/" + inputUrl.replace("/", "");
    }

    private String extractId(String inputUrl) {
        Matcher matcher = Pattern.compile("/(?:e|v|d)/([a-zA-Z0-9_-]+)").matcher(inputUrl);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private String getHost(String url) {
        try {
            return new URI(url).getHost();
        } catch (Exception unused) {
            return "savefiles.com";
        }
    }
}

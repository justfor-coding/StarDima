package com.stardima.extractor.server.uqload;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class UqloadServer extends Server {
    private static final String TAG = "UqloadServer";

    public UqloadServer(String url, Map<String, String> headers, int timeoutMs) {
        super(normalizeUqloadURL(url), headers, timeoutMs);
        String origin = getOrigin(this.url);
        this.headers.put(HttpHeaders.REFERER, origin + "/");
        this.headers.put(HttpHeaders.ORIGIN, origin);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    }

    public static String normalizeUqloadURL(String inputURL) {
        Matcher matcher = Pattern.compile("(?:e/|embed-|embed/|embed\\.php\\?id=)?([a-zA-Z0-9]{12})").matcher(inputURL);
        if (!matcher.find()) {
            return inputURL;
        }
        String strGroup = matcher.group(1);
        try {
            String host = new URL(inputURL).getHost();
            if (host == null || host.isEmpty()) {
                host = "uqload.co";
            }
            return "https://" + host + "/" + strGroup + ".html";
        } catch (Exception unused) {
            return "https://uqload.co/" + strGroup + ".html";
        }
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

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strGroup;
        ArrayList arrayList = new ArrayList();
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Empty response from server");
        }
        Matcher matcher = Pattern.compile("sources:\\s*\\[\\s*\"(https?://[^\"]+)\"\\s*\\]").matcher(str);
        if (matcher.find()) {
            strGroup = matcher.group(1);
        } else {
            String strUnpackDeanEdwards = unpackDeanEdwards(str);
            if (strUnpackDeanEdwards == null || strUnpackDeanEdwards.isEmpty()) {
                strGroup = null;
            } else {
                Matcher matcher2 = Pattern.compile("file\\s*:\\s*[\"']([^\"']+)[\"']").matcher(strUnpackDeanEdwards);
                if (matcher2.find()) {
                    strGroup = matcher2.group(1);
                } else {
                    strGroup = null;
                }
            }
        }
        String str2 = strGroup;
        if (str2 != null && !str2.isEmpty()) {
            String str3 = str2.toLowerCase().contains(".m3u8") ? "m3u8" : "mp4";
            HashMap map = new HashMap(this.headers);
            map.put(HttpHeaders.REFERER, this.url);
            arrayList.add(new ExtractorLink("Uqload", "Uqload", str2, str3, map));
            return arrayList;
        }
        throw new Exception("Video URL (file/sources) not found in response or unpacked scripts");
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
            Log.e(TAG, "Unpacking packed source failed: " + e.getMessage());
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
}

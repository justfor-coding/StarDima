package com.stardima.extractor.server.theytube;

import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.webkit.Profile;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class TheyTubeServer extends Server {
    private static final String TAG = "TheyTube";
    private static final Pattern PACKED_JS_PATTERN = Pattern.compile("eval\\(function\\(p,a,c,k,e,d\\)\\{.*?\\.split\\('\\|'\\)\\)\\)", 34);
    private static final Pattern SOURCE_PATTERN = Pattern.compile("(?:file|src)\\s*:\\s*[\"'](https?://[^\"']+\\.(?:m3u8|mp4)[^\"']*)[\"']", 2);
    private static final Pattern EXT_X_STREAM_INF = Pattern.compile("#EXT-X-STREAM-INF:(?:.*?)RESOLUTION=(\\d+x\\d+)(?:.*?)?\\n(.*?\\.m3u8[^\\n]*)", 2);

    public TheyTubeServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.ORIGIN, "https://www.they.tube");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("/(?:e/|embed-)([a-zA-Z0-9]+)").matcher(this.url);
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup == null) {
            throw new Exception("TheyTube: Could not extract file code from URL: " + this.url);
        }
        Log.d(TAG, "Extracted File Code: " + strGroup);
        String str = "op=embed&file_code=" + strGroup + "&auto=1&referer=" + this.url;
        Log.d(TAG, "Posting to: https://www.they.tube/dl");
        String strPostRequest = postRequest("https://www.they.tube/dl", str);
        if (strPostRequest == null || strPostRequest.isEmpty()) {
            throw new Exception("TheyTube: Empty response from server.");
        }
        Matcher matcher2 = PACKED_JS_PATTERN.matcher(strPostRequest);
        boolean z = false;
        if (matcher2.find()) {
            try {
                String strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matcher2.group(0));
                if (strUnpackAndCombine != null && !strUnpackAndCombine.isEmpty()) {
                    strPostRequest = strUnpackAndCombine;
                }
            } catch (Exception e) {
                Log.e(TAG, "Unpacking failed", e);
            }
        }
        Matcher matcher3 = SOURCE_PATTERN.matcher(strPostRequest);
        String strGroup2 = matcher3.find() ? matcher3.group(1) : null;
        if (strGroup2 == null) {
            throw new Exception("TheyTube: Could not find video URL.");
        }
        Log.d(TAG, "Found Master URL: " + strGroup2);
        if (strGroup2.contains(".m3u8")) {
            try {
                String str2 = HttpClient.get(strGroup2, this.headers, this.timeoutMs);
                if (str2 != null && str2.contains("#EXT-X-STREAM-INF")) {
                    Matcher matcher4 = EXT_X_STREAM_INF.matcher(str2);
                    while (matcher4.find()) {
                        String strGroup3 = matcher4.group(1);
                        String strResolveUrl = resolveUrl(strGroup2, matcher4.group(2).trim());
                        String qualityFromResolution = getQualityFromResolution(strGroup3);
                        arrayList.add(new ExtractorLink(TAG, qualityFromResolution, strResolveUrl, qualityFromResolution, this.headers));
                        z = true;
                    }
                }
                if (!z) {
                    arrayList.add(new ExtractorLink(TAG, VideoQuality.AUTO, strGroup2, VideoQuality.AUTO, this.headers));
                }
            } catch (Exception unused) {
                arrayList.add(new ExtractorLink(TAG, VideoQuality.AUTO, strGroup2, VideoQuality.AUTO, this.headers));
            }
        } else {
            arrayList.add(new ExtractorLink(TAG, Profile.DEFAULT_PROFILE_NAME, strGroup2, "Normal", this.headers));
        }
        return arrayList;
    }

    private String postRequest(String targetUrl, String urlParameters) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(targetUrl).openConnection();
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, this.headers.get(HttpHeaders.USER_AGENT));
        httpURLConnection.setRequestProperty(HttpHeaders.REFERER, this.headers.get(HttpHeaders.REFERER));
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(this.timeoutMs);
        httpURLConnection.setReadTimeout(this.timeoutMs);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.writeBytes(urlParameters);
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        String string = sb.toString();
                        bufferedReader.close();
                        return string;
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                dataOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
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

package com.stardima.extractor.server.vk;

import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class VKServer extends Server {
    private static final String TAG = "VKServer";
    private static final Pattern VIDEO_ID_PATTERN = Pattern.compile("video(-?\\d+)_(\\d+)");

    public VKServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
        if (this.headers.containsKey(HttpHeaders.REFERER)) {
            return;
        }
        this.headers.put(HttpHeaders.REFERER, "https://vk.com/");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strExtractJsonFromHtml;
        ArrayList arrayList = new ArrayList();
        try {
            Log.d(TAG, "Fetching page: " + this.url);
            String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
            if (str != null && !str.isEmpty()) {
                if (str.contains("Access denied") || str.contains("Видеозапись недоступна")) {
                    throw new Exception("VK: Access denied or video deleted.");
                }
                String strExtractJsonFromHtml2 = extractJsonFromHtml(str, "var playerParams =");
                if (strExtractJsonFromHtml2 != null) {
                    try {
                        parsePlayerParams(new JSONObject(strExtractJsonFromHtml2), arrayList);
                    } catch (Exception e) {
                        Log.e(TAG, "playerParams parse error", e);
                    }
                    if (arrayList.isEmpty() && (strExtractJsonFromHtml = extractJsonFromHtml(str, "var opts =")) != null) {
                        try {
                            parseParamsObject(new JSONObject(strExtractJsonFromHtml), arrayList);
                        } catch (Exception e2) {
                            Log.e(TAG, "opts parse error", e2);
                        }
                    }
                } else if (arrayList.isEmpty()) {
                    parseParamsObject(new JSONObject(strExtractJsonFromHtml), arrayList);
                }
            }
        } catch (Exception e3) {
            Log.w(TAG, "HTML parsing failed: " + e3.getMessage());
        }
        if (arrayList.isEmpty()) {
            try {
                Matcher matcher = VIDEO_ID_PATTERN.matcher(this.url);
                if (matcher.find()) {
                    fetchFromApi(matcher.group(1) + "_" + matcher.group(2), arrayList);
                }
            } catch (Exception e4) {
                Log.e(TAG, "API extraction failed", e4);
            }
            if (arrayList.isEmpty()) {
                throw new Exception("VK: No video links found.");
            }
        }
        return arrayList;
    }

    private String extractJsonFromHtml(String html, String prefix) {
        int iIndexOf = html.indexOf(prefix);
        if (iIndexOf == -1) {
            return null;
        }
        int length = iIndexOf + prefix.length();
        while (length < html.length() && Character.isWhitespace(html.charAt(length))) {
            length++;
        }
        if (length < html.length() && html.charAt(length) == '{') {
            boolean z = false;
            int i = 0;
            for (int i2 = length; i2 < html.length(); i2++) {
                char cCharAt = html.charAt(i2);
                if (cCharAt == '\"' && (i2 == 0 || html.charAt(i2 - 1) != '\\')) {
                    z = !z;
                }
                if (!z) {
                    if (cCharAt == '{') {
                        i++;
                    } else if (cCharAt == '}' && (i = i - 1) == 0) {
                        return html.substring(length, i2 + 1);
                    }
                }
            }
        }
        return null;
    }

    private void fetchFromApi(String videoId, List<ExtractorLink> links) throws Exception {
        Response responseExecute = new OkHttpClient().newCall(new Request.Builder().url("https://vk.com/al_video.php").post(new FormBody.Builder().add("act", "show").add("al", "1").add("video", videoId).build()).addHeader(HttpHeaders.USER_AGENT, this.headers.get(HttpHeaders.USER_AGENT)).addHeader(HttpHeaders.REFERER, "https://vk.com/").addHeader(HttpHeaders.X_REQUESTED_WITH, "XMLHttpRequest").build()).execute();
        try {
            String strExtractJsonByKey = extractJsonByKey(responseExecute.body() != null ? responseExecute.body().string() : "", "\"player\"");
            if (strExtractJsonByKey != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strExtractJsonByKey);
                    if (jSONObject.has("params")) {
                        JSONArray jSONArray = jSONObject.getJSONArray("params");
                        if (jSONArray.length() > 0) {
                            parseParamsObject(jSONArray.getJSONObject(0), links);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (responseExecute != null) {
                responseExecute.close();
            }
        } catch (Throwable th) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private String extractJsonByKey(String text, String key) {
        int iIndexOf;
        int iIndexOf2 = text.indexOf(key);
        if (iIndexOf2 == -1 || (iIndexOf = text.indexOf(":", iIndexOf2 + key.length())) == -1) {
            return null;
        }
        return extractJsonFromHtml(text.substring(iIndexOf + 1), "");
    }

    private void parsePlayerParams(JSONObject playerParams, List<ExtractorLink> links) {
        try {
            if (playerParams.has("params")) {
                JSONArray jSONArray = playerParams.getJSONArray("params");
                playerParams = jSONArray.length() > 0 ? jSONArray.getJSONObject(0) : null;
            }
            if (playerParams != null) {
                parseParamsObject(playerParams, links);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error parsing player params", e);
        }
    }

    private void parseParamsObject(JSONObject data, List<ExtractorLink> links) throws Exception {
        String strOptString;
        if (data.has("hls")) {
            links.add(new ExtractorLink("VK", "جودة تلقائيا", data.getString("hls").replace("\\/", "/"), "جودة تلقائيا", this.headers));
        }
        Iterator<String> itKeys = data.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.matches(".*(144|240|360|480|720|1080).*") && (strOptString = data.optString(next, null)) != null && strOptString.startsWith(ProxyConfig.MATCH_HTTP)) {
                String strReplaceAll = next.replaceAll("[^0-9]", "");
                if (!strReplaceAll.isEmpty()) {
                    int i = Integer.parseInt(strReplaceAll);
                    links.add(new ExtractorLink("VK", i + "p", strOptString, i + "p", this.headers));
                }
            }
        }
    }
}

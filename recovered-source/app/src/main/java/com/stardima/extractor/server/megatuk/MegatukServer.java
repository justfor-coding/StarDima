package com.stardima.extractor.server.megatuk;

import android.text.Html;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MegatukServer extends Server {
    private static final Pattern DATA_PAGE_PATTERN = Pattern.compile("data-page=\"([^\"]+)\"", 2);
    private static final String TAG = "MegatukServer";

    public MegatukServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
        this.headers.put(HttpHeaders.REFERER, url);
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        try {
            Log.d(TAG, "Fetching page: " + this.url);
            String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
            if (str == null || str.isEmpty()) {
                throw new Exception("Megatuk: Empty response.");
            }
            Matcher matcher = DATA_PAGE_PATTERN.matcher(str);
            if (!matcher.find()) {
                throw new Exception("Megatuk: data-page JSON not found.");
            }
            JSONObject jSONObject = new JSONObject(Html.fromHtml(matcher.group(1), 0).toString()).getJSONObject("props");
            if (jSONObject.has("video")) {
                jSONObject.getJSONObject("video").has("file");
            }
            JSONArray jSONArray = jSONObject.has("mirrors") ? jSONObject.getJSONArray("mirrors") : jSONObject.has("servers") ? jSONObject.getJSONArray("servers") : null;
            if (jSONArray == null || jSONArray.length() <= 0) {
                if (jSONObject.has("video")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("video");
                    if (jSONObject2.has("embed_url")) {
                        arrayList.add(new ExtractorLink("Megatuk", "Embed", jSONObject2.getString("embed_url"), "embed", this.headers));
                        return arrayList;
                    }
                }
                Log.e(TAG, "No links found. Props: " + jSONObject.toString());
                throw new Exception("Megatuk: No video or mirrors found.");
            }
            Log.d(TAG, "Found " + jSONArray.length() + " mirrors.");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                String strOptString = jSONObject3.optString("server", VideoQuality.UNKNOWN);
                String strOptString2 = jSONObject3.optString("link", jSONObject3.optString("url", ""));
                if (!strOptString2.isEmpty()) {
                    arrayList.add(new ExtractorLink("Megatuk - " + strOptString, "Embed", strOptString2, "embed", this.headers));
                }
            }
            return arrayList;
        } catch (Exception e) {
            Log.e(TAG, "Error: " + e.getMessage());
            throw e;
        }
    }
}

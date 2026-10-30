package com.stardima.extractor.server.odysee;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class OdyseeServer extends Server {
    private static final Pattern JSON_LD_PATTERN = Pattern.compile("<script type=\"application/ld\\+json\">(.*?)</script>", 34);
    private static final String TAG = "OdyseeServer";

    public OdyseeServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        try {
            Log.d(TAG, "Fetching page: " + this.url);
            String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
            if (str == null || str.isEmpty()) {
                throw new Exception("Odysee: Empty response from page.");
            }
            Matcher matcher = JSON_LD_PATTERN.matcher(str);
            if (matcher.find()) {
                try {
                    JSONObject jSONObject = new JSONObject(matcher.group(1));
                    if (jSONObject.optString("@type").equals("VideoObject") && jSONObject.has("contentUrl")) {
                        String string = jSONObject.getString("contentUrl");
                        String str2 = jSONObject.optString("width", VideoQuality.UNKNOWN) + "x" + jSONObject.optString("height", "") + "p";
                        if (str2.equals("Unknownxp")) {
                            str2 = VideoQuality.AUTO;
                        }
                        Log.d(TAG, "Found contentUrl: " + string);
                        arrayList.add(new ExtractorLink("Odysee", str2, string, "mp4", this.headers));
                    }
                } catch (Exception e) {
                    Log.e(TAG, "JSON-LD parsing failed: " + e.getMessage());
                }
            }
            if (arrayList.isEmpty()) {
                Matcher matcher2 = Pattern.compile("\"contentUrl\"\\s*:\\s*\"(https?://[^\"]+\\.mp4)\"", 2).matcher(str);
                if (matcher2.find()) {
                    arrayList.add(new ExtractorLink("Odysee", VideoQuality.AUTO, matcher2.group(1), "mp4", this.headers));
                }
            }
            if (arrayList.isEmpty()) {
                throw new Exception("Odysee: No video link found.");
            }
            return arrayList;
        } catch (IOException e2) {
            Log.e(TAG, "IO Error: " + e2.getMessage());
            throw new Exception("Network error: " + e2.getMessage());
        }
    }
}

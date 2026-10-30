package com.stardima.extractor.server.forafile;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class ForafileServer extends Server {
    private static final String TAG = "ForafileServer";
    private static final Pattern PACKED_JS_PATTERN = Pattern.compile("eval\\(function\\(p,a,c,k,e,d\\)\\{.*?\\.split\\('\\|'\\)\\)\\)", 34);
    private static final Pattern VIDEO_URL_PATTERN = Pattern.compile("file\\s*:\\s*[\"'](https?://[^\"']+)[\"']", 2);

    public ForafileServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Fetching embed page: " + this.url);
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Forafile: Empty response from embed page.");
        }
        Matcher matcher = PACKED_JS_PATTERN.matcher(str);
        String str2 = "";
        while (matcher.find()) {
            String strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matcher.group(0));
            if (strUnpackAndCombine != null) {
                str2 = str2 + strUnpackAndCombine;
            }
        }
        if (!str2.isEmpty()) {
            str = str2;
        }
        Matcher matcher2 = VIDEO_URL_PATTERN.matcher(str);
        if (matcher2.find()) {
            String strGroup = matcher2.group(1);
            Log.d(TAG, "Found video URL: " + strGroup);
            HashMap map = new HashMap(this.headers);
            map.put(HttpHeaders.REFERER, "https://forafile.com/");
            arrayList.add(new ExtractorLink("Forafile", "Original", strGroup, "mp4", map));
            return arrayList;
        }
        throw new Exception("Forafile: Could not find video URL in unpacked JavaScript.");
    }
}

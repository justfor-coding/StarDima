package com.stardima.extractor.server.mp4upload;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class Mp4UploadServer extends Server {
    private static final String TAG = "Mp4UploadServer";
    private static final Pattern VIDEO_SRC_PATTERN = Pattern.compile("src:\\s*\"(https?://[^\"']+\\.mp4)\"", 2);
    private static final Pattern VIDEO_SRC_PATTERN_2 = Pattern.compile("src:\\s*'(https?://[^\"']+\\.mp4)'", 2);

    public Mp4UploadServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.REFERER, url);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strGroup;
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Fetching page: " + this.url);
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str == null || str.isEmpty()) {
            throw new Exception("Mp4Upload: Empty response from page.");
        }
        Matcher matcher = VIDEO_SRC_PATTERN.matcher(str);
        if (matcher.find()) {
            strGroup = matcher.group(1);
        } else {
            Matcher matcher2 = VIDEO_SRC_PATTERN_2.matcher(str);
            strGroup = matcher2.find() ? matcher2.group(1) : null;
        }
        String str2 = strGroup;
        if (str2 == null) {
            if (str.contains("File was deleted") || str.contains("Not Found")) {
                throw new Exception("Mp4Upload: File deleted or not found.");
            }
            throw new Exception("Mp4Upload: Could not find video URL.");
        }
        Log.d(TAG, "Found Video URL: " + str2);
        arrayList.add(new ExtractorLink("Mp4Upload", "Original", str2, "Normal", this.headers));
        return arrayList;
    }
}

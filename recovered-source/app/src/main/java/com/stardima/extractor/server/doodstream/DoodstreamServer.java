package com.stardima.extractor.server.doodstream;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class DoodstreamServer extends Server {
    private static final Pattern PASS_MD5_PATTERN = Pattern.compile("(/pass_md5/[^']*)", 2);
    private static final String TAG = "DoodstreamServer";

    public DoodstreamServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        if (this.headers.containsKey(HttpHeaders.USER_AGENT)) {
            return;
        }
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        URI uri = new URI(this.url);
        String str = uri.getScheme() + "://" + uri.getHost();
        if (!this.headers.containsKey(HttpHeaders.REFERER)) {
            this.headers.put(HttpHeaders.REFERER, this.url);
        }
        Log.d(TAG, "Fetching embed page: " + this.url);
        String str2 = HttpClient.get(this.url, this.headers, this.timeoutMs);
        if (str2 == null || str2.isEmpty()) {
            throw new Exception("Doodstream: Empty response from embed page.");
        }
        Matcher matcher = PASS_MD5_PATTERN.matcher(str2);
        if (!matcher.find()) {
            throw new Exception("Doodstream: Could not find pass_md5 token in page.");
        }
        String strGroup = matcher.group(1);
        String str3 = str + strGroup;
        String strSubstring = strGroup.substring(strGroup.lastIndexOf("/") + 1);
        Log.d(TAG, "Found pass URL: " + str3);
        HashMap map = new HashMap(this.headers);
        map.put(HttpHeaders.REFERER, this.url);
        String str4 = HttpClient.get(str3, map, this.timeoutMs);
        if (str4 == null || str4.isEmpty()) {
            throw new Exception("Doodstream: Failed to fetch base stream URL.");
        }
        String strTrim = str4.trim();
        Log.d(TAG, "Initial Video URL: " + strTrim);
        String str5 = strTrim + generateRandomString(10) + "?token=" + strSubstring + "&expiry=" + System.currentTimeMillis();
        Log.d(TAG, "Final Generated Link: " + str5);
        arrayList.add(new ExtractorLink("Doodstream", "Original", str5, VideoQuality.AUTO, map));
        return arrayList;
    }

    private String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".length())));
        }
        return sb.toString();
    }
}

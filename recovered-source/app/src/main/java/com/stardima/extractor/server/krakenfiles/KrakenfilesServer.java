package com.stardima.extractor.server.krakenfiles;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class KrakenfilesServer extends Server {
    private static final Pattern SOURCE_PATTERN = Pattern.compile("<source[^>]+src\\s*=\\s*[\"']([^\"']+)[\"']", 2);
    private static final String TAG = "Krakenfiles";

    public KrakenfilesServer(String url, Map<String, String> headers, int timeoutMs) {
        super(normalizeKrakenfilesURL(url), headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    }

    public static String normalizeKrakenfilesURL(String inputURL) {
        Matcher matcher = Pattern.compile("/(?:view|embed-video)/([a-zA-Z0-9_-]+)").matcher(inputURL);
        if (!matcher.find()) {
            return inputURL;
        }
        try {
            URL url = new URL(inputURL);
            String host = url.getHost();
            return (host == null || host.isEmpty()) ? inputURL : url.getProtocol() + "://" + host + "/embed-video/" + matcher.group(1);
        } catch (Exception unused) {
            return "https://krakenfiles.com/embed-video/" + matcher.group(1);
        }
    }

    private static String getOrigin(String rawUrl) {
        try {
            URL url = new URL(rawUrl);
            return url.getProtocol() + "://" + url.getHost();
        } catch (Exception unused) {
            return rawUrl;
        }
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        Log.d(TAG, "Fetching page URL (Double-Fetch session): " + this.url);
        String strDoubleFetchHtml = doubleFetchHtml(this.url);
        if (strDoubleFetchHtml == null || strDoubleFetchHtml.isEmpty()) {
            throw new Exception("Krakenfiles: Empty response from server.");
        }
        Matcher matcher = SOURCE_PATTERN.matcher(strDoubleFetchHtml);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            HashMap map = new HashMap(this.headers);
            map.put(HttpHeaders.REFERER, this.url);
            arrayList.add(new ExtractorLink(TAG, TAG, strGroup, "mp4", map));
            return arrayList;
        }
        throw new Exception("Krakenfiles: Direct stream <source> link not found in HTML.");
    }

    private String doubleFetchHtml(String targetURL) throws Exception {
        URL url = new URL(targetURL);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(this.timeoutMs);
        httpURLConnection.setReadTimeout(this.timeoutMs);
        httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, this.headers.get(HttpHeaders.USER_AGENT));
        httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8");
        httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, "en-US,en;q=0.5");
        StringBuilder sb = new StringBuilder();
        List<String> list = httpURLConnection.getHeaderFields().get(HttpHeaders.SET_COOKIE);
        if (list != null) {
            for (String str : list) {
                if (sb.length() > 0) {
                    sb.append("; ");
                }
                sb.append(str.split(";")[0]);
            }
        }
        httpURLConnection.disconnect();
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
        httpURLConnection2.setRequestMethod("GET");
        httpURLConnection2.setConnectTimeout(this.timeoutMs);
        httpURLConnection2.setReadTimeout(this.timeoutMs);
        httpURLConnection2.setRequestProperty(HttpHeaders.USER_AGENT, this.headers.get(HttpHeaders.USER_AGENT));
        httpURLConnection2.setRequestProperty(HttpHeaders.ACCEPT, "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8");
        httpURLConnection2.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, "en-US,en;q=0.5");
        httpURLConnection2.setRequestProperty(HttpHeaders.REFERER, getOrigin(targetURL) + "/");
        if (sb.length() > 0) {
            httpURLConnection2.setRequestProperty(HttpHeaders.COOKIE, sb.toString());
        }
        int responseCode = httpURLConnection2.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream(), StandardCharsets.UTF_8));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                    } else {
                        httpURLConnection2.disconnect();
                        String string = sb2.toString();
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
        } else {
            httpURLConnection2.disconnect();
            throw new Exception("Krakenfiles: Failed to fetch page. Response Code: " + responseCode);
        }
    }
}

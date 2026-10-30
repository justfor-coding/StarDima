package com.stardima.extractor.server.vidtube;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.model.VideoQuality;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class VidTubeServer extends Server {
    private static final String TAG = "VidTubeServer";
    private static final Pattern PACKED_JS_PATTERN = Pattern.compile("eval\\(function\\(p,a,c,k,e,d\\)\\{.*?\\.split\\('\\|'\\)\\)\\)", 34);
    private static final Pattern SOURCES_BLOCK_PATTERN = Pattern.compile("sources\\s*:\\s*\\[(.*?)\\]", 34);
    private static final Pattern OBJECT_PATTERN = Pattern.compile("\\{([^}]+)\\}", 2);
    private static final Pattern FILE_PATTERN = Pattern.compile("(?:file|src)\\s*:\\s*[\"'](https?://[^\"']+)[\"']", 2);
    private static final Pattern LABEL_PATTERN = Pattern.compile("label\\s*:\\s*[\"']([^\"']+)[\"']", 2);
    private static final Pattern FALLBACK_URL_PATTERN = Pattern.compile("[\"'](https?://[^\"']+\\.mp4[^\"']*)[\"']", 2);

    public VidTubeServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009e A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00df A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4 A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010c A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x011a A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0148 A[Catch: IOException -> 0x0172, TryCatch #1 {IOException -> 0x0172, blocks: (B:3:0x000d, B:5:0x0033, B:7:0x0039, B:9:0x0041, B:10:0x0053, B:12:0x0060, B:13:0x0069, B:15:0x0071, B:22:0x0085, B:24:0x009e, B:25:0x00b9, B:27:0x00bf, B:29:0x00cf, B:31:0x00df, B:35:0x00eb, B:32:0x00e4, B:38:0x00fb, B:39:0x0106, B:41:0x010c, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:50:0x0142, B:52:0x0148, B:54:0x0150, B:57:0x0159, B:58:0x0160, B:59:0x0161, B:60:0x0168, B:19:0x0079, B:20:0x007f, B:62:0x016a, B:63:0x0171), top: B:69:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:2: B:42:0x0114->B:84:?, LOOP_END, SYNTHETIC] */
    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strUnpackAndCombine = null;
        HashMap map;
        Matcher matcher;
        boolean z;
        Matcher matcher2;
        String strGroup;
        Iterator it;
        boolean z2;
        Matcher matcher3;
        String strGroup2;
        Matcher matcher4;
        String strGroup3;
        Matcher matcher5;
        String strGuessQualityFromUrl;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Log.d(TAG, "1. Fetching page: " + this.url);
            HashMap map2 = new HashMap(this.headers);
            map2.remove(HttpHeaders.REFERER);
            String str2 = HttpClient.get(this.url, map2, this.timeoutMs);
            if (str2 == null || str2.isEmpty()) {
                throw new Exception("VidTube: Empty response from page.");
            }
            if (str2.contains("Video embed restricted for this domain")) {
                Log.w(TAG, "Access Restricted. Retrying with Root Referer...");
                map2.put(HttpHeaders.REFERER, "https://vidtube.one/");
                str2 = HttpClient.get(this.url, map2, this.timeoutMs);
            }
            Matcher matcher6 = PACKED_JS_PATTERN.matcher(str2);
            if (matcher6.find()) {
                Log.d(TAG, "2. Packed JS found. Unpacking...");
                try {
                    strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matcher6.group(0));
                    if (strUnpackAndCombine == null || strUnpackAndCombine.isEmpty()) {
                    }
                } catch (Exception e) {
                    Log.e(TAG, "3. JS Unpack failed", e);
                }
                map = new HashMap(this.headers);
                map.put(HttpHeaders.REFERER, this.url);
                matcher = SOURCES_BLOCK_PATTERN.matcher(strUnpackAndCombine);
                if (matcher.find()) {
                    String strGroup4 = matcher.group(1);
                    Log.d(TAG, "Sources Block Found: " + strGroup4);
                    matcher3 = OBJECT_PATTERN.matcher(strGroup4);
                    z = false;
                    while (matcher3.find()) {
                        strGroup2 = matcher3.group(1);
                        matcher4 = FILE_PATTERN.matcher(strGroup2);
                        if (matcher4.find()) {
                            strGroup3 = matcher4.group(1);
                            matcher5 = LABEL_PATTERN.matcher(strGroup2);
                            if (matcher5.find()) {
                                strGuessQualityFromUrl = matcher5.group(1);
                            } else {
                                strGuessQualityFromUrl = guessQualityFromUrl(strGroup3);
                            }
                            str = strGuessQualityFromUrl;
                            if (strGroup3 != null) {
                                arrayList.add(new ExtractorLink("VidTube", str, strGroup3, str, map));
                                z = true;
                            }
                        }
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    Log.w(TAG, "No sources array found. Using fallback regex.");
                    matcher2 = FALLBACK_URL_PATTERN.matcher(strUnpackAndCombine);
                    while (matcher2.find()) {
                        strGroup = matcher2.group(1);
                        it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            if (((ExtractorLink) it.next()).getUrl().equals(strGroup)) {
                                z2 = true;
                                break;
                            }
                        }
                        if (!z2) {
                            arrayList.add(new ExtractorLink("VidTube", guessQualityFromUrl(strGroup), strGroup, guessQualityFromUrl(strGroup), map));
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return arrayList;
                }
                if (!str2.contains("File was deleted") && !str2.contains("Not Found")) {
                    throw new Exception("VidTube: No video sources found.");
                }
                throw new Exception("VidTube: File deleted or not found.");
            }
            Log.d(TAG, "2. No Packed JS found. Searching raw content.");
            strUnpackAndCombine = str2;
            map = new HashMap(this.headers);
            map.put(HttpHeaders.REFERER, this.url);
            matcher = SOURCES_BLOCK_PATTERN.matcher(strUnpackAndCombine);
            if (matcher.find()) {
                String strGroup5 = matcher.group(1);
                Log.d(TAG, "Sources Block Found: " + strGroup5);
                matcher3 = OBJECT_PATTERN.matcher(strGroup5);
                z = false;
                while (matcher3.find()) {
                    strGroup2 = matcher3.group(1);
                    matcher4 = FILE_PATTERN.matcher(strGroup2);
                    if (matcher4.find()) {
                        strGroup3 = matcher4.group(1);
                        matcher5 = LABEL_PATTERN.matcher(strGroup2);
                        if (matcher5.find()) {
                            strGuessQualityFromUrl = matcher5.group(1);
                        } else {
                            strGuessQualityFromUrl = guessQualityFromUrl(strGroup3);
                        }
                        str = strGuessQualityFromUrl;
                        if (strGroup3 != null) {
                            arrayList.add(new ExtractorLink("VidTube", str, strGroup3, str, map));
                            z = true;
                        }
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                Log.w(TAG, "No sources array found. Using fallback regex.");
                matcher2 = FALLBACK_URL_PATTERN.matcher(strUnpackAndCombine);
                while (matcher2.find()) {
                    strGroup = matcher2.group(1);
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (((ExtractorLink) it.next()).getUrl().equals(strGroup)) {
                            z2 = true;
                            break;
                        }
                    }
                    if (!z2) {
                        arrayList.add(new ExtractorLink("VidTube", guessQualityFromUrl(strGroup), strGroup, guessQualityFromUrl(strGroup), map));
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return arrayList;
            }
            if (!str2.contains("File was deleted")) {
                throw new Exception("VidTube: No video sources found.");
            }
            throw new Exception("VidTube: File deleted or not found.");
        } catch (IOException e2) {
            Log.e(TAG, "IO Error: " + e2.getMessage());
            throw new Exception("Network error: " + e2.getMessage());
        }
    }

    private String guessQualityFromUrl(String url) {
        Log.d(TAG, "Guessing quality from URL: " + url);
        if (url.contains("_x/") || url.contains("/x.mp4")) {
            return VideoQuality.P1080;
        }
        if (url.contains("_h/") || url.contains("/h.mp4")) {
            return VideoQuality.P720;
        }
        if (url.contains("_n/") || url.contains("/n.mp4")) {
            return VideoQuality.P480;
        }
        if (url.contains("_l/") || url.contains("/l.mp4")) {
            return VideoQuality.P240;
        }
        return VideoQuality.AUTO;
    }
}

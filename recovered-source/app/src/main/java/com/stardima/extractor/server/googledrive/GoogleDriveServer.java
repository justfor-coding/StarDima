package com.stardima.extractor.server.googledrive;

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
public class GoogleDriveServer extends Server {
    private static final String TAG = "GoogleDriveServer";
    private static final Pattern ID_PATTERN = Pattern.compile("([\\w-]{25,})");
    private static final Pattern CONFIRM_LINK_PATTERN = Pattern.compile("href=\"(\\/uc\\?export=download[^\"]+)", 2);
    private static final Pattern CONFIRM_TOKEN_PATTERN = Pattern.compile("confirm=([a-zA-Z0-9]+)", 2);
    private static final Pattern JSON_DOWNLOAD_PATTERN = Pattern.compile("\"downloadUrl\":\"([^\"]+)", 2);

    public GoogleDriveServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
        this.headers.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_10_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95 Safari/537.36");
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = ID_PATTERN.matcher(this.url);
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup == null || strGroup.isEmpty()) {
            throw new Exception("GoogleDrive: Could not extract File ID.");
        }
        Log.d(TAG, "File ID: " + strGroup);
        String strReplace = "https://docs.google.com/uc?export=download&id=" + strGroup;
        String str = HttpClient.get(strReplace, this.headers, this.timeoutMs);
        if (str == null) {
            throw new Exception("GoogleDrive: Empty response.");
        }
        if (str.contains("confirm=") || str.contains("uc-error-subcaption")) {
            Log.d(TAG, "Virus scan warning detected, parsing confirmation...");
            Matcher matcher2 = CONFIRM_LINK_PATTERN.matcher(str);
            if (matcher2.find()) {
                strReplace = "https://docs.google.com" + matcher2.group(1).replace("&amp;", "&");
            } else {
                Matcher matcher3 = CONFIRM_TOKEN_PATTERN.matcher(str);
                if (matcher3.find()) {
                    strReplace = "https://docs.google.com/uc?export=download&id=" + strGroup + "&confirm=" + matcher3.group(1);
                } else {
                    Matcher matcher4 = JSON_DOWNLOAD_PATTERN.matcher(str);
                    if (matcher4.find()) {
                        strReplace = matcher4.group(1).replace("\\u003d", "=").replace("\\u0026", "&");
                    } else {
                        Log.w(TAG, "Could not parse confirm token, trying initial URL.");
                    }
                }
            }
        }
        arrayList.add(new ExtractorLink("GoogleDrive", "Original", strReplace, "mp4", this.headers));
        return arrayList;
    }
}

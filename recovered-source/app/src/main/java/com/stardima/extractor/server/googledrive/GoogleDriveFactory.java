package com.stardima.extractor.server.googledrive;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleDriveFactory implements ServerFactory {
    private static final Pattern DRIVE_PATTERN = Pattern.compile("https?://(?:www\\.|docs\\.)?drive\\.google\\.com/(?:file/d/|open\\?id=|uc\\?id=|uc\\?export=download&id=)([\\w-]+)", 2);
    private final Context context;

    public GoogleDriveFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return DRIVE_PATTERN.matcher(url).find();
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new GoogleDriveServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "GoogleDrive";
    }
}

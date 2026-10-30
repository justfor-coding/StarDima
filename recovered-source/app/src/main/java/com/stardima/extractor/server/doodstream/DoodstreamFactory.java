package com.stardima.extractor.server.doodstream;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import com.stardima.managers.FirebaseAuthManager;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class DoodstreamFactory implements ServerFactory {
    private static final String DEFAULT_PATTERN_REGEX = "https?://(www\\.)?(dood\\.li|doodstream\\.com|dood\\.wf|dood\\.cx|dood\\.sh|dood\\.watch|dood\\.to|dood\\.so|dood\\.la|dood\\.ws|ds2play\\.com|dsvplay\\.com)/e/[a-zA-Z0-9]+";
    private final Context context;

    public DoodstreamFactory(Context context) {
        this.context = context.getApplicationContext();
    }

    private Pattern getUrlPattern() {
        return Pattern.compile(this.context.getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0).getString("doodstream_pattern", DEFAULT_PATTERN_REGEX), 2);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return getUrlPattern().matcher(url).find();
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new DoodstreamServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "Doodstream";
    }
}

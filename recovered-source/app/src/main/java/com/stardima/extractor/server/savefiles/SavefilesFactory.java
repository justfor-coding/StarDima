package com.stardima.extractor.server.savefiles;

import android.content.Context;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.server.ServerFactory;
import com.stardima.extractor.util.PatternHelper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class SavefilesFactory implements ServerFactory {
    private final Context context;

    public SavefilesFactory(Context context) {
        this.context = context;
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public boolean isSupported(String url) {
        return PatternHelper.getPattern(this.context, PatternHelper.KEY_SAVEFILES).matcher(url).find();
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public Server createServer(String url, Map<String, String> headers, int timeoutMs) {
        return new SavefilesServer(url, headers, timeoutMs);
    }

    @Override // com.stardima.extractor.server.ServerFactory
    public String getName() {
        return "Savefiles";
    }
}

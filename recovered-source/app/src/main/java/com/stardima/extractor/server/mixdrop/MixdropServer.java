package com.stardima.extractor.server.mixdrop;

import androidx.webkit.Profile;
import com.google.common.net.HttpHeaders;
import com.stardima.extractor.js.unpacker.JsUnpacker;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: MixdropServer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/stardima/extractor/server/mixdrop/MixdropServer;", "Lcom/stardima/extractor/server/Server;", "url", "", "headers", "", "timeoutMs", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;I)V", "extract", "", "Lcom/stardima/extractor/model/ExtractorLink;", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MixdropServer extends Server {
    private static final String DEFAULT_REFERER = "https://mixdrop.co/";
    private static final String TAG = "MixdropServer";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixdropServer(String url, Map<String, String> headers, int i) {
        super(url, headers, i);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Map<String, String> headers2 = this.headers;
        Intrinsics.checkNotNullExpressionValue(headers2, "headers");
        headers2.put(HttpHeaders.REFERER, DEFAULT_REFERER);
        Map<String, String> headers3 = this.headers;
        Intrinsics.checkNotNullExpressionValue(headers3, "headers");
        headers3.put(HttpHeaders.ORIGIN, DEFAULT_REFERER);
    }

    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        ArrayList arrayList = new ArrayList();
        String str = HttpClient.get(this.url, this.headers, this.timeoutMs);
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            throw new Exception("Empty response from server");
        }
        if (!JsUnpacker.INSTANCE.detect(str)) {
            throw new Exception("Expected packed response not found");
        }
        MatchResult matchResultFind$default = new Regex("eval(.*)").find(str2, 0);
        if (matchResultFind$default == null) {
            throw new Exception("Expected response not found");
        }
        String strUnpackAndCombine = JsUnpacker.INSTANCE.unpackAndCombine(matchResultFind$default.getValue());
        if (strUnpackAndCombine == null) {
            throw new Exception("Failed to unpack JavaScript code");
        }
        MatchResult matchResultFind$default2 = new Regex("wurl=\"?(.*?)\";").find(strUnpackAndCombine, 0);
        if (matchResultFind$default2 != null && matchResultFind$default2.getGroupValues().size() > 1) {
            String str3 = "https:" + ((Object) matchResultFind$default2.getGroupValues().get(1));
            Map<String, String> headers = this.headers;
            Intrinsics.checkNotNullExpressionValue(headers, "headers");
            Map mutableMap = MapsKt.toMutableMap(headers);
            mutableMap.put(HttpHeaders.REFERER, DEFAULT_REFERER);
            arrayList.add(new ExtractorLink("Mixdrop", "Mixdrop", str3, Profile.DEFAULT_PROFILE_NAME, mutableMap));
            return arrayList;
        }
        throw new Exception("Video URL not found in response");
    }
}

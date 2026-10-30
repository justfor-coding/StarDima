package com.stardima.extractor.util;

import androidx.webkit.ProxyConfig;
import com.stardima.models.Server;
import java.net.URI;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class ServerUtils {
    private static final Set<String> SUPPORTED_HOSTS = new HashSet(Arrays.asList("drive.google.com", "docs.google.com", "vk.com", "vk.ru", PatternHelper.KEY_VIDTUBE, PatternHelper.KEY_EARNVIDS, "dintezuvio", "movearnpre", "dood", "ds2play", "dsvplay", PatternHelper.KEY_MIXDROP, "mxdrop", "videa.hu", PatternHelper.KEY_UQLOAD, PatternHelper.KEY_GOODSTREAM, PatternHelper.KEY_DARKIBOX, PatternHelper.KEY_FORAFILE, "lulu", PatternHelper.KEY_MP4UPLOAD, PatternHelper.KEY_ODYSEE, "they", PatternHelper.KEY_STREAMHG, "haxloppd", "davioad", "auvexiug", "guxhag", "ahvsh", "gorillavid", "listeamed", "vembed", PatternHelper.KEY_VIDGUARD, PatternHelper.KEY_FIRESTREAM, "fsplay", PatternHelper.KEY_SAVEFILES));
    private static final Set<String> SUPPORTED_LABELS = new HashSet(Arrays.asList("googledrive", "gdrive", PatternHelper.KEY_UQLOAD, PatternHelper.KEY_GOODSTREAM, PatternHelper.KEY_DARKIBOX, PatternHelper.KEY_MIXDROP, PatternHelper.KEY_VIDEA, PatternHelper.KEY_STREAMHG, PatternHelper.KEY_FORAFILE, PatternHelper.KEY_VIDGUARD, "dood", PatternHelper.KEY_LULUSTREAM, PatternHelper.KEY_MP4UPLOAD, PatternHelper.KEY_VIDTUBE, PatternHelper.KEY_ODYSEE, "thetube", PatternHelper.KEY_EARNVIDS, "dintezuvio", "movearnpre", PatternHelper.KEY_FIRESTREAM, PatternHelper.KEY_SAVEFILES));

    public static boolean isSupported(Server server) {
        if (server == null || server.getUrl() == null) {
            return false;
        }
        String lowerCase = server.getLabel() != null ? server.getLabel().toLowerCase() : "";
        String host = getHost(server.getUrl());
        Iterator<String> it = SUPPORTED_HOSTS.iterator();
        while (it.hasNext()) {
            if (host.contains(it.next())) {
                return true;
            }
        }
        return SUPPORTED_LABELS.contains(lowerCase) || lowerCase.contains("dood");
    }

    public static boolean isSupportedForDownload(Server server) {
        if (server == null || server.getUrl() == null) {
            return false;
        }
        String lowerCase = server.getLabel() != null ? server.getLabel().toLowerCase() : "";
        String host = getHost(server.getUrl());
        String[] strArr = {PatternHelper.KEY_VIDEA, PatternHelper.KEY_MP4UPLOAD, PatternHelper.KEY_FORAFILE, "dood", PatternHelper.KEY_MIXDROP, PatternHelper.KEY_VIDTUBE, PatternHelper.KEY_ODYSEE, "vk.com", "vk.ru"};
        for (int i = 0; i < 9; i++) {
            String str = strArr[i];
            if (host.contains(str) || lowerCase.equals(str)) {
                return true;
            }
        }
        return host.contains("backup") || lowerCase.contains("backup");
    }

    public static boolean isBackupServer(Server server) {
        if (server == null || server.getLabel() == null) {
            return false;
        }
        String lowerCase = server.getLabel().toLowerCase();
        return lowerCase.contains("backup") || lowerCase.contains("vip");
    }

    private static String getHost(String urlString) {
        if (urlString != null) {
            try {
                if (!urlString.isEmpty()) {
                    if (!urlString.startsWith(ProxyConfig.MATCH_HTTP)) {
                        urlString = "https://" + urlString;
                    }
                    return new URI(urlString).getHost().toLowerCase();
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }
}

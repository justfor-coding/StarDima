package com.stardima.extractor.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.Ascii;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class PatternHelper {
    private static final String DEF_DARKIBOX = "https?://darkibox\\.[^/]+/embed-[^/]+\\.html";
    private static final String DEF_DOODSTREAM = "https?://(www\\.)?(dood\\.li|doodstream\\.com|dood\\.wf|dood\\.cx|dood\\.sh|dood\\.watch|dood\\.to|dood\\.so|dood\\.la|dood\\.ws|ds2play\\.com|dsvplay\\.com)/e/[a-zA-Z0-9]+";
    private static final String DEF_EARNVIDS = "https?://(?:movearnpre\\.[^/]+/(?:embed|download)/[^/]+|dintezuvio\\.com/v/[^/]+)";
    private static final String DEF_FIRESTREAM = "https?://(?:www\\.)?(firestream|fsplay)\\.(?:to|xyz|com)/(?:e|v|d)/[a-zA-Z0-9_-]+";
    private static final String DEF_FORAFILE = "https?://(?:www\\.)?forafile\\.com/(?:embed-|f/)[a-zA-Z0-9-]+";
    private static final String DEF_GOODSTREAM = "https?://goodstream\\.[^/]+/(?:embed-[^/]+\\.html|d/[^/]+)";
    private static final String DEF_KRAKENFILES = "https?://(?:www\\.)?krakenfiles\\.(?:com|org)/(?:view/|embed-video/)[a-zA-Z0-9_-]+";
    private static final String DEF_LULUSTREAM = "https?://(?:www\\.)?lulu\\w*\\.\\w+/(?:e/|)[a-zA-Z0-9]+";
    private static final String DEF_MEGATUK = "https?://(?:w\\.)?(megatukmax|megamax)\\.xyz/iframe/[a-zA-Z0-9]+";
    private static final String DEF_MIXDROP = "https?://(?:www\\.)?(?:mixdrop|mxdrop|mdy48)\\.[a-z]+/[ef]/([a-zA-Z0-9]+)";
    private static final String DEF_MP4UPLOAD = "https?://(?:www\\.)?mp4upload\\.[a-z]+/(?:embed-|)[a-zA-Z0-9]+(?:\\.html|)";
    private static final String DEF_ODYSEE = "https?://(?:www\\.)?odysee\\.com/(@[^/]+/[^:]+:[a-z0-9]+|[^:]+:[a-z0-9]+)";
    private static final String DEF_SAVEFILES = "https?://(?:www\\.)?savefiles\\.com/(?:e|v|d)/[a-zA-Z0-9_-]+";
    private static final String DEF_STREAMHG = "https?://(www\\.)?(streamhg|haxloppd|hgplaycdn|davioad|auvexiug|guxhag|ahvsh|gorillavid)\\.com/e/[a-zA-Z0-9]+";
    private static final String DEF_THEYTUBE = "https?://(?:www\\.)?they\\.tube/(?:e/|embed-)[a-zA-Z0-9]+(?:\\.html)?";
    private static final String DEF_UQLOAD = "https?://(?:www\\.)?uqload\\.[a-z]+/embed-([a-zA-Z0-9]+)\\.html";
    private static final String DEF_VIDEA = "https?://(?:videa\\.hu/videok/[^\\s]+)";
    private static final String DEF_VIDGUARD = "https?://(?:www\\.)?(listeamed|vembed|vidguard)\\.(?:com|net|to)/(?:e|d|v)/[a-zA-Z0-9]+";
    private static final String DEF_VIDTUBE = "https?://(?:www\\.)?vidtube\\.[a-z]+/(?:embed-|)[a-zA-Z0-9]+(?:\\.html|)";
    private static final String DEF_VK = "https?://(?:(?:m|new)\\.)?vk(?:video\\.ru|\\.com)/(?:video_ext\\.php\\?|video|clip)(?:.*oid=)?[-0-9]+.*";
    public static final String KEY_DARKIBOX = "darkibox";
    public static final String KEY_DOODSTREAM = "doodstream";
    public static final String KEY_EARNVIDS = "earnvids";
    public static final String KEY_FIRESTREAM = "firestream";
    public static final String KEY_FORAFILE = "forafile";
    public static final String KEY_GOODSTREAM = "goodstream";
    public static final String KEY_KRAKENFILES = "krakenfiles";
    public static final String KEY_LULUSTREAM = "lulustream";
    public static final String KEY_MEGATUK = "megatuk";
    public static final String KEY_MIXDROP = "mixdrop";
    public static final String KEY_MP4UPLOAD = "mp4upload";
    public static final String KEY_ODYSEE = "odysee";
    public static final String KEY_SAVEFILES = "savefiles";
    public static final String KEY_STREAMHG = "streamhg";
    public static final String KEY_THEYTUBE = "theytube";
    public static final String KEY_UQLOAD = "uqload";
    public static final String KEY_VIDEA = "videa";
    public static final String KEY_VIDGUARD = "vidguard";
    public static final String KEY_VIDTUBE = "vidtube";
    public static final String KEY_VK = "vk";
    private static final String PREF_NAME = "server_patterns_config";

    public static Pattern getPattern(Context context, String key) {
        String defaultRegex = getDefaultRegex(key);
        if (context == null) {
            return Pattern.compile(defaultRegex, 2);
        }
        try {
            return Pattern.compile(context.getSharedPreferences(PREF_NAME, 0).getString(key, defaultRegex), 2);
        } catch (Exception unused) {
            return Pattern.compile(defaultRegex, 2);
        }
    }

    public static void savePatternsFromFirebase(Context context, String jsonString) {
        if (context == null || jsonString == null || jsonString.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREF_NAME, 0).edit();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!strOptString.isEmpty()) {
                    editorEdit.putString(next, strOptString);
                }
            }
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static String getDefaultRegex(String key) {
        key.hashCode();
        byte b = -1;
        switch (key.hashCode()) {
            case -1655716142:
                if (key.equals(KEY_LULUSTREAM)) {
                    b = 0;
                }
                break;
            case -1021060977:
                if (key.equals(KEY_ODYSEE)) {
                    b = 1;
                }
                break;
            case -837671550:
                if (key.equals(KEY_UQLOAD)) {
                    b = 2;
                }
                break;
            case -807341478:
                if (key.equals(KEY_EARNVIDS)) {
                    b = 3;
                }
                break;
            case 3765:
                if (key.equals(KEY_VK)) {
                    b = 4;
                }
                break;
            case 112202861:
                if (key.equals(KEY_VIDEA)) {
                    b = 5;
                }
                break;
            case 190275354:
                if (key.equals(KEY_SAVEFILES)) {
                    b = 6;
                }
                break;
            case 289752374:
                if (key.equals(KEY_FIRESTREAM)) {
                    b = 7;
                }
                break;
            case 312446589:
                if (key.equals(KEY_GOODSTREAM)) {
                    b = 8;
                }
                break;
            case 453236245:
                if (key.equals(KEY_VIDTUBE)) {
                    b = 9;
                }
                break;
            case 463136308:
                if (key.equals(KEY_FORAFILE)) {
                    b = 10;
                }
                break;
            case 544144434:
                if (key.equals(KEY_MP4UPLOAD)) {
                    b = Ascii.VT;
                }
                break;
            case 901987104:
                if (key.equals(KEY_DOODSTREAM)) {
                    b = Ascii.FF;
                }
                break;
            case 943325272:
                if (key.equals(KEY_MEGATUK)) {
                    b = Ascii.CR;
                }
                break;
            case 1034950269:
                if (key.equals(KEY_KRAKENFILES)) {
                    b = Ascii.SO;
                }
                break;
            case 1073629003:
                if (key.equals(KEY_MIXDROP)) {
                    b = Ascii.SI;
                }
                break;
            case 1120499884:
                if (key.equals(KEY_THEYTUBE)) {
                    b = 16;
                }
                break;
            case 1153415476:
                if (key.equals(KEY_VIDGUARD)) {
                    b = 17;
                }
                break;
            case 1741651256:
                if (key.equals(KEY_DARKIBOX)) {
                    b = Ascii.DC2;
                }
                break;
            case 1790934143:
                if (key.equals(KEY_STREAMHG)) {
                    b = 19;
                }
                break;
        }
        switch (b) {
            case 0:
                return DEF_LULUSTREAM;
            case 1:
                return DEF_ODYSEE;
            case 2:
                return DEF_UQLOAD;
            case 3:
                return DEF_EARNVIDS;
            case 4:
                return DEF_VK;
            case 5:
                return DEF_VIDEA;
            case 6:
                return DEF_SAVEFILES;
            case 7:
                return DEF_FIRESTREAM;
            case 8:
                return DEF_GOODSTREAM;
            case 9:
                return DEF_VIDTUBE;
            case 10:
                return DEF_FORAFILE;
            case 11:
                return DEF_MP4UPLOAD;
            case 12:
                return DEF_DOODSTREAM;
            case 13:
                return DEF_MEGATUK;
            case 14:
                return DEF_KRAKENFILES;
            case 15:
                return DEF_MIXDROP;
            case 16:
                return DEF_THEYTUBE;
            case 17:
                return DEF_VIDGUARD;
            case 18:
                return DEF_DARKIBOX;
            case 19:
                return DEF_STREAMHG;
            default:
                return "";
        }
    }
}

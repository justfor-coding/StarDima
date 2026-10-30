package com.stardima.extractor.model;

import androidx.media3.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes3.dex */
public class VideoQuality {
    public static final String AUTO = "Auto";
    public static final String P1080 = "1080p";
    public static final String P144 = "144p";
    public static final String P1440 = "1440p";
    public static final String P2160 = "4K";
    public static final String P240 = "240p";
    public static final String P360 = "360p";
    public static final String P480 = "480p";
    public static final String P720 = "720p";
    public static final String UNKNOWN = "Unknown";

    public static String getStringByInt(int quality) {
        if (quality == 0) {
            return AUTO;
        }
        if (quality == 144) {
            return P144;
        }
        if (quality == 240) {
            return P240;
        }
        if (quality == 360) {
            return P360;
        }
        if (quality == 480) {
            return P480;
        }
        if (quality == 720) {
            return P720;
        }
        if (quality == 1080) {
            return P1080;
        }
        if (quality == 1440) {
            return P1440;
        }
        if (quality == 2160) {
            return P2160;
        }
        return UNKNOWN;
    }

    public static int getIntByString(String quality) {
        if (quality == null) {
            return -1;
        }
        String lowerCase = quality.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "4k":
                return 2160;
            case "144p":
                return 144;
            case "240p":
                return PsExtractor.VIDEO_STREAM_MASK;
            case "360p":
                return 360;
            case "480p":
                return 480;
            case "720p":
                return 720;
            case "auto":
                return 0;
            case "1080p":
                return 1080;
            case "1440p":
                return 2592000;
            default:
                return -1;
        }
    }
}

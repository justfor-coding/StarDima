package com.stardima.extractor.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class PatternUtils {
    public static String singleMatch(String string, String regex) {
        Matcher matcher = Pattern.compile(regex).matcher(string);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}

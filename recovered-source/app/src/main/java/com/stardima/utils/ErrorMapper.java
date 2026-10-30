package com.stardima.utils;

import androidx.webkit.ProxyConfig;

/* JADX INFO: loaded from: classes3.dex */
public class ErrorMapper {
    public static String getFriendlyError(Throwable t) {
        if (t == null) {
            return "عذراً، حدث خطأ غير متوقع. يرجى المحاولة لاحقاً.";
        }
        String lowerCase = t.getMessage() != null ? t.getMessage().toLowerCase() : "";
        if (lowerCase.contains(ProxyConfig.MATCH_HTTP) || lowerCase.contains("https") || lowerCase.contains("://")) {
            return "حدث خطأ في الاتصال بالخادم الخارجي. يرجى المحاولة لاحقاً.";
        }
        if (lowerCase.contains("timeout") || lowerCase.contains("timed out")) {
            return "انتهت مهلة الاتصال. يرجى التأكد من استقرار الإنترنت والمحاولة مجدداً.";
        }
        if (lowerCase.contains("network") || lowerCase.contains("connectivity") || lowerCase.contains("unable to resolve host")) {
            return "يبدو أنك لست متصلاً بالإنترنت. يرجى التحقق من اتصالك.";
        }
        if (lowerCase.contains("404")) {
            return "عذراً، المحتوى المطلوب غير متوفر حالياً.";
        }
        if (lowerCase.contains("500") || lowerCase.contains("502") || lowerCase.contains("503")) {
            return "خوادم ستارديما تواجه ضغطاً حالياً. يرجى المحاولة بعد قليل.";
        }
        if (lowerCase.contains("401") || lowerCase.contains("unauthorized")) {
            return "انتهت صلاحية الجلسة. يرجى تسجيل الخروج والولوج مجدداً.";
        }
        if (lowerCase.contains("403")) {
            return "ليس لديك صلاحية الوصول لهذا المحتوى.";
        }
        return "عذراً، واجهنا مشكلة في جلب البيانات. حاول مرة أخرى لاحقاً.";
    }

    public static String getFriendlyError(String technicalError) {
        if (technicalError == null || technicalError.isEmpty()) {
            return "عذراً، حدث خطأ غير متوقع.";
        }
        String lowerCase = technicalError.toLowerCase();
        if (lowerCase.contains("extractor not initialized")) {
            return "جاري تحضير نظام التشغيل... يرجى الانتظار ثوانٍ والمحاولة مجدداً.";
        }
        if (lowerCase.contains("no video links found") || lowerCase.contains("empty")) {
            return "عذراً، لم نتمكن من العثور على روابط صالحة لهذا السيرفر حالياً. جرب سيرفر آخر.";
        }
        if (lowerCase.contains("failed to decode") || lowerCase.contains("malformed")) {
            return "حدث خطأ في معالجة الرابط. يرجى المحاولة مرة أخرى.";
        }
        if (lowerCase.contains("connection error") || lowerCase.contains("network error")) {
            return "فشل الاتصال بالخادم. يرجى التأكد من اتصال الإنترنت لديك.";
        }
        if (lowerCase.contains("token expired") || lowerCase.contains("auth error")) {
            return "يجب تسجيل الدخول مرة أخرى لمتابعة هذه العملية.";
        }
        if (lowerCase.contains("daily limit reached")) {
            return "⚠️ تم تجاوز الحد اليومي للتحميل! اشترك في VIP للتحميل غير المحدود.";
        }
        if (lowerCase.contains("missing player")) {
            return "لم يتم العثور على مشغل فيديو متوافق. يرجى تثبيت المشغل الرسمي.";
        }
        if (lowerCase.contains(ProxyConfig.MATCH_HTTP) || lowerCase.contains("https") || lowerCase.contains("://")) {
            return "حدث خطأ في جلب الرابط الخارجي. يرجى المحاولة لاحقاً.";
        }
        return "حدث خطأ غير متوقع. يرجى المحاولة لاحقاً.";
    }
}

package com.stardima.network;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        try {
            return chain.proceed(chain.request());
        } catch (ConnectException unused) {
            throw new UserFriendlyException("الخادم غير متاح حالياً، حاول مرة أخرى بعد قليل.");
        } catch (SocketTimeoutException unused2) {
            throw new UserFriendlyException("انتهت مهلة الاتصال بالخادم، يرجى المحاولة مرة أخرى.");
        } catch (UnknownHostException unused3) {
            throw new UserFriendlyException("تعذر الوصول إلى الخادم، يرجى التحقق من اتصال الإنترنت والمحاولة لاحقاً.");
        } catch (SSLHandshakeException unused4) {
            throw new UserFriendlyException("فشل التحقق من أمان الاتصال بالخادم.");
        } catch (SSLException unused5) {
            throw new UserFriendlyException("حدث خطأ أثناء إنشاء اتصال آمن.");
        } catch (IOException unused6) {
            throw new UserFriendlyException("تعذر إكمال الطلب، يرجى المحاولة لاحقاً.");
        } catch (Exception unused7) {
            throw new UserFriendlyException("حدث خطأ غير متوقع، يرجى إعادة المحاولة.");
        }
    }
}

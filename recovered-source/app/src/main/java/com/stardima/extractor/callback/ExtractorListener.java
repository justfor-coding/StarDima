package com.stardima.extractor.callback;

/* JADX INFO: loaded from: classes3.dex */
public interface ExtractorListener<T> {
    void onError(String errorMessage);

    void onLoading();

    void onSuccess(T result);
}

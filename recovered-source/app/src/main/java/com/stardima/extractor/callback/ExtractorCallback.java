package com.stardima.extractor.callback;

import com.stardima.extractor.model.ExtractorLink;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface ExtractorCallback {
    void onError(String errorMessage);

    void onLoading();

    void onSuccess(List<ExtractorLink> links);
}

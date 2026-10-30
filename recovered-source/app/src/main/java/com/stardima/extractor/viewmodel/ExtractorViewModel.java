package com.stardima.extractor.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.stardima.extractor.LinkExtractor;
import com.stardima.extractor.callback.ExtractorListener;
import com.stardima.extractor.model.ExtractorLink;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ExtractorViewModel extends AndroidViewModel {
    private final MutableLiveData<List<ExtractorLink>> downloadExtractorLinks;
    private final MutableLiveData<String> errorMessage;
    private final MutableLiveData<List<ExtractorLink>> extractorLinks;
    private final MutableLiveData<Boolean> isLoading;
    private final LinkExtractor linkExtractor;

    public ExtractorViewModel(Application application) {
        super(application);
        this.extractorLinks = new MutableLiveData<>();
        this.errorMessage = new MutableLiveData<>();
        this.downloadExtractorLinks = new MutableLiveData<>();
        this.isLoading = new MutableLiveData<>(false);
        this.linkExtractor = LinkExtractor.getInstance(application.getApplicationContext());
    }

    public MutableLiveData<List<ExtractorLink>> getExtractorLinks() {
        return this.extractorLinks;
    }

    public MutableLiveData<List<ExtractorLink>> getDownloadExtractorLinks() {
        return this.downloadExtractorLinks;
    }

    public MutableLiveData<String> getErrorMessage() {
        return this.errorMessage;
    }

    public MutableLiveData<Boolean> getIsLoading() {
        return this.isLoading;
    }

    public void extractVideoLinks(String url) {
        this.isLoading.setValue(true);
        this.linkExtractor.extractLinks(url, new ExtractorListener<List<ExtractorLink>>() { // from class: com.stardima.extractor.viewmodel.ExtractorViewModel.1
            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onLoading() {
            }

            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onSuccess(List<ExtractorLink> result) {
                ExtractorViewModel.this.isLoading.setValue(false);
                ExtractorViewModel.this.extractorLinks.setValue(result);
            }

            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onError(String errorMessage) {
                ExtractorViewModel.this.isLoading.setValue(false);
                ExtractorViewModel.this.errorMessage.setValue(errorMessage);
            }
        });
    }

    public void extractVideoLinksForDownload(String url) {
        this.isLoading.setValue(true);
        this.linkExtractor.extractLinks(url, new ExtractorListener<List<ExtractorLink>>() { // from class: com.stardima.extractor.viewmodel.ExtractorViewModel.2
            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onLoading() {
            }

            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onSuccess(List<ExtractorLink> result) {
                ExtractorViewModel.this.isLoading.setValue(false);
                ExtractorViewModel.this.downloadExtractorLinks.setValue(result);
            }

            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onError(String errorMessage) {
                ExtractorViewModel.this.isLoading.setValue(false);
                ExtractorViewModel.this.errorMessage.setValue(errorMessage);
            }
        });
    }

    public void resetState() {
        this.extractorLinks.setValue(null);
        this.downloadExtractorLinks.setValue(null);
    }

    public void extractSupportedVideoLinks(String url) {
        extractVideoLinks(url);
    }
}

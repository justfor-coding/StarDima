package com.stardima.extractor.viewmodel;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public class SingleLiveEvent<T> extends MutableLiveData<T> {
    private boolean pending = false;

    @Override // androidx.lifecycle.LiveData
    public void observe(LifecycleOwner owner, final Observer<? super T> observer) {
        super.observe(owner, new Observer() { // from class: com.stardima.extractor.viewmodel.SingleLiveEvent$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1051x5fb31a97(observer, obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observe$0$com-stardima-extractor-viewmodel-SingleLiveEvent, reason: not valid java name */
    /* synthetic */ void m1051x5fb31a97(Observer observer, Object obj) {
        if (this.pending) {
            this.pending = false;
            observer.onChanged(obj);
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T value) {
        this.pending = true;
        super.setValue(value);
    }
}

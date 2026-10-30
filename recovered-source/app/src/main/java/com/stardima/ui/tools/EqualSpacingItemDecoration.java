package com.stardima.ui.tools;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class EqualSpacingItemDecoration extends RecyclerView.ItemDecoration {
    private final int spacing;

    public EqualSpacingItemDecoration(int spacing) {
        this.spacing = spacing;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int i = this.spacing / 2;
        outRect.top = i;
        outRect.bottom = i;
        outRect.left = i;
        outRect.right = i;
    }
}

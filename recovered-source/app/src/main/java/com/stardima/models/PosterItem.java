package com.stardima.models;

import com.stardima.ui.tools.SpannedGridLayoutManager;

/* JADX INFO: loaded from: classes3.dex */
public class PosterItem {
    private final int drawableId;
    private final LayoutType layoutType;

    public enum LayoutType {
        FULL_WIDTH_FEATURED(new SpannedGridLayoutManager.SpanInfo(2, 2)),
        TALL(new SpannedGridLayoutManager.SpanInfo(1, 2)),
        SQUARE(new SpannedGridLayoutManager.SpanInfo(1, 1));

        private final SpannedGridLayoutManager.SpanInfo spanInfo;

        LayoutType(SpannedGridLayoutManager.SpanInfo spanInfo) {
            this.spanInfo = spanInfo;
        }

        public SpannedGridLayoutManager.SpanInfo getSpanInfo() {
            return this.spanInfo;
        }
    }

    public PosterItem(int drawableId, LayoutType layoutType) {
        this.drawableId = drawableId;
        this.layoutType = layoutType;
    }

    public int getDrawableId() {
        return this.drawableId;
    }

    public LayoutType getLayoutType() {
        return this.layoutType;
    }
}

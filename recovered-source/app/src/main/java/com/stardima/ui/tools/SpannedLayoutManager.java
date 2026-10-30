package com.stardima.ui.tools;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SpannedLayoutManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004defgB#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB+\b\u0017\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0010J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003J\u001c\u0010$\u001a\u00020#2\n\u0010%\u001a\u00060&R\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0018\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\u00192\u0006\u0010.\u001a\u00020+H\u0016J$\u00101\u001a\u00020#2\f\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u0001032\f\u00104\u001a\b\u0012\u0002\b\u0003\u0018\u000103H\u0016J\b\u00105\u001a\u00020\u0019H\u0016J\b\u00106\u001a\u00020\u0019H\u0016J$\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\n\u0010%\u001a\u00060&R\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020\u0005H\u0016J \u0010;\u001a\u00020#2\u0006\u0010<\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0005H\u0016J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010?\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u0005H\u0016J\u001c\u0010C\u001a\u00020#2\n\u0010%\u001a\u00060&R\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010D\u001a\u00020E2\u0006\u0010B\u001a\u00020\u0005H\u0002J\u0018\u0010F\u001a\u00020#2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0005H\u0002J\u0010\u0010H\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0005H\u0002J\u0010\u0010L\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005H\u0002J\u0010\u0010M\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005H\u0002J\u0018\u0010N\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J,\u0010O\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00052\n\u0010%\u001a\u00060&R\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J$\u0010Q\u001a\u00020#2\u0006\u0010G\u001a\u00020\u00052\n\u0010%\u001a\u00060&R\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J$\u0010R\u001a\u00020#2\n\u0010%\u001a\u00060&R\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010P\u001a\u00020\u0005H\u0002J\b\u0010S\u001a\u00020#H\u0002J\b\u0010T\u001a\u00020#H\u0002J\b\u0010U\u001a\u00020#H\u0002J\b\u0010X\u001a\u00020#H\u0002J \u0010Y\u001a\u00020#2\u0006\u0010Z\u001a\u00020A2\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u0005H\u0002J \u0010]\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u00052\u0006\u0010_\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u0005H\u0002J\u0012\u0010a\u001a\u00020#2\b\u0010b\u001a\u0004\u0018\u00010cH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010V\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010K¨\u0006h"}, d2 = {"Lcom/stardima/ui/tools/SpannedLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "spanLookup", "Lcom/stardima/ui/tools/SpannedLayoutManager$GridSpanLookup;", "columns", "", "cellAspectRatio", "", "<init>", "(Lcom/stardima/ui/tools/SpannedLayoutManager$GridSpanLookup;IF)V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "cellHeight", "cellBorders", "", "firstVisibleItemPosition", "lastVisiblePosition", "firstVisibleRow", "lastVisibleRow", "forceClearOffsets", "", "cells", "Landroid/util/SparseArray;", "Lcom/stardima/ui/tools/SpannedLayoutManager$GridCell;", "firstChildPositionForRow", "", "totalRows", "itemDecorationInsets", "Landroid/graphics/Rect;", "setSpanLookup", "", "onLayoutChildren", "recycler", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "generateDefaultLayoutParams", "Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "generateLayoutParams", "c", "lp", "Landroid/view/ViewGroup$LayoutParams;", "checkLayoutParams", "onAdapterChanged", "oldAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "newAdapter", "supportsPredictiveItemAnimations", "canScrollVertically", "scrollVerticallyBy", "dy", "scrollToPosition", "positionArg", "smoothScrollToPosition", "recyclerView", "computeVerticalScrollRange", "computeVerticalScrollExtent", "computeVerticalScrollOffset", "findViewByPosition", "Landroid/view/View;", "position", "calculateCellPositions", "getSpanInfoFromAttachedView", "Lcom/stardima/ui/tools/SpannedLayoutManager$SpanInfo;", "recordSpannedRowStartPosition", "rowIndex", "getRowIndex", "spannedRowCount", "getSpannedRowCount", "()I", "getNextSpannedRow", "getFirstPositionInSpannedRow", "getLastPositionInSpannedRow", "layoutRow", "startTop", "recycleRow", "layoutDisappearingViews", "calculateWindowSize", "reset", "resetVisibleItemTracking", "minimumFirstVisibleRow", "getMinimumFirstVisibleRow", "calculateCellBorders", "measureChildWithDecorationsAndMargin", "child", "widthSpecArg", "heightSpecArg", "updateSpecWithExtra", "spec", "startInset", "endInset", "parseAspectRatio", "aspect", "", "GridSpanLookup", "SpanInfo", "LayoutParams", "GridCell", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpannedLayoutManager extends RecyclerView.LayoutManager {
    private float cellAspectRatio;
    private int[] cellBorders;
    private int cellHeight;
    private SparseArray<GridCell> cells;
    private int columns;
    private List<Integer> firstChildPositionForRow;
    private int firstVisibleItemPosition;
    private int firstVisibleRow;
    private boolean forceClearOffsets;
    private final Rect itemDecorationInsets;
    private int lastVisiblePosition;
    private int lastVisibleRow;
    private GridSpanLookup spanLookup;
    private int totalRows;

    /* JADX INFO: compiled from: SpannedLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/stardima/ui/tools/SpannedLayoutManager$GridSpanLookup;", "", "getSpanInfo", "Lcom/stardima/ui/tools/SpannedLayoutManager$SpanInfo;", "position", "", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface GridSpanLookup {
        SpanInfo getSpanInfo(int position);
    }

    private final void layoutDisappearingViews(RecyclerView.Recycler recycler, RecyclerView.State state, int startTop) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    public SpannedLayoutManager(GridSpanLookup gridSpanLookup, int i, float f) {
        this.columns = 1;
        this.cellAspectRatio = 1.0f;
        this.cellBorders = new int[0];
        this.itemDecorationInsets = new Rect();
        this.spanLookup = gridSpanLookup;
        this.columns = i;
        this.cellAspectRatio = f;
        setAutoMeasureEnabled(true);
    }

    public SpannedLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.columns = 1;
        this.cellAspectRatio = 1.0f;
        this.cellBorders = new int[0];
        this.itemDecorationInsets = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SpannedGridLayoutManager, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.columns = typedArrayObtainStyledAttributes.getInt(2, 1);
        parseAspectRatio(typedArrayObtainStyledAttributes.getString(1));
        typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.recycle();
        setAutoMeasureEnabled(true);
    }

    public final void setSpanLookup(GridSpanLookup spanLookup) {
        Intrinsics.checkNotNullParameter(spanLookup, "spanLookup");
        this.spanLookup = spanLookup;
    }

    /* JADX INFO: compiled from: SpannedLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/stardima/ui/tools/SpannedLayoutManager$SpanInfo;", "", "columnSpan", "", "rowSpan", "<init>", "(II)V", "getColumnSpan", "()I", "setColumnSpan", "(I)V", "getRowSpan", "setRowSpan", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SpanInfo {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final SpanInfo SINGLE_CELL = new SpanInfo(1, 1);
        private int columnSpan;
        private int rowSpan;

        /* JADX INFO: compiled from: SpannedLayoutManager.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/stardima/ui/tools/SpannedLayoutManager$SpanInfo$Companion;", "", "<init>", "()V", "SINGLE_CELL", "Lcom/stardima/ui/tools/SpannedLayoutManager$SpanInfo;", "getSINGLE_CELL", "()Lcom/stardima/ui/tools/SpannedLayoutManager$SpanInfo;", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SpanInfo getSINGLE_CELL() {
                return SpanInfo.SINGLE_CELL;
            }
        }

        public SpanInfo(int i, int i2) {
            this.columnSpan = i;
            this.rowSpan = i2;
        }

        public final int getColumnSpan() {
            return this.columnSpan;
        }

        public final int getRowSpan() {
            return this.rowSpan;
        }

        public final void setColumnSpan(int i) {
            this.columnSpan = i;
        }

        public final void setRowSpan(int i) {
            this.rowSpan = i;
        }
    }

    /* JADX INFO: compiled from: SpannedLayoutManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0006\u0010\u000eB\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0006\u0010\u0010B\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/stardima/ui/tools/SpannedLayoutManager$LayoutParams;", "Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "c", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "width", "", "height", "(II)V", "source", "Landroid/view/ViewGroup$MarginLayoutParams;", "(Landroid/view/ViewGroup$MarginLayoutParams;)V", "Landroid/view/ViewGroup$LayoutParams;", "(Landroid/view/ViewGroup$LayoutParams;)V", "(Landroidx/recyclerview/widget/RecyclerView$LayoutParams;)V", "columnSpan", "getColumnSpan", "()I", "setColumnSpan", "(I)V", "rowSpan", "getRowSpan", "setRowSpan", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutParams extends RecyclerView.LayoutParams {
        private int columnSpan;
        private int rowSpan;

        public final int getColumnSpan() {
            return this.columnSpan;
        }

        public final void setColumnSpan(int i) {
            this.columnSpan = i;
        }

        public final int getRowSpan() {
            return this.rowSpan;
        }

        public final void setRowSpan(int i) {
            this.rowSpan = i;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        calculateWindowSize();
        calculateCellPositions(recycler, state);
        int decoratedTop = 0;
        if (state.getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            this.firstVisibleRow = 0;
            resetVisibleItemTracking();
            return;
        }
        int paddingTop = getPaddingTop();
        if (this.forceClearOffsets) {
            paddingTop = -(this.firstVisibleRow * this.cellHeight);
            this.forceClearOffsets = false;
        } else if (getChildCount() != 0) {
            View childAt = getChildAt(0);
            Intrinsics.checkNotNull(childAt);
            decoratedTop = getDecoratedTop(childAt);
            paddingTop = decoratedTop - (this.firstVisibleRow * this.cellHeight);
            resetVisibleItemTracking();
        }
        detachAndScrapAttachedViews(recycler);
        int nextSpannedRow = this.firstVisibleRow;
        int height = getHeight() - decoratedTop;
        int itemCount = state.getItemCount() - 1;
        while (height > 0 && this.lastVisiblePosition < itemCount) {
            height -= layoutRow(nextSpannedRow, paddingTop, recycler, state);
            nextSpannedRow = getNextSpannedRow(nextSpannedRow);
        }
        layoutDisappearingViews(recycler, state, paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context c, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new LayoutParams(c, attrs);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) lp);
        }
        return new LayoutParams(lp);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        return lp instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter oldAdapter, RecyclerView.Adapter newAdapter) {
        removeAllViews();
        reset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() == 0 || dy == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt);
        int decoratedTop = getDecoratedTop(childAt);
        if (dy < 0) {
            if (this.firstVisibleRow == 0) {
                dy = Math.max(dy, -(getPaddingTop() - decoratedTop));
            }
            if (decoratedTop - dy >= 0 && (i3 = (i2 = this.firstVisibleRow) - 1) >= 0) {
                layoutRow(i3, decoratedTop - (i2 * this.cellHeight), recycler, state);
            }
            View childAt2 = getChildAt(getFirstPositionInSpannedRow(this.lastVisibleRow) - this.firstVisibleItemPosition);
            Intrinsics.checkNotNull(childAt2);
            if (getDecoratedTop(childAt2) - dy > getHeight()) {
                recycleRow(this.lastVisibleRow, recycler, state);
            }
        } else {
            View childAt3 = getChildAt(getChildCount() - 1);
            Intrinsics.checkNotNull(childAt3);
            int decoratedBottom = getDecoratedBottom(childAt3);
            if (this.lastVisiblePosition == getItemCount() - 1) {
                dy = Math.min(dy, Math.max((decoratedBottom - getHeight()) + getPaddingBottom(), 0));
            }
            if (decoratedBottom - dy < getHeight() && (i = this.lastVisibleRow + 1) < getSpannedRowCount()) {
                layoutRow(i, decoratedTop - (this.firstVisibleRow * this.cellHeight), recycler, state);
            }
            View childAt4 = getChildAt(getLastPositionInSpannedRow(this.firstVisibleRow, state) - this.firstVisibleItemPosition);
            Intrinsics.checkNotNull(childAt4);
            if (getDecoratedBottom(childAt4) - dy < 0) {
                recycleRow(this.firstVisibleRow, recycler, state);
            }
        }
        offsetChildrenVertical(-dy);
        return dy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int positionArg) {
        if (positionArg >= getItemCount()) {
            positionArg = getItemCount() - 1;
        }
        this.firstVisibleRow = getRowIndex(positionArg);
        resetVisibleItemTracking();
        this.forceClearOffsets = true;
        removeAllViews();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int positionArg) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        if (positionArg >= getItemCount()) {
            positionArg = getItemCount() - 1;
        }
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.stardima.ui.tools.SpannedLayoutManager$smoothScrollToPosition$scroller$1
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public PointF computeScrollVectorForPosition(int targetPosition) {
                return new PointF(0.0f, (getRowIndex(targetPosition) - firstVisibleRow) * cellHeight);
            }
        };
        linearSmoothScroller.setTargetPosition(positionArg);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return (getSpannedRowCount() * this.cellHeight) + getPaddingTop() + getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() == 0) {
            return 0;
        }
        int paddingTop = getPaddingTop() + (this.firstVisibleRow * this.cellHeight);
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt);
        return paddingTop - getDecoratedTop(childAt);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int position) {
        int i = this.firstVisibleItemPosition;
        if (position < i || position > this.lastVisiblePosition) {
            return null;
        }
        return getChildAt(position - i);
    }

    /* JADX INFO: compiled from: SpannedLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/stardima/ui/tools/SpannedLayoutManager$GridCell;", "", "row", "", "rowSpan", "column", "columnSpan", "<init>", "(IIII)V", "getRow", "()I", "getRowSpan", "getColumn", "getColumnSpan", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class GridCell {
        private final int column;
        private final int columnSpan;
        private final int row;
        private final int rowSpan;

        public GridCell(int i, int i2, int i3, int i4) {
            this.row = i;
            this.rowSpan = i2;
            this.column = i3;
            this.columnSpan = i4;
        }

        public final int getColumn() {
            return this.column;
        }

        public final int getColumnSpan() {
            return this.columnSpan;
        }

        public final int getRow() {
            return this.row;
        }

        public final int getRowSpan() {
            return this.rowSpan;
        }
    }

    private final void calculateCellPositions(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        SpanInfo spanInfoFromAttachedView;
        int itemCount = state.getItemCount();
        this.cells = new SparseArray<>(itemCount);
        this.firstChildPositionForRow = new ArrayList();
        recordSpannedRowStartPosition(0, 0);
        int i2 = this.columns;
        int[] iArr = new int[i2];
        int i3 = 0;
        int columnSpan = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i3 >= itemCount) {
                break;
            }
            int iConvertPreLayoutPositionToPostLayout = recycler.convertPreLayoutPositionToPostLayout(i3);
            if (iConvertPreLayoutPositionToPostLayout != -1) {
                GridSpanLookup gridSpanLookup = this.spanLookup;
                Intrinsics.checkNotNull(gridSpanLookup);
                spanInfoFromAttachedView = gridSpanLookup.getSpanInfo(iConvertPreLayoutPositionToPostLayout);
            } else {
                spanInfoFromAttachedView = getSpanInfoFromAttachedView(i3);
            }
            int columnSpan2 = spanInfoFromAttachedView.getColumnSpan();
            int i5 = this.columns;
            if (columnSpan2 > i5) {
                spanInfoFromAttachedView.setColumnSpan(i5);
            }
            if (spanInfoFromAttachedView.getColumnSpan() + columnSpan > this.columns) {
                i4++;
                recordSpannedRowStartPosition(i4, i3);
                columnSpan = 0;
            }
            while (iArr[columnSpan] > i4) {
                columnSpan++;
                if (spanInfoFromAttachedView.getColumnSpan() + columnSpan > this.columns) {
                    i4++;
                    recordSpannedRowStartPosition(i4, i3);
                    columnSpan = 0;
                }
            }
            SparseArray<GridCell> sparseArray = this.cells;
            Intrinsics.checkNotNull(sparseArray);
            sparseArray.put(i3, new GridCell(i4, spanInfoFromAttachedView.getRowSpan(), columnSpan, spanInfoFromAttachedView.getColumnSpan()));
            int columnSpan3 = spanInfoFromAttachedView.getColumnSpan();
            for (int i6 = 0; i6 < columnSpan3; i6++) {
                iArr[columnSpan + i6] = spanInfoFromAttachedView.getRowSpan() + i4;
            }
            if (spanInfoFromAttachedView.getRowSpan() > 1) {
                int firstPositionInSpannedRow = getFirstPositionInSpannedRow(i4);
                int rowSpan = spanInfoFromAttachedView.getRowSpan();
                while (i < rowSpan) {
                    recordSpannedRowStartPosition(i4 + i, firstPositionInSpannedRow);
                    i++;
                }
            }
            columnSpan += spanInfoFromAttachedView.getColumnSpan();
            i3++;
        }
        this.totalRows = iArr[0];
        while (i < i2) {
            int i7 = iArr[i];
            if (i7 > this.totalRows) {
                this.totalRows = i7;
            }
            i++;
        }
    }

    private final SpanInfo getSpanInfoFromAttachedView(int position) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            if (position == getPosition(childAt)) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.stardima.ui.tools.SpannedLayoutManager.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                return new SpanInfo(layoutParams2.getColumnSpan(), layoutParams2.getRowSpan());
            }
        }
        return SpanInfo.INSTANCE.getSINGLE_CELL();
    }

    private final void recordSpannedRowStartPosition(int rowIndex, int position) {
        if (getSpannedRowCount() < rowIndex + 1) {
            List<Integer> list = this.firstChildPositionForRow;
            Intrinsics.checkNotNull(list);
            list.add(Integer.valueOf(position));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRowIndex(int position) {
        SparseArray<GridCell> sparseArray = this.cells;
        Intrinsics.checkNotNull(sparseArray);
        if (position >= sparseArray.size()) {
            return -1;
        }
        SparseArray<GridCell> sparseArray2 = this.cells;
        Intrinsics.checkNotNull(sparseArray2);
        return sparseArray2.get(position).getRow();
    }

    private final int getSpannedRowCount() {
        List<Integer> list = this.firstChildPositionForRow;
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    private final int getNextSpannedRow(int rowIndex) {
        int firstPositionInSpannedRow = getFirstPositionInSpannedRow(rowIndex);
        do {
            rowIndex++;
            if (rowIndex >= getSpannedRowCount()) {
                break;
            }
        } while (getFirstPositionInSpannedRow(rowIndex) == firstPositionInSpannedRow);
        return rowIndex;
    }

    private final int getFirstPositionInSpannedRow(int rowIndex) {
        List<Integer> list = this.firstChildPositionForRow;
        Intrinsics.checkNotNull(list);
        return list.get(rowIndex).intValue();
    }

    private final int getLastPositionInSpannedRow(int rowIndex, RecyclerView.State state) {
        int nextSpannedRow = getNextSpannedRow(rowIndex);
        return (nextSpannedRow != getSpannedRowCount() ? getFirstPositionInSpannedRow(nextSpannedRow) : state.getItemCount()) - 1;
    }

    private final int layoutRow(int rowIndex, int startTop, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int firstPositionInSpannedRow = getFirstPositionInSpannedRow(rowIndex);
        int lastPositionInSpannedRow = getLastPositionInSpannedRow(rowIndex, state);
        int childCount = rowIndex < this.firstVisibleRow ? 0 : getChildCount();
        int i = firstPositionInSpannedRow;
        boolean z = false;
        while (i <= lastPositionInSpannedRow) {
            boolean z2 = z;
            View viewForPosition = recycler.getViewForPosition(i);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            ViewGroup.LayoutParams layoutParams = viewForPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.stardima.ui.tools.SpannedLayoutManager.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            boolean zIsItemRemoved = z2 | layoutParams2.isItemRemoved();
            SparseArray<GridCell> sparseArray = this.cells;
            Intrinsics.checkNotNull(sparseArray);
            GridCell gridCell = sparseArray.get(i);
            addView(viewForPosition, childCount);
            measureChildWithDecorationsAndMargin(viewForPosition, RecyclerView.LayoutManager.getChildMeasureSpec(this.cellBorders[gridCell.getColumn() + gridCell.getColumnSpan()] - this.cellBorders[gridCell.getColumn()], 1073741824, 0, layoutParams2.width, false), RecyclerView.LayoutManager.getChildMeasureSpec(gridCell.getRowSpan() * this.cellHeight, 1073741824, 0, layoutParams2.height, true));
            int i2 = this.cellBorders[gridCell.getColumn()] + layoutParams2.leftMargin;
            int row = startTop + (gridCell.getRow() * this.cellHeight) + layoutParams2.topMargin;
            layoutDecorated(viewForPosition, i2, row, getDecoratedMeasuredWidth(viewForPosition) + i2, getDecoratedMeasuredHeight(viewForPosition) + row);
            layoutParams2.setColumnSpan(gridCell.getColumnSpan());
            layoutParams2.setRowSpan(gridCell.getRowSpan());
            i++;
            childCount++;
            z = zIsItemRemoved;
        }
        boolean z3 = z;
        if (firstPositionInSpannedRow < this.firstVisibleItemPosition) {
            this.firstVisibleItemPosition = firstPositionInSpannedRow;
            this.firstVisibleRow = getRowIndex(firstPositionInSpannedRow);
        }
        if (lastPositionInSpannedRow > this.lastVisiblePosition) {
            this.lastVisiblePosition = lastPositionInSpannedRow;
            this.lastVisibleRow = getRowIndex(lastPositionInSpannedRow);
        }
        if (z3) {
            return 0;
        }
        SparseArray<GridCell> sparseArray2 = this.cells;
        Intrinsics.checkNotNull(sparseArray2);
        GridCell gridCell2 = sparseArray2.get(firstPositionInSpannedRow);
        SparseArray<GridCell> sparseArray3 = this.cells;
        Intrinsics.checkNotNull(sparseArray3);
        GridCell gridCell3 = sparseArray3.get(lastPositionInSpannedRow);
        return ((gridCell3.getRow() + gridCell3.getRowSpan()) - gridCell2.getRow()) * this.cellHeight;
    }

    private final void recycleRow(int rowIndex, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int firstPositionInSpannedRow = getFirstPositionInSpannedRow(rowIndex);
        int lastPositionInSpannedRow = getLastPositionInSpannedRow(rowIndex, state);
        for (int i = lastPositionInSpannedRow; i >= firstPositionInSpannedRow; i--) {
            removeAndRecycleViewAt(i - this.firstVisibleItemPosition, recycler);
        }
        if (rowIndex == this.firstVisibleRow) {
            int i2 = lastPositionInSpannedRow + 1;
            this.firstVisibleItemPosition = i2;
            this.firstVisibleRow = getRowIndex(i2);
        }
        if (rowIndex == this.lastVisibleRow) {
            int i3 = firstPositionInSpannedRow - 1;
            this.lastVisiblePosition = i3;
            this.lastVisibleRow = getRowIndex(i3);
        }
    }

    private final void calculateWindowSize() {
        this.cellHeight = (int) Math.floor(((int) Math.floor(((getWidth() - getPaddingLeft()) - getPaddingRight()) / this.columns)) * (1.0f / this.cellAspectRatio));
        calculateCellBorders();
    }

    private final void reset() {
        this.cells = null;
        this.firstChildPositionForRow = null;
        this.firstVisibleItemPosition = 0;
        this.firstVisibleRow = 0;
        this.lastVisiblePosition = 0;
        this.lastVisibleRow = 0;
        this.cellHeight = 0;
        this.forceClearOffsets = false;
    }

    private final void resetVisibleItemTracking() {
        int minimumFirstVisibleRow = getMinimumFirstVisibleRow();
        if (this.firstVisibleRow > minimumFirstVisibleRow) {
            this.firstVisibleRow = minimumFirstVisibleRow;
        }
        int firstPositionInSpannedRow = getFirstPositionInSpannedRow(this.firstVisibleRow);
        this.firstVisibleItemPosition = firstPositionInSpannedRow;
        this.lastVisibleRow = this.firstVisibleRow;
        this.lastVisiblePosition = firstPositionInSpannedRow;
    }

    private final int getMinimumFirstVisibleRow() {
        int iCeil = ((int) Math.ceil(getHeight() / this.cellHeight)) + 1;
        int i = this.totalRows;
        if (i < iCeil) {
            return 0;
        }
        return getRowIndex(getFirstPositionInSpannedRow(i - iCeil));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    private final void calculateCellBorders() {
        int i;
        int i2 = 1;
        this.cellBorders = new int[this.columns + 1];
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i3 = 0;
        this.cellBorders[0] = paddingLeft;
        int i4 = this.columns;
        int i5 = width / i4;
        int i6 = width % i4;
        if (1 > i4) {
            return;
        }
        while (true) {
            i3 += i6;
            if (i3 > 0) {
                int i7 = this.columns;
                if (i7 - i3 < i6) {
                    i = i5 + 1;
                    i3 -= i7;
                } else {
                    i = i5;
                }
            } else {
                i = i5;
            }
            paddingLeft += i;
            this.cellBorders[i2] = paddingLeft;
            if (i2 == i4) {
                return;
            } else {
                i2++;
            }
        }
    }

    private final void measureChildWithDecorationsAndMargin(View child, int widthSpecArg, int heightSpecArg) {
        calculateItemDecorationsForChild(child, this.itemDecorationInsets);
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        child.measure(updateSpecWithExtra(widthSpecArg, layoutParams2.leftMargin + this.itemDecorationInsets.left, layoutParams2.rightMargin + this.itemDecorationInsets.right), updateSpecWithExtra(heightSpecArg, layoutParams2.topMargin + this.itemDecorationInsets.top, layoutParams2.bottomMargin + this.itemDecorationInsets.bottom));
    }

    private final int updateSpecWithExtra(int spec, int startInset, int endInset) {
        int mode;
        return (!(startInset == 0 && endInset == 0) && ((mode = View.MeasureSpec.getMode(spec)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(spec) - startInset) - endInset, mode) : spec;
    }

    private final void parseAspectRatio(String aspect) {
        int iIndexOf$default;
        if (aspect != null && (iIndexOf$default = aspect.indexOf(':')) >= 0 && iIndexOf$default < aspect.length() - 1) {
            String strSubstring = aspect.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = aspect.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (strSubstring.length() > 0 && strSubstring2.length() > 0) {
                try {
                    float f = Float.parseFloat(strSubstring);
                    float f2 = Float.parseFloat(strSubstring2);
                    if (f > 0.0f && f2 > 0.0f) {
                        this.cellAspectRatio = Math.abs(f / f2);
                        return;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        throw new IllegalArgumentException("Could not parse aspect ratio: '" + aspect + "'");
    }
}

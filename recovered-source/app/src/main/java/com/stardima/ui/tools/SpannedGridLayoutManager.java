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

/* JADX INFO: loaded from: classes3.dex */
public class SpannedGridLayoutManager extends RecyclerView.LayoutManager {
    private float cellAspectRatio;
    private int[] cellBorders;
    private int cellHeight;
    private SparseArray<GridCell> cells;
    private int columns;
    private List<Integer> firstChildPositionForRow;
    private int firstVisiblePosition;
    private int firstVisibleRow;
    private boolean forceClearOffsets;
    private final Rect itemDecorationInsets;
    private int lastVisiblePosition;
    private int lastVisibleRow;
    private GridSpanLookup spanLookup;
    private int totalRows;

    public interface GridSpanLookup {
        SpanInfo getSpanInfo(int position);
    }

    private void layoutDisappearingViews(RecyclerView.Recycler recycler, RecyclerView.State state, int startTop) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    public SpannedGridLayoutManager(GridSpanLookup spanLookup, int columns, float cellAspectRatio) {
        this.columns = 1;
        this.cellAspectRatio = 1.0f;
        this.itemDecorationInsets = new Rect();
        this.spanLookup = spanLookup;
        this.columns = columns;
        this.cellAspectRatio = cellAspectRatio;
        setAutoMeasureEnabled(true);
    }

    public SpannedGridLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        this.columns = 1;
        this.cellAspectRatio = 1.0f;
        this.itemDecorationInsets = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SpannedGridLayoutManager, defStyleAttr, defStyleRes);
        this.columns = typedArrayObtainStyledAttributes.getInt(2, 1);
        parseAspectRatio(typedArrayObtainStyledAttributes.getString(1));
        typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.recycle();
        setAutoMeasureEnabled(true);
    }

    public void setSpanLookup(GridSpanLookup spanLookup) {
        this.spanLookup = spanLookup;
    }

    public static class SpanInfo {
        public static final SpanInfo SINGLE_CELL = new SpanInfo(1, 1);
        public int columnSpan;
        public int rowSpan;

        public SpanInfo(int columnSpan, int rowSpan) {
            this.columnSpan = columnSpan;
            this.rowSpan = rowSpan;
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        int columnSpan;
        int rowSpan;

        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
        }

        public LayoutParams(int width, int height) {
            super(width, height);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
        }

        public LayoutParams(RecyclerView.LayoutParams source) {
            super(source);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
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
            decoratedTop = childAt != null ? getDecoratedTop(childAt) : 0;
            paddingTop = decoratedTop - (this.firstVisibleRow * this.cellHeight);
            resetVisibleItemTracking();
        }
        detachAndScrapAttachedViews(recycler);
        int nextSpannedRow = this.firstVisibleRow;
        int height = getHeight() - decoratedTop;
        int itemCount = state.getItemCount() - 1;
        while (height > 0 && this.lastVisiblePosition < itemCount && nextSpannedRow >= 0 && nextSpannedRow < getSpannedRowCount()) {
            height -= layoutRow(nextSpannedRow, paddingTop, recycler, state);
            nextSpannedRow = getNextSpannedRow(nextSpannedRow);
        }
        layoutDisappearingViews(recycler, state, paddingTop);
    }

    public int findLastVisibleItemPosition() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(getChildCount() - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View childAt;
        int i;
        int i2;
        int i3;
        if (getChildCount() == 0 || dy == 0 || (childAt = getChildAt(0)) == null) {
            return 0;
        }
        int decoratedTop = getDecoratedTop(childAt);
        if (dy < 0) {
            if (this.firstVisibleRow == 0) {
                dy = Math.max(dy, -(getPaddingTop() - decoratedTop));
            }
            if (decoratedTop - dy >= 0 && (i3 = (i2 = this.firstVisibleRow) - 1) >= 0) {
                layoutRow(i3, decoratedTop - (i2 * this.cellHeight), recycler, state);
            }
            int i4 = this.lastVisibleRow;
            if (i4 < 0 || i4 >= getSpannedRowCount()) {
                return 0;
            }
            View viewFindViewByPosition = findViewByPosition(getFirstPositionInSpannedRow(this.lastVisibleRow));
            if (viewFindViewByPosition != null && getDecoratedTop(viewFindViewByPosition) - dy > getHeight()) {
                recycleRow(this.lastVisibleRow, recycler, state);
            }
        } else {
            View childAt2 = getChildAt(getChildCount() - 1);
            if (childAt2 == null) {
                return 0;
            }
            int decoratedBottom = getDecoratedBottom(childAt2);
            if (this.lastVisiblePosition == getItemCount() - 1) {
                dy = Math.min(dy, Math.max((decoratedBottom - getHeight()) + getPaddingBottom(), 0));
            }
            if (decoratedBottom - dy < getHeight() && (i = this.lastVisibleRow + 1) < getSpannedRowCount()) {
                layoutRow(i, decoratedTop - (this.firstVisibleRow * this.cellHeight), recycler, state);
            }
            int i5 = this.firstVisibleRow;
            if (i5 >= 0 && i5 < getSpannedRowCount()) {
                View viewFindViewByPosition2 = findViewByPosition(getLastPositionInSpannedRow(this.firstVisibleRow, state));
                if (viewFindViewByPosition2 != null && getDecoratedBottom(viewFindViewByPosition2) - dy < 0) {
                    recycleRow(this.firstVisibleRow, recycler, state);
                }
            }
            return 0;
        }
        offsetChildrenVertical(-dy);
        return dy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        if (position >= getItemCount()) {
            position = getItemCount() - 1;
        }
        if (position < 0) {
            position = 0;
        }
        int rowIndex = getRowIndex(position);
        this.firstVisibleRow = rowIndex;
        if (rowIndex < 0) {
            return;
        }
        resetVisibleItemTracking();
        this.forceClearOffsets = true;
        removeAllViews();
        requestLayout();
    }

    private void resetVisibleItemTracking() {
        int i;
        int minimumFirstVisibleRow = getMinimumFirstVisibleRow();
        if (this.firstVisibleRow > minimumFirstVisibleRow) {
            this.firstVisibleRow = minimumFirstVisibleRow;
        }
        if (getSpannedRowCount() > 0 && (i = this.firstVisibleRow) >= 0 && i < getSpannedRowCount()) {
            this.firstVisiblePosition = getFirstPositionInSpannedRow(this.firstVisibleRow);
        } else {
            this.firstVisibleRow = 0;
            this.firstVisiblePosition = 0;
        }
        this.lastVisibleRow = this.firstVisibleRow;
        this.lastVisiblePosition = this.firstVisiblePosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context c, AttributeSet attrs) {
        return new LayoutParams(c, attrs);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) lp);
        }
        return new LayoutParams(lp);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
        return lp instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter oldAdapter, RecyclerView.Adapter newAdapter) {
        removeAllViews();
        reset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        if (position >= getItemCount()) {
            position = getItemCount() - 1;
        }
        if (position < 0) {
            return;
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.stardima.ui.tools.SpannedGridLayoutManager.1
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public PointF computeScrollVectorForPosition(int targetPosition) {
                return new PointF(0.0f, (SpannedGridLayoutManager.this.getRowIndex(targetPosition) - SpannedGridLayoutManager.this.firstVisibleRow) * SpannedGridLayoutManager.this.cellHeight);
            }
        };
        linearSmoothScroller.setTargetPosition(position);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return (getSpannedRowCount() * this.cellHeight) + getPaddingTop() + getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return 0;
        }
        return (getPaddingTop() + (this.firstVisibleRow * this.cellHeight)) - getDecoratedTop(childAt);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int position) {
        int i = this.firstVisiblePosition;
        if (position < i || position > this.lastVisiblePosition) {
            return null;
        }
        return getChildAt(position - i);
    }

    public int getFirstVisibleItemPosition() {
        return this.firstVisiblePosition;
    }

    private static class GridCell {
        final int column;
        final int columnSpan;
        final int row;
        final int rowSpan;

        GridCell(int row, int rowSpan, int column, int columnSpan) {
            this.row = row;
            this.rowSpan = rowSpan;
            this.column = column;
            this.columnSpan = columnSpan;
        }
    }

    private void calculateCellPositions(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        SpanInfo spanInfoFromAttachedView;
        int itemCount = state.getItemCount();
        this.cells = new SparseArray<>(itemCount);
        this.firstChildPositionForRow = new ArrayList();
        if (itemCount == 0) {
            return;
        }
        recordSpannedRowStartPosition(0, 0);
        int i2 = this.columns;
        int[] iArr = new int[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = 1;
            if (i3 >= itemCount) {
                break;
            }
            int iConvertPreLayoutPositionToPostLayout = recycler.convertPreLayoutPositionToPostLayout(i3);
            if (iConvertPreLayoutPositionToPostLayout != -1) {
                spanInfoFromAttachedView = this.spanLookup.getSpanInfo(iConvertPreLayoutPositionToPostLayout);
            } else {
                spanInfoFromAttachedView = getSpanInfoFromAttachedView(i3);
            }
            int i6 = spanInfoFromAttachedView.columnSpan;
            int i7 = this.columns;
            if (i6 > i7) {
                spanInfoFromAttachedView.columnSpan = i7;
            }
            if (spanInfoFromAttachedView.columnSpan + i4 > this.columns) {
                i5++;
                recordSpannedRowStartPosition(i5, i3);
                i4 = 0;
            }
            while (iArr[i4] > i5) {
                i4++;
                if (spanInfoFromAttachedView.columnSpan + i4 > this.columns) {
                    i5++;
                    recordSpannedRowStartPosition(i5, i3);
                    i4 = 0;
                }
            }
            this.cells.put(i3, new GridCell(i5, spanInfoFromAttachedView.rowSpan, i4, spanInfoFromAttachedView.columnSpan));
            for (int i8 = 0; i8 < spanInfoFromAttachedView.columnSpan; i8++) {
                iArr[i4 + i8] = spanInfoFromAttachedView.rowSpan + i5;
            }
            if (spanInfoFromAttachedView.rowSpan > 1) {
                int firstPositionInSpannedRow = getFirstPositionInSpannedRow(i5);
                while (i < spanInfoFromAttachedView.rowSpan) {
                    recordSpannedRowStartPosition(i5 + i, firstPositionInSpannedRow);
                    i++;
                }
            }
            i4 += spanInfoFromAttachedView.columnSpan;
            i3++;
        }
        this.totalRows = 0;
        if (i2 > 0) {
            this.totalRows = iArr[0];
            while (i < i2) {
                int i9 = iArr[i];
                if (i9 > this.totalRows) {
                    this.totalRows = i9;
                }
                i++;
            }
        }
    }

    private SpanInfo getSpanInfoFromAttachedView(int position) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt != null && position == getPosition(childAt)) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                return new SpanInfo(layoutParams.columnSpan, layoutParams.rowSpan);
            }
        }
        return SpanInfo.SINGLE_CELL;
    }

    private void recordSpannedRowStartPosition(final int rowIndex, final int position) {
        if (this.firstChildPositionForRow == null) {
            this.firstChildPositionForRow = new ArrayList();
        }
        if (this.firstChildPositionForRow.size() < rowIndex + 1) {
            this.firstChildPositionForRow.add(Integer.valueOf(position));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRowIndex(final int position) {
        GridCell gridCell;
        SparseArray<GridCell> sparseArray = this.cells;
        if (sparseArray == null || position < 0 || position >= sparseArray.size() || (gridCell = this.cells.get(position)) == null) {
            return -1;
        }
        return gridCell.row;
    }

    private int getSpannedRowCount() {
        List<Integer> list = this.firstChildPositionForRow;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    private int getNextSpannedRow(int rowIndex) {
        if (rowIndex < 0 || rowIndex >= getSpannedRowCount()) {
            return rowIndex + 1;
        }
        int firstPositionInSpannedRow = getFirstPositionInSpannedRow(rowIndex);
        do {
            rowIndex++;
            if (rowIndex >= getSpannedRowCount()) {
                break;
            }
        } while (getFirstPositionInSpannedRow(rowIndex) == firstPositionInSpannedRow);
        return rowIndex;
    }

    private int getFirstPositionInSpannedRow(int rowIndex) {
        return this.firstChildPositionForRow.get(rowIndex).intValue();
    }

    private int getLastPositionInSpannedRow(final int rowIndex, RecyclerView.State state) {
        int itemCount;
        int nextSpannedRow = getNextSpannedRow(rowIndex);
        if (nextSpannedRow < getSpannedRowCount()) {
            itemCount = getFirstPositionInSpannedRow(nextSpannedRow);
        } else {
            itemCount = state.getItemCount();
        }
        return itemCount - 1;
    }

    private int layoutRow(int rowIndex, int startTop, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (rowIndex >= 0 && rowIndex < getSpannedRowCount()) {
            int firstPositionInSpannedRow = getFirstPositionInSpannedRow(rowIndex);
            RecyclerView.State state2 = state;
            int lastPositionInSpannedRow = getLastPositionInSpannedRow(rowIndex, state2);
            int childCount = rowIndex < this.firstVisibleRow ? 0 : getChildCount();
            boolean z = false;
            int i = firstPositionInSpannedRow;
            while (i <= lastPositionInSpannedRow) {
                if (i < state2.getItemCount()) {
                    boolean z2 = z;
                    View viewForPosition = recycler.getViewForPosition(i);
                    LayoutParams layoutParams = (LayoutParams) viewForPosition.getLayoutParams();
                    boolean zIsItemRemoved = z2 | layoutParams.isItemRemoved();
                    GridCell gridCell = this.cells.get(i);
                    if (gridCell != null) {
                        addView(viewForPosition, childCount);
                        measureChildWithDecorationsAndMargin(viewForPosition, getChildMeasureSpec(this.cellBorders[gridCell.column + gridCell.columnSpan] - this.cellBorders[gridCell.column], 1073741824, 0, layoutParams.width, false), getChildMeasureSpec(gridCell.rowSpan * this.cellHeight, 1073741824, 0, layoutParams.height, true));
                        int i2 = this.cellBorders[gridCell.column] + layoutParams.leftMargin;
                        int i3 = startTop + (gridCell.row * this.cellHeight) + layoutParams.topMargin;
                        layoutDecorated(viewForPosition, i2, i3, getDecoratedMeasuredWidth(viewForPosition) + i2, getDecoratedMeasuredHeight(viewForPosition) + i3);
                        layoutParams.columnSpan = gridCell.columnSpan;
                        layoutParams.rowSpan = gridCell.rowSpan;
                    }
                    z = zIsItemRemoved;
                }
                i++;
                childCount++;
                state2 = state;
            }
            boolean z3 = z;
            if (firstPositionInSpannedRow < this.firstVisiblePosition) {
                this.firstVisiblePosition = firstPositionInSpannedRow;
                this.firstVisibleRow = getRowIndex(firstPositionInSpannedRow);
            }
            if (lastPositionInSpannedRow > this.lastVisiblePosition) {
                this.lastVisiblePosition = lastPositionInSpannedRow;
                this.lastVisibleRow = getRowIndex(lastPositionInSpannedRow);
            }
            if (z3) {
                return 0;
            }
            GridCell gridCell2 = this.cells.get(firstPositionInSpannedRow);
            GridCell gridCell3 = this.cells.get(lastPositionInSpannedRow);
            if (gridCell2 != null && gridCell3 != null) {
                return ((gridCell3.row + gridCell3.rowSpan) - gridCell2.row) * this.cellHeight;
            }
        }
        return 0;
    }

    private void recycleRow(int rowIndex, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (rowIndex < 0 || rowIndex >= getSpannedRowCount()) {
            return;
        }
        int firstPositionInSpannedRow = getFirstPositionInSpannedRow(rowIndex);
        int lastPositionInSpannedRow = getLastPositionInSpannedRow(rowIndex, state);
        for (int i = lastPositionInSpannedRow; i >= firstPositionInSpannedRow; i--) {
            int i2 = i - this.firstVisiblePosition;
            if (i2 >= 0 && i2 < getChildCount()) {
                removeAndRecycleViewAt(i2, recycler);
            }
        }
        if (rowIndex == this.firstVisibleRow) {
            int i3 = lastPositionInSpannedRow + 1;
            this.firstVisiblePosition = i3;
            this.firstVisibleRow = getRowIndex(i3);
        }
        if (rowIndex == this.lastVisibleRow) {
            int i4 = firstPositionInSpannedRow - 1;
            this.lastVisiblePosition = i4;
            this.lastVisibleRow = getRowIndex(i4);
        }
    }

    private void calculateWindowSize() {
        if (this.columns <= 0) {
            this.columns = 1;
        }
        this.cellHeight = (int) Math.floor(((int) Math.floor(((getWidth() - getPaddingLeft()) - getPaddingRight()) / this.columns)) * (1.0f / this.cellAspectRatio));
        calculateCellBorders();
    }

    private void reset() {
        this.cells = null;
        this.firstChildPositionForRow = null;
        this.firstVisiblePosition = 0;
        this.firstVisibleRow = 0;
        this.lastVisiblePosition = 0;
        this.lastVisibleRow = 0;
        this.cellHeight = 0;
        this.forceClearOffsets = false;
    }

    private int getMinimumFirstVisibleRow() {
        int iCeil;
        int i;
        int i2;
        if (this.cellHeight != 0 && (i = this.totalRows) >= (iCeil = ((int) Math.ceil(getHeight() / this.cellHeight)) + 1) && (i2 = i - iCeil) >= 0 && i2 < getSpannedRowCount()) {
            return getRowIndex(getFirstPositionInSpannedRow(i2));
        }
        return 0;
    }

    private void calculateCellBorders() {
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
        while (true) {
            int i7 = this.columns;
            if (i2 > i7) {
                return;
            }
            i3 += i6;
            if (i3 <= 0 || i7 - i3 >= i6) {
                i = i5;
            } else {
                i = i5 + 1;
                i3 -= i7;
            }
            paddingLeft += i;
            this.cellBorders[i2] = paddingLeft;
            i2++;
        }
    }

    private void measureChildWithDecorationsAndMargin(View child, int widthSpec, int heightSpec) {
        calculateItemDecorationsForChild(child, this.itemDecorationInsets);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
        child.measure(updateSpecWithExtra(widthSpec, layoutParams.leftMargin + this.itemDecorationInsets.left, layoutParams.rightMargin + this.itemDecorationInsets.right), updateSpecWithExtra(heightSpec, layoutParams.topMargin + this.itemDecorationInsets.top, layoutParams.bottomMargin + this.itemDecorationInsets.bottom));
    }

    private int updateSpecWithExtra(int spec, int startInset, int endInset) {
        int mode;
        return (!(startInset == 0 && endInset == 0) && ((mode = View.MeasureSpec.getMode(spec)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(spec) - startInset) - endInset, mode) : spec;
    }

    private void parseAspectRatio(String aspect) {
        int iIndexOf;
        if (aspect != null && (iIndexOf = aspect.indexOf(58)) >= 0 && iIndexOf < aspect.length() - 1) {
            String strSubstring = aspect.substring(0, iIndexOf);
            String strSubstring2 = aspect.substring(iIndexOf + 1);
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

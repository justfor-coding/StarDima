package com.stardima.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.media3.common.C;

/* JADX INFO: loaded from: classes3.dex */
public class MaskedLabelView extends View {
    private Paint circlePaint;
    private String label;
    private Paint textPaint;

    public MaskedLabelView(Context context) {
        super(context);
        this.label = "الجديدة";
        init();
    }

    public MaskedLabelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.label = "الجديدة";
        init();
    }

    private void init() {
        setLayerType(2, null);
        Paint paint = new Paint(1);
        this.circlePaint = paint;
        paint.setColor(Color.parseColor("#B30000"));
        this.circlePaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.textPaint = paint2;
        paint2.setTextSize(38.0f);
        this.textPaint.setTypeface(Typeface.create(C.SANS_SERIF_NAME, 1));
        this.textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f = width;
        float f2 = f / 2.0f;
        float f3 = height;
        float f4 = f3 / 2.0f;
        float fMin = Math.min(width, height) / 1.3f;
        canvas.drawCircle(f2, f4, fMin, this.circlePaint);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f3, null);
        canvas.drawCircle(f2, f4, fMin, this.circlePaint);
        this.textPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f5 = f4 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
        canvas.drawText(this.label, f2, f5, this.textPaint);
        this.textPaint.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.textPaint.setColor(Color.parseColor("#66000000"));
        this.textPaint.setStyle(Paint.Style.STROKE);
        this.textPaint.setStrokeWidth(2.0f);
        canvas.drawText(this.label, f2, f5, this.textPaint);
    }
}

package com.stardima.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public class GradientStrokeTextView extends AppCompatTextView {
    private LinearGradient gradient;
    private Paint strokePaint;

    public GradientStrokeTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Paint paint = new Paint();
        this.strokePaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.strokePaint.setStrokeWidth(4.0f);
        this.strokePaint.setAntiAlias(true);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), ViewCompat.MEASURED_STATE_MASK, 0, Shader.TileMode.CLAMP);
        this.gradient = linearGradient;
        this.strokePaint.setShader(linearGradient);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.strokePaint);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setAntiAlias(true);
        String string = getText().toString();
        getPaint().getTextBounds(string, 0, string.length(), new Rect());
        canvas.drawText(string, getPaddingLeft(), getBaseline(), paint);
        canvas.restoreToCount(iSaveLayer);
        super.onDraw(canvas);
    }
}

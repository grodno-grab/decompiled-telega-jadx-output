package ru.dahl.messenger.ui.components;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: classes5.dex */
public class VerticalCenteredImageSpan extends ImageSpan {
    public VerticalCenteredImageSpan(Drawable drawable) {
        super(drawable);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        canvas.translate(f, (i5 - drawable.getBounds().bottom) - ((int) (paint.getFontMetricsInt().descent / 2.2f)));
        drawable.draw(canvas);
        canvas.restore();
    }
}

package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.SharedConfig;

/* JADX INFO: loaded from: classes6.dex */
public class BlurredFrameLayout extends FrameLayout {
    public int backgroundColor;
    public int backgroundPaddingBottom;
    public int backgroundPaddingTop;
    protected Paint backgroundPaint;
    private android.graphics.Rect blurBounds;
    public boolean drawBlur;
    public boolean isTopView;
    protected final ViewGroup sizeNotifierFrameLayout;

    public BlurredFrameLayout(Context context, ViewGroup viewGroup) {
        super(context);
        this.backgroundColor = 0;
        this.isTopView = true;
        this.drawBlur = true;
        this.blurBounds = new android.graphics.Rect();
        this.sizeNotifierFrameLayout = viewGroup;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (SharedConfig.chatBlurEnabled() && this.sizeNotifierFrameLayout != null && this.drawBlur && this.backgroundColor != 0) {
            if (this.backgroundPaint == null) {
                this.backgroundPaint = new Paint();
            }
            this.backgroundPaint.setColor(this.backgroundColor);
            this.blurBounds.set(0, this.backgroundPaddingTop, getMeasuredWidth(), getMeasuredHeight() - this.backgroundPaddingBottom);
            float y = 0.0f;
            View view = this;
            while (true) {
                ViewGroup viewGroup = this.sizeNotifierFrameLayout;
                if (view != viewGroup) {
                    y += view.getY();
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        super.dispatchDraw(canvas);
                        return;
                    }
                } else if (viewGroup instanceof SizeNotifierFrameLayout) {
                    ((SizeNotifierFrameLayout) viewGroup).drawBlurRect(canvas, y, this.blurBounds, this.backgroundPaint, this.isTopView);
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (SharedConfig.chatBlurEnabled() && this.sizeNotifierFrameLayout != null) {
            this.backgroundColor = i;
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewGroup viewGroup;
        if (SharedConfig.chatBlurEnabled() && (viewGroup = this.sizeNotifierFrameLayout) != null && (viewGroup instanceof SizeNotifierFrameLayout)) {
            ((SizeNotifierFrameLayout) viewGroup).blurBehindViews.add(this);
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewGroup viewGroup = this.sizeNotifierFrameLayout;
        if (viewGroup != null && (viewGroup instanceof SizeNotifierFrameLayout)) {
            ((SizeNotifierFrameLayout) viewGroup).blurBehindViews.remove(this);
        }
        super.onDetachedFromWindow();
    }
}

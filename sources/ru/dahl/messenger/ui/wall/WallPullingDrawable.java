package ru.dahl.messenger.ui.wall;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.StaticLayoutEx;

/* JADX INFO: compiled from: WallPullingDrawable.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallPullingDrawable {
    private boolean animateCheck;
    private boolean animateSwipeToRelease;
    private Paint arrowPaint;
    private float bounceProgress;
    private StaticLayout chatNameLayout;
    private int chatNameWidth;
    private float checkProgress;
    private float circleRadius;
    private final View fragmentView;
    private long lastHapticTime;
    private float lastProgress;
    private long lastShowingReleaseTime;
    private int lastWidth;
    private Runnable onAnimationFinishRunnable;
    private View parentView;
    private Path path;
    private final Theme.ResourcesProvider resourcesProvider;
    private AnimatorSet showReleaseAnimator;
    private float swipeToReleaseProgress;
    private TextPaint textPaint;
    private final Paint xRefPaint;

    public WallPullingDrawable(View fragmentView, Theme.ResourcesProvider resourcesProvider) {
        Intrinsics.checkNotNullParameter(fragmentView, "fragmentView");
        this.fragmentView = fragmentView;
        this.resourcesProvider = resourcesProvider;
        this.arrowPaint = new Paint(1);
        this.textPaint = new TextPaint(1);
        Paint paint = new Paint(1);
        this.xRefPaint = paint;
        this.path = new Path();
        this.arrowPaint.setStrokeWidth(AndroidUtilities.dpf2(2.8f));
        this.arrowPaint.setStrokeCap(Paint.Cap.ROUND);
        this.textPaint.setTextSize(AndroidUtilities.dp(13.0f));
        this.textPaint.setTypeface(AndroidUtilities.bold());
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final int getLastWidth() {
        return this.lastWidth;
    }

    public final void setLastWidth(int i) {
        this.lastWidth = i;
    }

    public final float getCircleRadius() {
        return this.circleRadius;
    }

    public final void setCircleRadius(float f) {
        this.circleRadius = f;
    }

    public final Paint getArrowPaint() {
        return this.arrowPaint;
    }

    public final void setArrowPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.arrowPaint = paint;
    }

    public final TextPaint getTextPaint() {
        return this.textPaint;
    }

    public final void setTextPaint(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "<set-?>");
        this.textPaint = textPaint;
    }

    public final Path getPath() {
        return this.path;
    }

    public final void setPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.path = path;
    }

    public final StaticLayout getChatNameLayout() {
        return this.chatNameLayout;
    }

    public final void setChatNameLayout(StaticLayout staticLayout) {
        this.chatNameLayout = staticLayout;
    }

    public final int getChatNameWidth() {
        return this.chatNameWidth;
    }

    public final void setChatNameWidth(int i) {
        this.chatNameWidth = i;
    }

    public final AnimatorSet getShowReleaseAnimator() {
        return this.showReleaseAnimator;
    }

    public final void setShowReleaseAnimator(AnimatorSet animatorSet) {
        this.showReleaseAnimator = animatorSet;
    }

    public final float getSwipeToReleaseProgress() {
        return this.swipeToReleaseProgress;
    }

    public final void setSwipeToReleaseProgress(float f) {
        this.swipeToReleaseProgress = f;
    }

    public final float getBounceProgress() {
        return this.bounceProgress;
    }

    public final void setBounceProgress(float f) {
        this.bounceProgress = f;
    }

    public final boolean getAnimateSwipeToRelease() {
        return this.animateSwipeToRelease;
    }

    public final void setAnimateSwipeToRelease(boolean z) {
        this.animateSwipeToRelease = z;
    }

    public final boolean getAnimateCheck() {
        return this.animateCheck;
    }

    public final void setAnimateCheck(boolean z) {
        this.animateCheck = z;
    }

    public final float getCheckProgress() {
        return this.checkProgress;
    }

    public final void setCheckProgress(float f) {
        this.checkProgress = f;
    }

    public final long getLastHapticTime() {
        return this.lastHapticTime;
    }

    public final void setLastHapticTime(long j) {
        this.lastHapticTime = j;
    }

    public final float getLastProgress() {
        return this.lastProgress;
    }

    public final void setLastProgress(float f) {
        this.lastProgress = f;
    }

    public final long getLastShowingReleaseTime() {
        return this.lastShowingReleaseTime;
    }

    public final void setLastShowingReleaseTime(long j) {
        this.lastShowingReleaseTime = j;
    }

    public final Runnable getOnAnimationFinishRunnable() {
        return this.onAnimationFinishRunnable;
    }

    public final void setOnAnimationFinishRunnable(Runnable runnable) {
        this.onAnimationFinishRunnable = runnable;
    }

    public final void onDetach() {
        this.lastProgress = 0.0f;
        this.lastHapticTime = 0L;
    }

    public final void setWidth(int i) {
        if (i != this.lastWidth) {
            this.circleRadius = AndroidUtilities.dp(56.0f) / 2.0f;
            this.lastWidth = i;
            String string = LocaleController.getString(R.string.TelegaAllChannelsRead);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iMeasureText = (int) this.textPaint.measureText((CharSequence) string, 0, string.length());
            this.chatNameWidth = iMeasureText;
            int iMin = Math.min(iMeasureText, this.lastWidth - AndroidUtilities.dp(60.0f));
            this.chatNameWidth = iMin;
            this.chatNameLayout = StaticLayoutEx.createStaticLayout(string, this.textPaint, iMin, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false, TextUtils.TruncateAt.END, iMin, 1);
        }
    }

    public final void draw(Canvas canvas, View parent, float f, float f2) {
        int i;
        int i2;
        float f3;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.parentView != parent) {
            this.parentView = parent;
        }
        float fDp = AndroidUtilities.dp(110.0f) * f;
        if (fDp < AndroidUtilities.dp(8.0f)) {
            return;
        }
        float fDp2 = fDp - AndroidUtilities.dp(8.0f);
        float f4 = f < 0.2f ? 5.0f * f * f2 : f2;
        Theme.applyServiceShaderMatrix(this.lastWidth, parent.getMeasuredHeight(), 0.0f, parent.getMeasuredHeight() - fDp2);
        TextPaint textPaint = this.textPaint;
        int i5 = Theme.key_chat_serviceText;
        textPaint.setColor(getThemedColor(i5));
        this.arrowPaint.setColor(getThemedColor(i5));
        int alpha = getThemedPaint("paintChatActionBackground").getAlpha();
        int alpha2 = Theme.chat_actionBackgroundGradientDarkenPaint.getAlpha();
        int alpha3 = this.textPaint.getAlpha();
        int alpha4 = this.arrowPaint.getAlpha();
        Theme.chat_actionBackgroundGradientDarkenPaint.setAlpha((int) (alpha2 * f4));
        int i6 = (int) (alpha * f4);
        getThemedPaint("paintChatActionBackground").setAlpha(i6);
        int i7 = (int) (alpha3 * f4);
        this.textPaint.setAlpha(i7);
        if ((f < 1.0f || this.lastProgress >= 1.0f) && (f >= 1.0f || this.lastProgress != 1.0f)) {
            i = alpha3;
            i2 = i6;
            f3 = 1.0f;
        } else {
            i = alpha3;
            long jCurrentTimeMillis = System.currentTimeMillis();
            i2 = i6;
            if (jCurrentTimeMillis - this.lastHapticTime > 100) {
                try {
                    parent.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.lastHapticTime = jCurrentTimeMillis;
            }
            this.lastProgress = f;
            f3 = 1.0f;
        }
        if (f == f3 && !this.animateSwipeToRelease) {
            this.animateSwipeToRelease = true;
            this.animateCheck = true;
            showReleaseState(true, parent);
            this.lastShowingReleaseTime = System.currentTimeMillis();
        } else if (f != f3 && this.animateSwipeToRelease) {
            this.animateSwipeToRelease = false;
            showReleaseState(false, parent);
        }
        float f5 = this.lastWidth / 2.0f;
        float f6 = this.bounceProgress * (-AndroidUtilities.dp(4.0f));
        float f7 = fDp2 - f6;
        float f8 = f7 / 2.0f;
        float fMax = Math.max(0.0f, Math.min(this.circleRadius, (f8 - (AndroidUtilities.dp(16.0f) * f)) - AndroidUtilities.dp(4.0f)));
        float fMax2 = (((Math.max(0.0f, Math.min(this.circleRadius * f, f8 - (AndroidUtilities.dp(8.0f) * f))) * 2) - AndroidUtilities.dp2(16.0f)) * (1.0f - this.swipeToReleaseProgress)) + (AndroidUtilities.dp(56.0f) * this.swipeToReleaseProgress);
        float f9 = -f7;
        int i8 = i;
        float fDp3 = ((-AndroidUtilities.dp(8.0f)) * (1.0f - this.swipeToReleaseProgress)) + ((AndroidUtilities.dp(56.0f) + f9) * this.swipeToReleaseProgress);
        RectF rectF = AndroidUtilities.rectTmp;
        rectF.set(f5 - fMax, f9, fMax + f5, fDp3);
        drawBackground(canvas, 1.0f);
        float fDp4 = ((AndroidUtilities.dp(72.0f) + f9) - (AndroidUtilities.dp(56.0f) * (1.0f - f))) - (AndroidUtilities.dp(36.0f) * this.swipeToReleaseProgress);
        int iSave = canvas.save();
        try {
            if (this.swipeToReleaseProgress < 1.0f) {
                i4 = alpha2;
                rectF.inset(AndroidUtilities.dp(1.0f), AndroidUtilities.dp(1.0f));
                canvas.clipRect(rectF);
                float f10 = this.swipeToReleaseProgress;
                if (f10 > 0.0f) {
                    i3 = alpha;
                    this.arrowPaint.setAlpha((int) ((1.0f - f10) * KotlinVersion.MAX_COMPONENT_VALUE));
                } else {
                    i3 = alpha;
                }
                drawArrow(canvas, f5, fDp4, AndroidUtilities.dp(24.0f) * f);
            } else {
                i3 = alpha;
                i4 = alpha2;
            }
            float fDp22 = ((((-AndroidUtilities.dp(8.0f)) - (AndroidUtilities.dp2(8.0f) * f)) + fMax2) * (1.0f - this.swipeToReleaseProgress)) + ((f9 - AndroidUtilities.dp(2.0f)) * this.swipeToReleaseProgress) + f6;
            this.arrowPaint.setAlpha(alpha4);
            iSave = canvas.save();
            canvas.scale(f, f, f5, AndroidUtilities.dp(28.0f) + fDp22);
            try {
                drawCheck(canvas, f5, fDp22 + AndroidUtilities.dp(28.0f));
                canvas.restoreToCount(iSave);
                canvas.restoreToCount(iSave);
                StaticLayout staticLayout = this.chatNameLayout;
                if (staticLayout != null && this.swipeToReleaseProgress > 0.0f) {
                    getThemedPaint("paintChatActionBackground").setAlpha(i2);
                    this.textPaint.setAlpha(i7);
                    float fDp5 = ((AndroidUtilities.dp(20.0f) * (1.0f - this.swipeToReleaseProgress)) - (AndroidUtilities.dp(36.0f) * this.swipeToReleaseProgress)) + f6 + AndroidUtilities.dp(8.0f);
                    float f11 = (r4 - this.chatNameWidth) / 2.0f;
                    rectF.set(f11, fDp5, this.lastWidth - f11, staticLayout.getHeight() + fDp5);
                    rectF.inset(-AndroidUtilities.dp(8.0f), -AndroidUtilities.dp(4.0f));
                    canvas.drawRoundRect(rectF, AndroidUtilities.dp(15.0f), AndroidUtilities.dp(15.0f), getThemedPaint("paintChatActionBackground"));
                    if (hasGradientService()) {
                        canvas.drawRoundRect(rectF, AndroidUtilities.dp(15.0f), AndroidUtilities.dp(15.0f), Theme.chat_actionBackgroundGradientDarkenPaint);
                    }
                    iSave = canvas.save();
                    canvas.translate((this.lastWidth - this.chatNameWidth) / 2.0f, fDp5);
                    try {
                        staticLayout.draw(canvas);
                    } finally {
                    }
                }
                getThemedPaint("paintChatActionBackground").setAlpha(i3);
                Theme.chat_actionBackgroundGradientDarkenPaint.setAlpha(i4);
                this.textPaint.setAlpha(i8);
                this.arrowPaint.setAlpha(alpha4);
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void drawCheck(Canvas canvas, float f, float f2) {
        if (this.animateCheck) {
            float f3 = this.checkProgress;
            if (f3 < 1.0f) {
                float f4 = f3 + 0.07272727f;
                this.checkProgress = f4;
                if (f4 > 1.0f) {
                    this.checkProgress = 1.0f;
                }
            }
            float f5 = this.checkProgress;
            float f6 = f5 > 0.5f ? 1.0f : f5 / 0.5f;
            float f7 = f5 < 0.5f ? 0.0f : (f5 - 0.5f) / 0.5f;
            RectF rectTmp = AndroidUtilities.rectTmp;
            Intrinsics.checkNotNullExpressionValue(rectTmp, "rectTmp");
            int iSave = canvas.save();
            canvas.clipRect(rectTmp);
            try {
                canvas.translate(f - AndroidUtilities.dp(24.0f), f2 - AndroidUtilities.dp(24.0f));
                float fDp = AndroidUtilities.dp(16.0f);
                float fDp2 = AndroidUtilities.dp(26.0f);
                float fDp3 = AndroidUtilities.dp(22.0f);
                float fDp4 = AndroidUtilities.dp(32.0f);
                float fDp5 = AndroidUtilities.dp(32.0f);
                float fDp6 = AndroidUtilities.dp(20.0f);
                float f8 = 1.0f - f6;
                canvas.drawLine(fDp, fDp2, (fDp * f8) + (fDp3 * f6), (f8 * fDp2) + (f6 * fDp4), this.arrowPaint);
                if (f7 > 0.0f) {
                    float f9 = 1.0f - f7;
                    canvas.drawLine(fDp3, fDp4, (fDp3 * f9) + (fDp5 * f7), (f9 * fDp4) + (fDp6 * f7), this.arrowPaint);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private final void drawBackground(Canvas canvas, float f) {
        int alpha = getThemedPaint("paintChatActionBackground").getAlpha();
        getThemedPaint("paintChatActionBackground").setAlpha((int) (alpha * f));
        RectF rectF = AndroidUtilities.rectTmp;
        float f2 = this.circleRadius;
        canvas.drawRoundRect(rectF, f2, f2, getThemedPaint("paintChatActionBackground"));
        getThemedPaint("paintChatActionBackground").setAlpha(alpha);
        if (hasGradientService()) {
            int alpha2 = Theme.chat_actionBackgroundGradientDarkenPaint.getAlpha();
            Theme.chat_actionBackgroundGradientDarkenPaint.setAlpha((int) (alpha2 * f));
            float f3 = this.circleRadius;
            canvas.drawRoundRect(rectF, f3, f3, Theme.chat_actionBackgroundGradientDarkenPaint);
            Theme.chat_actionBackgroundGradientDarkenPaint.setAlpha(alpha2);
        }
    }

    public final boolean animationIsRunning() {
        return !(this.swipeToReleaseProgress == 1.0f);
    }

    public final void runOnAnimationFinish(Runnable runnable) {
        AnimatorSet animatorSet = this.showReleaseAnimator;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.showReleaseAnimator;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.onAnimationFinishRunnable = runnable;
        this.showReleaseAnimator = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.swipeToReleaseProgress, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WallPullingDrawable.runOnAnimationFinish$lambda$5(this.f$0, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.bounceProgress, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WallPullingDrawable.runOnAnimationFinish$lambda$6(this.f$0, valueAnimator);
            }
        });
        AnimatorSet animatorSet3 = this.showReleaseAnimator;
        if (animatorSet3 != null) {
            animatorSet3.addListener(new AnimatorListenerAdapter() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable.runOnAnimationFinish.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    WallPullingDrawable.this.setBounceProgress(0.0f);
                    WallPullingDrawable.this.setSwipeToReleaseProgress(1.0f);
                    View view = WallPullingDrawable.this.parentView;
                    if (view != null) {
                        view.invalidate();
                    }
                    WallPullingDrawable.this.fragmentView.invalidate();
                    Runnable onAnimationFinishRunnable = WallPullingDrawable.this.getOnAnimationFinishRunnable();
                    if (onAnimationFinishRunnable != null) {
                        onAnimationFinishRunnable.run();
                    }
                    WallPullingDrawable.this.setOnAnimationFinishRunnable(null);
                }
            });
        }
        AnimatorSet animatorSet4 = this.showReleaseAnimator;
        if (animatorSet4 != null) {
            animatorSet4.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        AnimatorSet animatorSet5 = this.showReleaseAnimator;
        if (animatorSet5 != null) {
            animatorSet5.setDuration(120L);
        }
        AnimatorSet animatorSet6 = this.showReleaseAnimator;
        if (animatorSet6 != null) {
            animatorSet6.setInterpolator(CubicBezierInterpolator.DEFAULT);
        }
        AnimatorSet animatorSet7 = this.showReleaseAnimator;
        if (animatorSet7 != null) {
            animatorSet7.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnAnimationFinish$lambda$5(WallPullingDrawable wallPullingDrawable, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.swipeToReleaseProgress = ((Float) animatedValue).floatValue();
        wallPullingDrawable.fragmentView.invalidate();
        View view = wallPullingDrawable.parentView;
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnAnimationFinish$lambda$6(WallPullingDrawable wallPullingDrawable, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.bounceProgress = ((Float) animatedValue).floatValue();
        View view = wallPullingDrawable.parentView;
        if (view != null) {
            view.invalidate();
        }
    }

    private final void showReleaseState(boolean z, final View view) {
        AnimatorSet animatorSet = this.showReleaseAnimator;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.showReleaseAnimator;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.swipeToReleaseProgress, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    WallPullingDrawable.showReleaseState$lambda$7(this.f$0, view, valueAnimator);
                }
            });
            valueAnimatorOfFloat.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
            valueAnimatorOfFloat.setDuration(250L);
            this.bounceProgress = 0.0f;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, -1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    WallPullingDrawable.showReleaseState$lambda$8(this.f$0, view, valueAnimator);
                }
            });
            CubicBezierInterpolator cubicBezierInterpolator = CubicBezierInterpolator.EASE_BOTH;
            valueAnimatorOfFloat2.setInterpolator(cubicBezierInterpolator);
            valueAnimatorOfFloat2.setDuration(180L);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(-1.0f, 0.5f);
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    WallPullingDrawable.showReleaseState$lambda$9(this.f$0, view, valueAnimator);
                }
            });
            valueAnimatorOfFloat3.setInterpolator(cubicBezierInterpolator);
            valueAnimatorOfFloat3.setDuration(120L);
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.5f, 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    WallPullingDrawable.showReleaseState$lambda$10(this.f$0, view, valueAnimator);
                }
            });
            valueAnimatorOfFloat4.setInterpolator(cubicBezierInterpolator);
            valueAnimatorOfFloat4.setDuration(100L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.showReleaseAnimator = animatorSet3;
            animatorSet3.addListener(new AnimatorListenerAdapter() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable.showReleaseState.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    WallPullingDrawable.this.setBounceProgress(0.0f);
                    WallPullingDrawable.this.setSwipeToReleaseProgress(1.0f);
                    view.invalidate();
                    WallPullingDrawable.this.fragmentView.invalidate();
                    Runnable onAnimationFinishRunnable = WallPullingDrawable.this.getOnAnimationFinishRunnable();
                    if (onAnimationFinishRunnable != null) {
                        onAnimationFinishRunnable.run();
                    }
                    WallPullingDrawable.this.setOnAnimationFinishRunnable(null);
                }
            });
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
            AnimatorSet animatorSet5 = this.showReleaseAnimator;
            if (animatorSet5 != null) {
                animatorSet5.playTogether(valueAnimatorOfFloat, animatorSet4);
            }
            AnimatorSet animatorSet6 = this.showReleaseAnimator;
            if (animatorSet6 != null) {
                animatorSet6.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(this.swipeToReleaseProgress, 0.0f);
        valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.dahl.messenger.ui.wall.WallPullingDrawable$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WallPullingDrawable.showReleaseState$lambda$11(this.f$0, view, valueAnimator);
            }
        });
        valueAnimatorOfFloat5.setInterpolator(CubicBezierInterpolator.DEFAULT);
        valueAnimatorOfFloat5.setDuration(220L);
        AnimatorSet animatorSet7 = new AnimatorSet();
        this.showReleaseAnimator = animatorSet7;
        animatorSet7.playTogether(valueAnimatorOfFloat5);
        AnimatorSet animatorSet8 = this.showReleaseAnimator;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReleaseState$lambda$7(WallPullingDrawable wallPullingDrawable, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.swipeToReleaseProgress = ((Float) animatedValue).floatValue();
        view.invalidate();
        wallPullingDrawable.fragmentView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReleaseState$lambda$8(WallPullingDrawable wallPullingDrawable, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.bounceProgress = ((Float) animatedValue).floatValue();
        view.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReleaseState$lambda$9(WallPullingDrawable wallPullingDrawable, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.bounceProgress = ((Float) animatedValue).floatValue();
        view.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReleaseState$lambda$10(WallPullingDrawable wallPullingDrawable, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.bounceProgress = ((Float) animatedValue).floatValue();
        view.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReleaseState$lambda$11(WallPullingDrawable wallPullingDrawable, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wallPullingDrawable.swipeToReleaseProgress = ((Float) animatedValue).floatValue();
        wallPullingDrawable.fragmentView.invalidate();
        view.invalidate();
    }

    public final void reset() {
        this.checkProgress = 0.0f;
        this.animateCheck = false;
    }

    private final int getThemedColor(int i) {
        return Theme.getColor(i, this.resourcesProvider);
    }

    private final Paint getThemedPaint(String str) {
        Theme.ResourcesProvider resourcesProvider = this.resourcesProvider;
        Paint paint = resourcesProvider != null ? resourcesProvider.getPaint(str) : null;
        if (paint != null) {
            return paint;
        }
        Paint themePaint = Theme.getThemePaint(str);
        Intrinsics.checkNotNullExpressionValue(themePaint, "getThemePaint(...)");
        return themePaint;
    }

    private final boolean hasGradientService() {
        Theme.ResourcesProvider resourcesProvider = this.resourcesProvider;
        return resourcesProvider != null ? resourcesProvider.hasGradientService() : Theme.hasGradientService();
    }

    private final void drawArrow(Canvas canvas, float f, float f2, float f3) {
        int iSave = canvas.save();
        try {
            float fDpf2 = f3 / AndroidUtilities.dpf2(24.0f);
            canvas.scale(fDpf2, fDpf2, f, f2 - AndroidUtilities.dp(20.0f));
            canvas.translate(f - AndroidUtilities.dp2(12.0f), f2 - AndroidUtilities.dp(12.0f));
            canvas.drawLine(AndroidUtilities.dpf2(12.5f), AndroidUtilities.dpf2(4.0f), AndroidUtilities.dpf2(12.5f), AndroidUtilities.dpf2(22.0f), this.arrowPaint);
            canvas.drawLine(AndroidUtilities.dpf2(3.5f), AndroidUtilities.dpf2(14.0f), AndroidUtilities.dpf2(12.5f), AndroidUtilities.dpf2(22.5f), this.arrowPaint);
            canvas.drawLine(AndroidUtilities.dpf2(21.5f), AndroidUtilities.dpf2(14.0f), AndroidUtilities.dpf2(12.5f), AndroidUtilities.dpf2(22.5f), this.arrowPaint);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}

package ru.dahl.messenger.calls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.TextureView;
import io.github.aakira.napier.Napier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: BlurredTextureCopyHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlurredTextureCopyHelper {
    private final Lazy blurScript$delegate;
    private int cachedHeight;
    private Allocation cachedInput;
    private Allocation cachedOutput;
    private Bitmap cachedScaledBitmap;
    private int cachedWidth;
    private long copyInterval;
    private final ExecutorService executor;
    private AtomicBoolean isDestroyed;
    private final AtomicBoolean isProcessing;
    private long lastCopyTime;
    private long lastProcessingDuration;
    private final Paint paint;
    private final Lazy renderScript$delegate;

    public BlurredTextureCopyHelper(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.executor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: ru.dahl.messenger.calls.BlurredTextureCopyHelper$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BlurredTextureCopyHelper.executor$lambda$1(runnable);
            }
        });
        this.isProcessing = new AtomicBoolean();
        this.isDestroyed = new AtomicBoolean(false);
        this.copyInterval = 33L;
        this.renderScript$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.calls.BlurredTextureCopyHelper$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RenderScript.create(context);
            }
        });
        this.blurScript$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.calls.BlurredTextureCopyHelper$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlurredTextureCopyHelper.blurScript_delegate$lambda$3(this.f$0);
            }
        });
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(false);
        this.paint = paint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread executor$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "BlurProcessor");
        thread.setPriority(4);
        return thread;
    }

    private final void adjustCopyInterval() {
        long j = this.lastProcessingDuration;
        long j2 = 50;
        if (j > 50) {
            j2 = 66;
        } else if (j <= 33) {
            j2 = 33;
        }
        this.copyInterval = j2;
    }

    private final RenderScript getRenderScript() {
        Object value = this.renderScript$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RenderScript) value;
    }

    private final ScriptIntrinsicBlur getBlurScript() {
        Object value = this.blurScript$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ScriptIntrinsicBlur) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScriptIntrinsicBlur blurScript_delegate$lambda$3(BlurredTextureCopyHelper blurredTextureCopyHelper) {
        return ScriptIntrinsicBlur.create(blurredTextureCopyHelper.getRenderScript(), Element.U8_4(blurredTextureCopyHelper.getRenderScript()));
    }

    public final void copyTexture(TextureView sourceTextureView, final TextureView targetTextureView, final BlurSettings settings) {
        Intrinsics.checkNotNullParameter(sourceTextureView, "sourceTextureView");
        Intrinsics.checkNotNullParameter(targetTextureView, "targetTextureView");
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (this.isDestroyed.get()) {
            Napier.w$default(Napier.INSTANCE, "BlurHelper already destroyed, ignoring copyTexture", null, null, 6, null);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.isProcessing.get() || jCurrentTimeMillis - this.lastCopyTime < this.copyInterval) {
            return;
        }
        this.isProcessing.set(true);
        this.lastCopyTime = jCurrentTimeMillis;
        try {
            Bitmap bitmap = sourceTextureView.getBitmap();
            final Bitmap bitmapCopy = bitmap != null ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : null;
            if (bitmapCopy == null) {
                this.isProcessing.set(false);
            } else {
                this.executor.execute(new Runnable() { // from class: ru.dahl.messenger.calls.BlurredTextureCopyHelper$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlurredTextureCopyHelper.copyTexture$lambda$6(this.f$0, bitmapCopy, settings, jCurrentTimeMillis, targetTextureView);
                    }
                });
            }
        } catch (Exception unused) {
            this.isProcessing.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyTexture$lambda$6(final BlurredTextureCopyHelper blurredTextureCopyHelper, Bitmap bitmap, BlurSettings blurSettings, long j, final TextureView textureView) {
        if (blurredTextureCopyHelper.isDestroyed.get()) {
            bitmap.recycle();
            blurredTextureCopyHelper.isProcessing.set(false);
            return;
        }
        try {
            try {
                final Bitmap bitmapProcessBitmap = blurredTextureCopyHelper.processBitmap(bitmap, blurSettings);
                blurredTextureCopyHelper.lastProcessingDuration = System.currentTimeMillis() - j;
                blurredTextureCopyHelper.adjustCopyInterval();
                if (!blurredTextureCopyHelper.isDestroyed.get() && bitmapProcessBitmap != null) {
                    Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.BlurredTextureCopyHelper$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            BlurredTextureCopyHelper.copyTexture$lambda$6$lambda$5(this.f$0, bitmapProcessBitmap, textureView);
                        }
                    });
                } else {
                    blurredTextureCopyHelper.isProcessing.set(false);
                }
            } catch (Exception unused) {
                blurredTextureCopyHelper.isProcessing.set(false);
            }
            bitmap.recycle();
        } catch (Throwable th) {
            bitmap.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyTexture$lambda$6$lambda$5(BlurredTextureCopyHelper blurredTextureCopyHelper, Bitmap bitmap, TextureView textureView) {
        if (!blurredTextureCopyHelper.isDestroyed.get()) {
            blurredTextureCopyHelper.renderBitmapToTextureView(bitmap, textureView);
        }
        blurredTextureCopyHelper.isProcessing.set(false);
    }

    private final Bitmap processBitmap(Bitmap bitmap, BlurSettings blurSettings) {
        Allocation allocationCreateTyped;
        int width = (int) (bitmap.getWidth() * blurSettings.getScaleFactor());
        int height = (int) (bitmap.getHeight() * blurSettings.getScaleFactor());
        Bitmap bitmapCreateScaledBitmap = this.cachedScaledBitmap;
        if (bitmapCreateScaledBitmap == null || this.cachedWidth != width || this.cachedHeight != height) {
            if (bitmapCreateScaledBitmap != null) {
                bitmapCreateScaledBitmap.recycle();
            }
            this.cachedWidth = width;
            this.cachedHeight = height;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, false);
            this.cachedScaledBitmap = bitmapCreateScaledBitmap;
        } else if (bitmapCreateScaledBitmap != null) {
            bitmapCreateScaledBitmap.eraseColor(0);
            new Canvas(bitmapCreateScaledBitmap).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, width, height), (Paint) null);
        } else {
            bitmapCreateScaledBitmap = null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return bitmapCreateScaledBitmap;
        }
        Allocation allocationCreateFromBitmap = this.cachedInput;
        if (allocationCreateFromBitmap == null || this.cachedOutput == null || this.cachedWidth != width || this.cachedHeight != height) {
            if (allocationCreateFromBitmap != null) {
                allocationCreateFromBitmap.destroy();
            }
            Allocation allocation = this.cachedOutput;
            if (allocation != null) {
                allocation.destroy();
            }
            allocationCreateFromBitmap = Allocation.createFromBitmap(getRenderScript(), bitmapCreateScaledBitmap);
            allocationCreateTyped = Allocation.createTyped(getRenderScript(), allocationCreateFromBitmap.getType());
            this.cachedInput = allocationCreateFromBitmap;
            this.cachedOutput = allocationCreateTyped;
        } else {
            Intrinsics.checkNotNull(allocationCreateFromBitmap);
            Allocation allocation2 = this.cachedOutput;
            Intrinsics.checkNotNull(allocation2);
            allocationCreateFromBitmap.copyFrom(bitmapCreateScaledBitmap);
            allocationCreateTyped = allocation2;
        }
        getBlurScript().setRadius(blurSettings.getRadius());
        getBlurScript().setInput(allocationCreateFromBitmap);
        getBlurScript().forEach(allocationCreateTyped);
        BitmapPool bitmapPool = BitmapPool.INSTANCE;
        Bitmap bitmapObtain = bitmapPool.obtain(width, height, Bitmap.Config.ARGB_8888);
        allocationCreateTyped.copyTo(bitmapObtain);
        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapObtain, bitmap.getWidth(), bitmap.getHeight(), true);
        bitmapPool.recycle(bitmapObtain);
        return bitmapCreateScaledBitmap2;
    }

    private final void renderBitmapToTextureView(Bitmap bitmap, TextureView textureView) {
        if (!this.isDestroyed.get() && textureView.isAvailable()) {
            try {
                Canvas canvasLockCanvas = textureView.lockCanvas();
                if (canvasLockCanvas == null) {
                    return;
                }
                try {
                    canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    float f = width;
                    float width2 = bitmap.getWidth();
                    float f2 = height;
                    float height2 = bitmap.getHeight();
                    float fMax = Math.max(f / width2, f2 / height2);
                    float f3 = width2 * fMax;
                    float f4 = height2 * fMax;
                    float f5 = 2;
                    float f6 = (f - f3) / f5;
                    float f7 = (f2 - f4) / f5;
                    canvasLockCanvas.drawBitmap(bitmap, (Rect) null, new RectF(f6, f7, f3 + f6, f4 + f7), this.paint);
                } finally {
                    try {
                        textureView.unlockCanvasAndPost(canvasLockCanvas);
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    public final void destroy() {
        this.isDestroyed.set(true);
        try {
            this.executor.shutdown();
            if (!this.executor.awaitTermination(500L, TimeUnit.MILLISECONDS)) {
                Napier.w$default(Napier.INSTANCE, "Executor didn't finish in time, forcing shutdown", null, null, 6, null);
                this.executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            Napier.w$default(Napier.INSTANCE, "Interrupted while waiting for executor", e, null, 4, null);
            this.executor.shutdownNow();
        }
        try {
            Allocation allocation = this.cachedInput;
            if (allocation != null) {
                allocation.destroy();
            }
            Allocation allocation2 = this.cachedOutput;
            if (allocation2 != null) {
                allocation2.destroy();
            }
            Bitmap bitmap = this.cachedScaledBitmap;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.cachedInput = null;
            this.cachedOutput = null;
            this.cachedScaledBitmap = null;
            getRenderScript().destroy();
            Napier.d$default(Napier.INSTANCE, "BlurredTextureCopyHelper destroyed successfully", null, null, 6, null);
        } catch (Exception e2) {
            Napier.w$default(Napier.INSTANCE, "Error destroying blur helper", e2, null, 4, null);
        }
    }
}

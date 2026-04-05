package org.telegram.ui.Components;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.DispatchQueuePool;
import org.telegram.messenger.DispatchQueuePoolBackground;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.BitmapsCache;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;

/* JADX INFO: loaded from: classes6.dex */
public class RLottieDrawable extends BitmapDrawable implements Animatable, BitmapsCache.Cacheable {
    public static DispatchQueue lottieCacheGenerateQueue;
    private boolean allowDrawFramesWhileCacheGenerating;
    private boolean allowVibration;
    private boolean applyTransformation;
    private boolean applyingLayerColors;
    NativePtrArgs args;
    protected int autoRepeat;
    protected int autoRepeatCount;
    protected int autoRepeatPlayCount;
    protected long autoRepeatTimeout;
    protected volatile Bitmap backgroundBitmap;
    private Paint[] backgroundPaint;
    BitmapsCache bitmapsCache;
    protected Runnable cacheGenerateTask;
    private boolean createdForFirstFrame;
    protected int currentFrame;
    protected int customEndFrame;
    private boolean decodeSingleFrame;
    protected boolean destroyAfterLoading;
    protected boolean destroyWhenDone;
    protected int diceSwitchFramesCount;
    private boolean doNotRemoveInvalidOnFrameReady;
    private final RectF dstRect;
    private RectF[] dstRectBackground;
    private boolean fallbackCache;
    File file;
    private int finishFrame;
    private boolean forceFrameRedraw;
    protected CountDownLatch frameWaitSync;
    private boolean genCacheSend;
    int generateCacheFramePointer;
    long generateCacheNativePtr;
    boolean generatingCache;
    protected final int height;
    private boolean invalidateOnProgressSet;
    protected int isDice;
    private boolean isInvalid;
    protected volatile boolean isRecycled;
    protected volatile boolean isRunning;
    private long lastFrameTime;
    protected Runnable loadFrameRunnable;
    protected Runnable loadFrameTask;
    protected boolean loadingInBackground;
    private View masterParent;
    protected final int[] metaData;
    protected volatile long nativePtr;
    private boolean needScale;
    private HashMap newColorUpdates;
    private int[] newReplaceColors;
    protected volatile boolean nextFrameIsLast;
    protected volatile Bitmap nextRenderingBitmap;
    private Runnable onAnimationEndListener;
    protected WeakReference onFinishCallback;
    private Runnable onFrameReadyRunnable;
    private final ArrayList parentViews;
    private volatile HashMap pendingColorUpdates;
    private int[] pendingReplaceColors;
    protected boolean playInDirectionOfCustomEndFrame;
    boolean precache;
    private Bitmap rawBackgroundBitmap;
    private int rawBackgroundBitmapFrame;
    protected volatile Bitmap renderingBitmap;
    private boolean resetVibrationAfterRestart;
    public boolean scaleByCanvas;
    private float scaleX;
    private float scaleY;
    protected int secondFramesCount;
    protected boolean secondLoadingInBackground;
    protected volatile long secondNativePtr;
    protected volatile boolean setLastFrame;
    public boolean shouldLimitFps;
    private boolean singleFrameDecoded;
    public boolean skipFrameUpdate;
    public android.graphics.Rect srcRect;
    protected int timeBetweenFrames;
    protected Runnable uiRunnable;
    private Runnable uiRunnableCacheFinished;
    private Runnable uiRunnableGenerateCache;
    protected Runnable uiRunnableNoFrame;
    private HashMap vibrationPattern;
    protected boolean waitingForNextTask;
    public Runnable whenCacheDone;
    protected final int width;
    protected static final Handler uiHandler = new Handler(Looper.getMainLooper());
    private static final DispatchQueuePool loadFrameRunnableQueue = new DispatchQueuePool(4);

    public static native long create(String str, String str2, int i, int i2, int[] iArr, boolean z, int[] iArr2, boolean z2, int i3);

    protected static native long createWithJson(String str, String str2, int[] iArr, int[] iArr2);

    public static native void destroy(long j);

    public static native double getDuration(String str, String str2);

    public static native int getFrame(long j, int i, Bitmap bitmap, int i2, int i3, int i4, boolean z);

    public static native long getFramesCount(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void replaceColors(long j, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void setLayerColor(long j, String str, int i);

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* JADX INFO: renamed from: org.telegram.ui.Components.RLottieDrawable$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RLottieDrawable.this.isRecycled) {
                return;
            }
            RLottieDrawable rLottieDrawable = RLottieDrawable.this;
            if (rLottieDrawable.destroyWhenDone || !rLottieDrawable.canLoadFrames()) {
                return;
            }
            RLottieDrawable rLottieDrawable2 = RLottieDrawable.this;
            if (rLottieDrawable2.cacheGenerateTask == null) {
                rLottieDrawable2.generatingCache = true;
                if (RLottieDrawable.lottieCacheGenerateQueue == null) {
                    RLottieDrawable.createCacheGenQueue();
                }
                BitmapsCache.incrementTaskCounter();
                DispatchQueue dispatchQueue = RLottieDrawable.lottieCacheGenerateQueue;
                RLottieDrawable rLottieDrawable3 = RLottieDrawable.this;
                Runnable runnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$run$0();
                    }
                };
                rLottieDrawable3.cacheGenerateTask = runnable;
                dispatchQueue.postRunnable(runnable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            try {
                BitmapsCache bitmapsCache = RLottieDrawable.this.bitmapsCache;
                if (bitmapsCache != null) {
                    bitmapsCache.createCache();
                }
            } catch (Throwable unused) {
            }
            RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableCacheFinished);
        }
    }

    public static void createCacheGenQueue() {
        lottieCacheGenerateQueue = new DispatchQueue("cache generator queue");
    }

    protected void checkRunningTasks() {
        Runnable runnable = this.cacheGenerateTask;
        if (runnable != null) {
            lottieCacheGenerateQueue.cancelRunnable(runnable);
            BitmapsCache.decrementTaskCounter();
            this.cacheGenerateTask = null;
        }
        if (hasParentView() || this.nextRenderingBitmap == null || this.loadFrameTask == null) {
            return;
        }
        this.loadFrameTask = null;
        this.nextRenderingBitmap = null;
    }

    protected void decodeFrameFinishedInternal() {
        if (this.destroyWhenDone) {
            checkRunningTasks();
            if (this.loadFrameTask == null && this.cacheGenerateTask == null && this.nativePtr != 0) {
                recycleNativePtr(true);
            }
        }
        if ((this.nativePtr == 0 || this.fallbackCache) && this.secondNativePtr == 0 && this.bitmapsCache == null) {
            recycleResources();
            return;
        }
        this.waitingForNextTask = true;
        if (!hasParentView()) {
            stop();
        }
        if (this.isRunning) {
            scheduleNextGetFrame();
        }
    }

    private void recycleNativePtr(boolean z) {
        final long j = this.nativePtr;
        final long j2 = this.secondNativePtr;
        this.nativePtr = 0L;
        this.secondNativePtr = 0L;
        if (j == 0 && j2 == 0) {
            return;
        }
        if (z) {
            DispatchQueuePoolBackground.execute(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    RLottieDrawable.lambda$recycleNativePtr$0(j, j2);
                }
            });
        } else {
            Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    RLottieDrawable.lambda$recycleNativePtr$1(j, j2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$recycleNativePtr$0(long j, long j2) {
        if (j != 0) {
            destroy(j);
        }
        if (j2 != 0) {
            destroy(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$recycleNativePtr$1(long j, long j2) {
        if (j != 0) {
            destroy(j);
        }
        if (j2 != 0) {
            destroy(j2);
        }
    }

    protected void recycleResources() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.renderingBitmap);
        arrayList.add(this.backgroundBitmap);
        arrayList.add(this.nextRenderingBitmap);
        this.nextRenderingBitmap = null;
        this.renderingBitmap = null;
        this.backgroundBitmap = null;
        AndroidUtilities.recycleBitmaps(arrayList);
        if (this.onAnimationEndListener != null) {
            this.onAnimationEndListener = null;
        }
    }

    public void setOnFinishCallback(Runnable runnable, int i) {
        if (runnable != null) {
            this.onFinishCallback = new WeakReference(runnable);
            this.finishFrame = i;
        } else if (this.onFinishCallback != null) {
            this.onFinishCallback = null;
        }
    }

    public RLottieDrawable(File file, int i, int i2, BitmapsCache.CacheOptions cacheOptions, boolean z, int[] iArr, int i3) {
        char c;
        int[] iArr2;
        int[] iArr3 = new int[3];
        this.metaData = iArr3;
        this.customEndFrame = -1;
        this.newColorUpdates = new HashMap();
        this.pendingColorUpdates = new HashMap();
        this.resetVibrationAfterRestart = false;
        this.allowVibration = true;
        this.parentViews = new ArrayList();
        this.diceSwitchFramesCount = -1;
        this.autoRepeat = 1;
        this.autoRepeatCount = -1;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dstRect = new RectF();
        this.dstRectBackground = new RectF[2];
        this.backgroundPaint = new Paint[2];
        this.uiRunnableNoFrame = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.loadFrameTask = null;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.2
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.singleFrameDecoded = true;
                rLottieDrawable.invalidateInternal();
                RLottieDrawable.this.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnableGenerateCache = new AnonymousClass3();
        this.uiRunnableCacheFinished = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.4
            @Override // java.lang.Runnable
            public void run() {
                if (RLottieDrawable.this.cacheGenerateTask != null) {
                    BitmapsCache.decrementTaskCounter();
                    RLottieDrawable.this.cacheGenerateTask = null;
                }
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.generatingCache = false;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.whenCacheDone;
                if (runnable != null) {
                    runnable.run();
                    RLottieDrawable.this.whenCacheDone = null;
                }
            }
        };
        this.loadFrameRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.5
            private long lastUpdate = 0;

            @Override // java.lang.Runnable
            public void run() {
                long j;
                int frame;
                BitmapsCache bitmapsCache;
                if (RLottieDrawable.this.isRecycled) {
                    return;
                }
                if (RLottieDrawable.this.canLoadFrames()) {
                    RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                    if (rLottieDrawable.isDice != 2 || rLottieDrawable.secondNativePtr != 0) {
                        if (RLottieDrawable.this.backgroundBitmap == null) {
                            try {
                                RLottieDrawable rLottieDrawable2 = RLottieDrawable.this;
                                rLottieDrawable2.backgroundBitmap = Bitmap.createBitmap(rLottieDrawable2.width, rLottieDrawable2.height, Bitmap.Config.ARGB_8888);
                            } catch (Throwable th) {
                                FileLog.e(th);
                            }
                        }
                        if (RLottieDrawable.this.backgroundBitmap != null) {
                            try {
                                if (!RLottieDrawable.this.pendingColorUpdates.isEmpty()) {
                                    for (Map.Entry entry : RLottieDrawable.this.pendingColorUpdates.entrySet()) {
                                        RLottieDrawable.setLayerColor(RLottieDrawable.this.nativePtr, (String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                                    }
                                    RLottieDrawable.this.pendingColorUpdates.clear();
                                }
                            } catch (Exception unused) {
                            }
                            RLottieDrawable rLottieDrawable3 = RLottieDrawable.this;
                            if (rLottieDrawable3.pendingReplaceColors != null && rLottieDrawable3.nativePtr != 0) {
                                RLottieDrawable.replaceColors(RLottieDrawable.this.nativePtr, RLottieDrawable.this.pendingReplaceColors);
                                RLottieDrawable.this.pendingReplaceColors = null;
                            }
                            try {
                                RLottieDrawable rLottieDrawable4 = RLottieDrawable.this;
                                int i4 = rLottieDrawable4.isDice;
                                if (i4 != 1 && i4 == 2) {
                                    j = rLottieDrawable4.secondNativePtr;
                                    if (RLottieDrawable.this.setLastFrame) {
                                        RLottieDrawable rLottieDrawable5 = RLottieDrawable.this;
                                        rLottieDrawable5.currentFrame = rLottieDrawable5.secondFramesCount - 1;
                                    }
                                } else {
                                    j = rLottieDrawable4.nativePtr;
                                }
                                long j2 = j;
                                int i5 = RLottieDrawable.this.shouldLimitFps ? 2 : 1;
                                System.currentTimeMillis();
                                RLottieDrawable rLottieDrawable6 = RLottieDrawable.this;
                                if (rLottieDrawable6.precache && (bitmapsCache = rLottieDrawable6.bitmapsCache) != null) {
                                    try {
                                        frame = bitmapsCache.getFrame(rLottieDrawable6.currentFrame / i5, rLottieDrawable6.backgroundBitmap);
                                        try {
                                            if (!RLottieDrawable.this.bitmapsCache.needGenCache()) {
                                                RLottieDrawable rLottieDrawable7 = RLottieDrawable.this;
                                                if (rLottieDrawable7.allowDrawFramesWhileCacheGenerating && rLottieDrawable7.nativePtr != 0) {
                                                    RLottieDrawable.destroy(RLottieDrawable.this.nativePtr);
                                                    RLottieDrawable.this.nativePtr = 0L;
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            FileLog.e(e);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        frame = 0;
                                    }
                                } else {
                                    int i6 = rLottieDrawable6.currentFrame;
                                    Bitmap bitmap = rLottieDrawable6.backgroundBitmap;
                                    RLottieDrawable rLottieDrawable8 = RLottieDrawable.this;
                                    frame = RLottieDrawable.getFrame(j2, i6, bitmap, rLottieDrawable8.width, rLottieDrawable8.height, rLottieDrawable8.backgroundBitmap.getRowBytes(), true);
                                }
                                BitmapsCache bitmapsCache2 = RLottieDrawable.this.bitmapsCache;
                                if (bitmapsCache2 != null && bitmapsCache2.needGenCache()) {
                                    RLottieDrawable rLottieDrawable9 = RLottieDrawable.this;
                                    if (!rLottieDrawable9.genCacheSend) {
                                        rLottieDrawable9.genCacheSend = true;
                                        RLottieDrawable.uiHandler.post(rLottieDrawable9.uiRunnableGenerateCache);
                                    }
                                    RLottieDrawable rLottieDrawable10 = RLottieDrawable.this;
                                    if (rLottieDrawable10.allowDrawFramesWhileCacheGenerating) {
                                        if (rLottieDrawable10.nativePtr == 0) {
                                            RLottieDrawable rLottieDrawable11 = RLottieDrawable.this;
                                            String string = rLottieDrawable11.args.file.toString();
                                            RLottieDrawable rLottieDrawable12 = RLottieDrawable.this;
                                            NativePtrArgs nativePtrArgs = rLottieDrawable12.args;
                                            rLottieDrawable11.nativePtr = RLottieDrawable.create(string, nativePtrArgs.json, rLottieDrawable12.width, rLottieDrawable12.height, new int[3], false, nativePtrArgs.colorReplacement, false, nativePtrArgs.fitzModifier);
                                        }
                                        long j3 = RLottieDrawable.this.nativePtr;
                                        RLottieDrawable rLottieDrawable13 = RLottieDrawable.this;
                                        int i7 = rLottieDrawable13.currentFrame;
                                        Bitmap bitmap2 = rLottieDrawable13.backgroundBitmap;
                                        RLottieDrawable rLottieDrawable14 = RLottieDrawable.this;
                                        frame = RLottieDrawable.getFrame(j3, i7, bitmap2, rLottieDrawable14.width, rLottieDrawable14.height, rLottieDrawable14.backgroundBitmap.getRowBytes(), true);
                                    } else {
                                        frame = -1;
                                    }
                                }
                                if (frame == -1) {
                                    RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
                                    CountDownLatch countDownLatch = RLottieDrawable.this.frameWaitSync;
                                    if (countDownLatch != null) {
                                        countDownLatch.countDown();
                                        return;
                                    }
                                    return;
                                }
                                RLottieDrawable rLottieDrawable15 = RLottieDrawable.this;
                                rLottieDrawable15.nextRenderingBitmap = rLottieDrawable15.backgroundBitmap;
                                RLottieDrawable rLottieDrawable16 = RLottieDrawable.this;
                                int i8 = rLottieDrawable16.isDice;
                                if (i8 == 1) {
                                    int i9 = rLottieDrawable16.currentFrame + i5;
                                    int i10 = rLottieDrawable16.diceSwitchFramesCount;
                                    if (i10 == -1) {
                                        i10 = rLottieDrawable16.metaData[0];
                                    }
                                    if (i9 < i10) {
                                        rLottieDrawable16.currentFrame = i9;
                                    } else {
                                        rLottieDrawable16.currentFrame = 0;
                                        rLottieDrawable16.nextFrameIsLast = false;
                                        if (RLottieDrawable.this.secondNativePtr != 0) {
                                            RLottieDrawable.this.isDice = 2;
                                        }
                                        RLottieDrawable rLottieDrawable17 = RLottieDrawable.this;
                                        if (rLottieDrawable17.resetVibrationAfterRestart) {
                                            rLottieDrawable17.vibrationPattern = null;
                                            rLottieDrawable17.resetVibrationAfterRestart = false;
                                        }
                                    }
                                } else if (i8 == 2) {
                                    int i11 = rLottieDrawable16.currentFrame + i5;
                                    if (i11 < rLottieDrawable16.secondFramesCount) {
                                        rLottieDrawable16.currentFrame = i11;
                                    } else {
                                        rLottieDrawable16.nextFrameIsLast = true;
                                        RLottieDrawable.this.autoRepeatPlayCount++;
                                    }
                                } else {
                                    int i12 = rLottieDrawable16.customEndFrame;
                                    if (i12 >= 0 && rLottieDrawable16.playInDirectionOfCustomEndFrame) {
                                        int i13 = rLottieDrawable16.currentFrame;
                                        if (i13 > i12) {
                                            int i14 = i13 - i5;
                                            if (i14 >= i12) {
                                                rLottieDrawable16.currentFrame = i14;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        } else {
                                            int i15 = i13 + i5;
                                            if (i15 < i12) {
                                                rLottieDrawable16.currentFrame = i15;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    } else {
                                        int i16 = rLottieDrawable16.currentFrame + i5;
                                        if (i12 < 0) {
                                            i12 = rLottieDrawable16.metaData[0];
                                        }
                                        if (i16 < i12) {
                                            if (rLottieDrawable16.autoRepeat == 3) {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.autoRepeatPlayCount++;
                                            } else {
                                                rLottieDrawable16.currentFrame = i16;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            }
                                        } else {
                                            int i17 = rLottieDrawable16.autoRepeat;
                                            if (i17 == 1) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                                RLottieDrawable rLottieDrawable18 = RLottieDrawable.this;
                                                if (rLottieDrawable18.resetVibrationAfterRestart) {
                                                    rLottieDrawable18.vibrationPattern = null;
                                                    rLottieDrawable18.resetVibrationAfterRestart = false;
                                                }
                                                int i18 = rLottieDrawable18.autoRepeatCount;
                                                if (i18 > 0) {
                                                    rLottieDrawable18.autoRepeatCount = i18 - 1;
                                                }
                                            } else if (i17 == 2) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable rLottieDrawable19 = RLottieDrawable.this;
                                                rLottieDrawable19.autoRepeatPlayCount++;
                                                if (rLottieDrawable19.resetVibrationAfterRestart) {
                                                    rLottieDrawable19.vibrationPattern = null;
                                                    rLottieDrawable19.resetVibrationAfterRestart = false;
                                                }
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                FileLog.e(e3);
                            }
                        }
                        RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnable);
                        CountDownLatch countDownLatch2 = RLottieDrawable.this.frameWaitSync;
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                            return;
                        }
                        return;
                    }
                }
                CountDownLatch countDownLatch3 = RLottieDrawable.this.frameWaitSync;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
            }
        };
        this.srcRect = new android.graphics.Rect();
        this.rawBackgroundBitmapFrame = -1;
        this.width = i;
        this.height = i2;
        this.shouldLimitFps = z;
        this.precache = cacheOptions != null;
        this.fallbackCache = cacheOptions != null && cacheOptions.fallback;
        this.createdForFirstFrame = cacheOptions != null && cacheOptions.firstFrame;
        getPaint().setFlags(2);
        this.file = file;
        if (this.precache && lottieCacheGenerateQueue == null) {
            createCacheGenQueue();
        }
        if (this.precache) {
            NativePtrArgs nativePtrArgs = new NativePtrArgs();
            this.args = nativePtrArgs;
            nativePtrArgs.file = file.getAbsoluteFile();
            NativePtrArgs nativePtrArgs2 = this.args;
            nativePtrArgs2.json = null;
            nativePtrArgs2.colorReplacement = iArr;
            nativePtrArgs2.fitzModifier = i3;
            if (this.createdForFirstFrame) {
                return;
            }
            parseLottieMetadata(file, null, iArr3);
            if (this.shouldLimitFps && iArr3[1] < 60) {
                this.shouldLimitFps = false;
            }
            this.bitmapsCache = new BitmapsCache(file, this, cacheOptions, i, i2, !z);
            c = 1;
            iArr2 = iArr3;
        } else {
            c = 1;
            iArr2 = iArr3;
            this.nativePtr = create(file.getAbsolutePath(), null, i, i2, iArr3, this.precache, iArr, this.shouldLimitFps, i3);
            if (this.nativePtr == 0) {
                FileLog.d("RLottieDrawable nativePtr == 0 " + file.getAbsolutePath() + " remove file");
                file.delete();
            }
            if (this.shouldLimitFps && iArr2[1] < 60) {
                this.shouldLimitFps = false;
            }
        }
        this.timeBetweenFrames = Math.max(this.shouldLimitFps ? 33 : 16, (int) (1000.0f / iArr2[c]));
    }

    public RLottieDrawable(File file, String str, int i, int i2, BitmapsCache.CacheOptions cacheOptions, boolean z, int[] iArr, int i3) {
        char c;
        int[] iArr2;
        int[] iArr3 = new int[3];
        this.metaData = iArr3;
        this.customEndFrame = -1;
        this.newColorUpdates = new HashMap();
        this.pendingColorUpdates = new HashMap();
        this.resetVibrationAfterRestart = false;
        this.allowVibration = true;
        this.parentViews = new ArrayList();
        this.diceSwitchFramesCount = -1;
        this.autoRepeat = 1;
        this.autoRepeatCount = -1;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dstRect = new RectF();
        this.dstRectBackground = new RectF[2];
        this.backgroundPaint = new Paint[2];
        this.uiRunnableNoFrame = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.loadFrameTask = null;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.2
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.singleFrameDecoded = true;
                rLottieDrawable.invalidateInternal();
                RLottieDrawable.this.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnableGenerateCache = new AnonymousClass3();
        this.uiRunnableCacheFinished = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.4
            @Override // java.lang.Runnable
            public void run() {
                if (RLottieDrawable.this.cacheGenerateTask != null) {
                    BitmapsCache.decrementTaskCounter();
                    RLottieDrawable.this.cacheGenerateTask = null;
                }
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.generatingCache = false;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.whenCacheDone;
                if (runnable != null) {
                    runnable.run();
                    RLottieDrawable.this.whenCacheDone = null;
                }
            }
        };
        this.loadFrameRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.5
            private long lastUpdate = 0;

            @Override // java.lang.Runnable
            public void run() {
                long j;
                int frame;
                BitmapsCache bitmapsCache;
                if (RLottieDrawable.this.isRecycled) {
                    return;
                }
                if (RLottieDrawable.this.canLoadFrames()) {
                    RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                    if (rLottieDrawable.isDice != 2 || rLottieDrawable.secondNativePtr != 0) {
                        if (RLottieDrawable.this.backgroundBitmap == null) {
                            try {
                                RLottieDrawable rLottieDrawable2 = RLottieDrawable.this;
                                rLottieDrawable2.backgroundBitmap = Bitmap.createBitmap(rLottieDrawable2.width, rLottieDrawable2.height, Bitmap.Config.ARGB_8888);
                            } catch (Throwable th) {
                                FileLog.e(th);
                            }
                        }
                        if (RLottieDrawable.this.backgroundBitmap != null) {
                            try {
                                if (!RLottieDrawable.this.pendingColorUpdates.isEmpty()) {
                                    for (Map.Entry entry : RLottieDrawable.this.pendingColorUpdates.entrySet()) {
                                        RLottieDrawable.setLayerColor(RLottieDrawable.this.nativePtr, (String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                                    }
                                    RLottieDrawable.this.pendingColorUpdates.clear();
                                }
                            } catch (Exception unused) {
                            }
                            RLottieDrawable rLottieDrawable3 = RLottieDrawable.this;
                            if (rLottieDrawable3.pendingReplaceColors != null && rLottieDrawable3.nativePtr != 0) {
                                RLottieDrawable.replaceColors(RLottieDrawable.this.nativePtr, RLottieDrawable.this.pendingReplaceColors);
                                RLottieDrawable.this.pendingReplaceColors = null;
                            }
                            try {
                                RLottieDrawable rLottieDrawable4 = RLottieDrawable.this;
                                int i4 = rLottieDrawable4.isDice;
                                if (i4 != 1 && i4 == 2) {
                                    j = rLottieDrawable4.secondNativePtr;
                                    if (RLottieDrawable.this.setLastFrame) {
                                        RLottieDrawable rLottieDrawable5 = RLottieDrawable.this;
                                        rLottieDrawable5.currentFrame = rLottieDrawable5.secondFramesCount - 1;
                                    }
                                } else {
                                    j = rLottieDrawable4.nativePtr;
                                }
                                long j2 = j;
                                int i5 = RLottieDrawable.this.shouldLimitFps ? 2 : 1;
                                System.currentTimeMillis();
                                RLottieDrawable rLottieDrawable6 = RLottieDrawable.this;
                                if (rLottieDrawable6.precache && (bitmapsCache = rLottieDrawable6.bitmapsCache) != null) {
                                    try {
                                        frame = bitmapsCache.getFrame(rLottieDrawable6.currentFrame / i5, rLottieDrawable6.backgroundBitmap);
                                        try {
                                            if (!RLottieDrawable.this.bitmapsCache.needGenCache()) {
                                                RLottieDrawable rLottieDrawable7 = RLottieDrawable.this;
                                                if (rLottieDrawable7.allowDrawFramesWhileCacheGenerating && rLottieDrawable7.nativePtr != 0) {
                                                    RLottieDrawable.destroy(RLottieDrawable.this.nativePtr);
                                                    RLottieDrawable.this.nativePtr = 0L;
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            FileLog.e(e);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        frame = 0;
                                    }
                                } else {
                                    int i6 = rLottieDrawable6.currentFrame;
                                    Bitmap bitmap = rLottieDrawable6.backgroundBitmap;
                                    RLottieDrawable rLottieDrawable8 = RLottieDrawable.this;
                                    frame = RLottieDrawable.getFrame(j2, i6, bitmap, rLottieDrawable8.width, rLottieDrawable8.height, rLottieDrawable8.backgroundBitmap.getRowBytes(), true);
                                }
                                BitmapsCache bitmapsCache2 = RLottieDrawable.this.bitmapsCache;
                                if (bitmapsCache2 != null && bitmapsCache2.needGenCache()) {
                                    RLottieDrawable rLottieDrawable9 = RLottieDrawable.this;
                                    if (!rLottieDrawable9.genCacheSend) {
                                        rLottieDrawable9.genCacheSend = true;
                                        RLottieDrawable.uiHandler.post(rLottieDrawable9.uiRunnableGenerateCache);
                                    }
                                    RLottieDrawable rLottieDrawable10 = RLottieDrawable.this;
                                    if (rLottieDrawable10.allowDrawFramesWhileCacheGenerating) {
                                        if (rLottieDrawable10.nativePtr == 0) {
                                            RLottieDrawable rLottieDrawable11 = RLottieDrawable.this;
                                            String string = rLottieDrawable11.args.file.toString();
                                            RLottieDrawable rLottieDrawable12 = RLottieDrawable.this;
                                            NativePtrArgs nativePtrArgs = rLottieDrawable12.args;
                                            rLottieDrawable11.nativePtr = RLottieDrawable.create(string, nativePtrArgs.json, rLottieDrawable12.width, rLottieDrawable12.height, new int[3], false, nativePtrArgs.colorReplacement, false, nativePtrArgs.fitzModifier);
                                        }
                                        long j3 = RLottieDrawable.this.nativePtr;
                                        RLottieDrawable rLottieDrawable13 = RLottieDrawable.this;
                                        int i7 = rLottieDrawable13.currentFrame;
                                        Bitmap bitmap2 = rLottieDrawable13.backgroundBitmap;
                                        RLottieDrawable rLottieDrawable14 = RLottieDrawable.this;
                                        frame = RLottieDrawable.getFrame(j3, i7, bitmap2, rLottieDrawable14.width, rLottieDrawable14.height, rLottieDrawable14.backgroundBitmap.getRowBytes(), true);
                                    } else {
                                        frame = -1;
                                    }
                                }
                                if (frame == -1) {
                                    RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
                                    CountDownLatch countDownLatch = RLottieDrawable.this.frameWaitSync;
                                    if (countDownLatch != null) {
                                        countDownLatch.countDown();
                                        return;
                                    }
                                    return;
                                }
                                RLottieDrawable rLottieDrawable15 = RLottieDrawable.this;
                                rLottieDrawable15.nextRenderingBitmap = rLottieDrawable15.backgroundBitmap;
                                RLottieDrawable rLottieDrawable16 = RLottieDrawable.this;
                                int i8 = rLottieDrawable16.isDice;
                                if (i8 == 1) {
                                    int i9 = rLottieDrawable16.currentFrame + i5;
                                    int i10 = rLottieDrawable16.diceSwitchFramesCount;
                                    if (i10 == -1) {
                                        i10 = rLottieDrawable16.metaData[0];
                                    }
                                    if (i9 < i10) {
                                        rLottieDrawable16.currentFrame = i9;
                                    } else {
                                        rLottieDrawable16.currentFrame = 0;
                                        rLottieDrawable16.nextFrameIsLast = false;
                                        if (RLottieDrawable.this.secondNativePtr != 0) {
                                            RLottieDrawable.this.isDice = 2;
                                        }
                                        RLottieDrawable rLottieDrawable17 = RLottieDrawable.this;
                                        if (rLottieDrawable17.resetVibrationAfterRestart) {
                                            rLottieDrawable17.vibrationPattern = null;
                                            rLottieDrawable17.resetVibrationAfterRestart = false;
                                        }
                                    }
                                } else if (i8 == 2) {
                                    int i11 = rLottieDrawable16.currentFrame + i5;
                                    if (i11 < rLottieDrawable16.secondFramesCount) {
                                        rLottieDrawable16.currentFrame = i11;
                                    } else {
                                        rLottieDrawable16.nextFrameIsLast = true;
                                        RLottieDrawable.this.autoRepeatPlayCount++;
                                    }
                                } else {
                                    int i12 = rLottieDrawable16.customEndFrame;
                                    if (i12 >= 0 && rLottieDrawable16.playInDirectionOfCustomEndFrame) {
                                        int i13 = rLottieDrawable16.currentFrame;
                                        if (i13 > i12) {
                                            int i14 = i13 - i5;
                                            if (i14 >= i12) {
                                                rLottieDrawable16.currentFrame = i14;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        } else {
                                            int i15 = i13 + i5;
                                            if (i15 < i12) {
                                                rLottieDrawable16.currentFrame = i15;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    } else {
                                        int i16 = rLottieDrawable16.currentFrame + i5;
                                        if (i12 < 0) {
                                            i12 = rLottieDrawable16.metaData[0];
                                        }
                                        if (i16 < i12) {
                                            if (rLottieDrawable16.autoRepeat == 3) {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.autoRepeatPlayCount++;
                                            } else {
                                                rLottieDrawable16.currentFrame = i16;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            }
                                        } else {
                                            int i17 = rLottieDrawable16.autoRepeat;
                                            if (i17 == 1) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                                RLottieDrawable rLottieDrawable18 = RLottieDrawable.this;
                                                if (rLottieDrawable18.resetVibrationAfterRestart) {
                                                    rLottieDrawable18.vibrationPattern = null;
                                                    rLottieDrawable18.resetVibrationAfterRestart = false;
                                                }
                                                int i18 = rLottieDrawable18.autoRepeatCount;
                                                if (i18 > 0) {
                                                    rLottieDrawable18.autoRepeatCount = i18 - 1;
                                                }
                                            } else if (i17 == 2) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable rLottieDrawable19 = RLottieDrawable.this;
                                                rLottieDrawable19.autoRepeatPlayCount++;
                                                if (rLottieDrawable19.resetVibrationAfterRestart) {
                                                    rLottieDrawable19.vibrationPattern = null;
                                                    rLottieDrawable19.resetVibrationAfterRestart = false;
                                                }
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                FileLog.e(e3);
                            }
                        }
                        RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnable);
                        CountDownLatch countDownLatch2 = RLottieDrawable.this.frameWaitSync;
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                            return;
                        }
                        return;
                    }
                }
                CountDownLatch countDownLatch3 = RLottieDrawable.this.frameWaitSync;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
            }
        };
        this.srcRect = new android.graphics.Rect();
        this.rawBackgroundBitmapFrame = -1;
        this.width = i;
        this.height = i2;
        this.shouldLimitFps = z;
        this.precache = cacheOptions != null;
        this.createdForFirstFrame = cacheOptions != null && cacheOptions.firstFrame;
        getPaint().setFlags(2);
        if (this.precache && lottieCacheGenerateQueue == null) {
            createCacheGenQueue();
        }
        if (this.precache) {
            NativePtrArgs nativePtrArgs = new NativePtrArgs();
            this.args = nativePtrArgs;
            nativePtrArgs.file = file.getAbsoluteFile();
            NativePtrArgs nativePtrArgs2 = this.args;
            nativePtrArgs2.json = str;
            nativePtrArgs2.colorReplacement = iArr;
            nativePtrArgs2.fitzModifier = i3;
            if (this.createdForFirstFrame) {
                return;
            }
            parseLottieMetadata(file, str, iArr3);
            if (this.shouldLimitFps && iArr3[1] < 60) {
                this.shouldLimitFps = false;
            }
            this.bitmapsCache = new BitmapsCache(file, this, cacheOptions, i, i2, !z);
            c = 1;
            iArr2 = iArr3;
        } else {
            c = 1;
            iArr2 = iArr3;
            this.nativePtr = create(file.getAbsolutePath(), str, i, i2, iArr3, this.precache, iArr, this.shouldLimitFps, i3);
            if (this.nativePtr == 0) {
                FileLog.d("RLottieDrawable nativePtr == 0 " + file.getAbsolutePath() + " remove file");
                file.delete();
            }
            if (this.shouldLimitFps && iArr2[1] < 60) {
                this.shouldLimitFps = false;
            }
        }
        this.timeBetweenFrames = Math.max(this.shouldLimitFps ? 33 : 16, (int) (1000.0f / iArr2[c]));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parseLottieMetadata(java.io.File r15, java.lang.String r16, int[] r17) {
        /*
            r14 = this;
            r1 = r14
            r2 = 0
            android.util.JsonReader r3 = new android.util.JsonReader     // Catch: java.lang.Exception -> L7e
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.lang.Exception -> L7e
            java.io.File r4 = r15.getAbsoluteFile()     // Catch: java.lang.Exception -> L7e
            r0.<init>(r4)     // Catch: java.lang.Exception -> L7e
            r3.<init>(r0)     // Catch: java.lang.Exception -> L7e
            r3.beginObject()     // Catch: java.lang.Throwable -> L3f
            r4 = 4629137466983448576(0x403e000000000000, double:30.0)
            r6 = 0
            r8 = r6
        L18:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L3f
            r10 = 1
            if (r0 == 0) goto L70
            java.lang.String r0 = r3.nextName()     // Catch: java.lang.Throwable -> L3f
            int r11 = r0.hashCode()     // Catch: java.lang.Throwable -> L3f
            r12 = 3276(0xccc, float:4.59E-42)
            r13 = 2
            if (r11 == r12) goto L4c
            r12 = 3367(0xd27, float:4.718E-42)
            if (r11 == r12) goto L42
            r12 = 3553(0xde1, float:4.979E-42)
            if (r11 == r12) goto L35
            goto L56
        L35:
            java.lang.String r11 = "op"
            boolean r0 = r0.equals(r11)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L56
            r0 = r10
            goto L57
        L3f:
            r0 = move-exception
            r4 = r0
            goto L80
        L42:
            java.lang.String r11 = "ip"
            boolean r0 = r0.equals(r11)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L56
            r0 = r2
            goto L57
        L4c:
            java.lang.String r11 = "fr"
            boolean r0 = r0.equals(r11)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L56
            r0 = r13
            goto L57
        L56:
            r0 = -1
        L57:
            if (r0 == 0) goto L6b
            if (r0 == r10) goto L66
            if (r0 == r13) goto L61
            r3.skipValue()     // Catch: java.lang.Throwable -> L3f
            goto L18
        L61:
            double r4 = r3.nextDouble()     // Catch: java.lang.Throwable -> L3f
            goto L18
        L66:
            double r6 = r3.nextDouble()     // Catch: java.lang.Throwable -> L3f
            goto L18
        L6b:
            double r8 = r3.nextDouble()     // Catch: java.lang.Throwable -> L3f
            goto L18
        L70:
            r3.endObject()     // Catch: java.lang.Throwable -> L3f
            r3.close()     // Catch: java.lang.Exception -> L7e
            double r6 = r6 - r8
            int r0 = (int) r6     // Catch: java.lang.Exception -> L7e
            r17[r2] = r0     // Catch: java.lang.Exception -> L7e
            int r0 = (int) r4     // Catch: java.lang.Exception -> L7e
            r17[r10] = r0     // Catch: java.lang.Exception -> L7e
            goto Laf
        L7e:
            r0 = move-exception
            goto L8a
        L80:
            r3.close()     // Catch: java.lang.Throwable -> L84
            goto L89
        L84:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch: java.lang.Exception -> L7e
        L89:
            throw r4     // Catch: java.lang.Exception -> L7e
        L8a:
            org.telegram.messenger.FileLog.e(r0, r2)
            java.lang.String r2 = r15.getAbsolutePath()
            int r4 = r1.width
            int r5 = r1.height
            org.telegram.ui.Components.RLottieDrawable$NativePtrArgs r0 = r1.args
            int[] r8 = r0.colorReplacement
            boolean r9 = r1.shouldLimitFps
            int r10 = r0.fitzModifier
            r7 = 0
            r3 = r16
            r6 = r17
            long r2 = create(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Laf
            destroy(r2)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.RLottieDrawable.parseLottieMetadata(java.io.File, java.lang.String, int[]):void");
    }

    public RLottieDrawable(int i, String str, int i2, int i3) {
        this(i, str, i2, i3, true, null);
    }

    public RLottieDrawable(String str, int i, int i2) {
        String res;
        int[] iArr = new int[3];
        this.metaData = iArr;
        this.customEndFrame = -1;
        this.newColorUpdates = new HashMap();
        this.pendingColorUpdates = new HashMap();
        this.resetVibrationAfterRestart = false;
        this.allowVibration = true;
        this.parentViews = new ArrayList();
        this.diceSwitchFramesCount = -1;
        this.autoRepeat = 1;
        this.autoRepeatCount = -1;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dstRect = new RectF();
        this.dstRectBackground = new RectF[2];
        this.backgroundPaint = new Paint[2];
        this.uiRunnableNoFrame = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.loadFrameTask = null;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.2
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.singleFrameDecoded = true;
                rLottieDrawable.invalidateInternal();
                RLottieDrawable.this.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnableGenerateCache = new AnonymousClass3();
        this.uiRunnableCacheFinished = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.4
            @Override // java.lang.Runnable
            public void run() {
                if (RLottieDrawable.this.cacheGenerateTask != null) {
                    BitmapsCache.decrementTaskCounter();
                    RLottieDrawable.this.cacheGenerateTask = null;
                }
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.generatingCache = false;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.whenCacheDone;
                if (runnable != null) {
                    runnable.run();
                    RLottieDrawable.this.whenCacheDone = null;
                }
            }
        };
        this.loadFrameRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.5
            private long lastUpdate = 0;

            @Override // java.lang.Runnable
            public void run() {
                long j;
                int frame;
                BitmapsCache bitmapsCache;
                if (RLottieDrawable.this.isRecycled) {
                    return;
                }
                if (RLottieDrawable.this.canLoadFrames()) {
                    RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                    if (rLottieDrawable.isDice != 2 || rLottieDrawable.secondNativePtr != 0) {
                        if (RLottieDrawable.this.backgroundBitmap == null) {
                            try {
                                RLottieDrawable rLottieDrawable2 = RLottieDrawable.this;
                                rLottieDrawable2.backgroundBitmap = Bitmap.createBitmap(rLottieDrawable2.width, rLottieDrawable2.height, Bitmap.Config.ARGB_8888);
                            } catch (Throwable th) {
                                FileLog.e(th);
                            }
                        }
                        if (RLottieDrawable.this.backgroundBitmap != null) {
                            try {
                                if (!RLottieDrawable.this.pendingColorUpdates.isEmpty()) {
                                    for (Map.Entry entry : RLottieDrawable.this.pendingColorUpdates.entrySet()) {
                                        RLottieDrawable.setLayerColor(RLottieDrawable.this.nativePtr, (String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                                    }
                                    RLottieDrawable.this.pendingColorUpdates.clear();
                                }
                            } catch (Exception unused) {
                            }
                            RLottieDrawable rLottieDrawable3 = RLottieDrawable.this;
                            if (rLottieDrawable3.pendingReplaceColors != null && rLottieDrawable3.nativePtr != 0) {
                                RLottieDrawable.replaceColors(RLottieDrawable.this.nativePtr, RLottieDrawable.this.pendingReplaceColors);
                                RLottieDrawable.this.pendingReplaceColors = null;
                            }
                            try {
                                RLottieDrawable rLottieDrawable4 = RLottieDrawable.this;
                                int i4 = rLottieDrawable4.isDice;
                                if (i4 != 1 && i4 == 2) {
                                    j = rLottieDrawable4.secondNativePtr;
                                    if (RLottieDrawable.this.setLastFrame) {
                                        RLottieDrawable rLottieDrawable5 = RLottieDrawable.this;
                                        rLottieDrawable5.currentFrame = rLottieDrawable5.secondFramesCount - 1;
                                    }
                                } else {
                                    j = rLottieDrawable4.nativePtr;
                                }
                                long j2 = j;
                                int i5 = RLottieDrawable.this.shouldLimitFps ? 2 : 1;
                                System.currentTimeMillis();
                                RLottieDrawable rLottieDrawable6 = RLottieDrawable.this;
                                if (rLottieDrawable6.precache && (bitmapsCache = rLottieDrawable6.bitmapsCache) != null) {
                                    try {
                                        frame = bitmapsCache.getFrame(rLottieDrawable6.currentFrame / i5, rLottieDrawable6.backgroundBitmap);
                                        try {
                                            if (!RLottieDrawable.this.bitmapsCache.needGenCache()) {
                                                RLottieDrawable rLottieDrawable7 = RLottieDrawable.this;
                                                if (rLottieDrawable7.allowDrawFramesWhileCacheGenerating && rLottieDrawable7.nativePtr != 0) {
                                                    RLottieDrawable.destroy(RLottieDrawable.this.nativePtr);
                                                    RLottieDrawable.this.nativePtr = 0L;
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            FileLog.e(e);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        frame = 0;
                                    }
                                } else {
                                    int i6 = rLottieDrawable6.currentFrame;
                                    Bitmap bitmap = rLottieDrawable6.backgroundBitmap;
                                    RLottieDrawable rLottieDrawable8 = RLottieDrawable.this;
                                    frame = RLottieDrawable.getFrame(j2, i6, bitmap, rLottieDrawable8.width, rLottieDrawable8.height, rLottieDrawable8.backgroundBitmap.getRowBytes(), true);
                                }
                                BitmapsCache bitmapsCache2 = RLottieDrawable.this.bitmapsCache;
                                if (bitmapsCache2 != null && bitmapsCache2.needGenCache()) {
                                    RLottieDrawable rLottieDrawable9 = RLottieDrawable.this;
                                    if (!rLottieDrawable9.genCacheSend) {
                                        rLottieDrawable9.genCacheSend = true;
                                        RLottieDrawable.uiHandler.post(rLottieDrawable9.uiRunnableGenerateCache);
                                    }
                                    RLottieDrawable rLottieDrawable10 = RLottieDrawable.this;
                                    if (rLottieDrawable10.allowDrawFramesWhileCacheGenerating) {
                                        if (rLottieDrawable10.nativePtr == 0) {
                                            RLottieDrawable rLottieDrawable11 = RLottieDrawable.this;
                                            String string = rLottieDrawable11.args.file.toString();
                                            RLottieDrawable rLottieDrawable12 = RLottieDrawable.this;
                                            NativePtrArgs nativePtrArgs = rLottieDrawable12.args;
                                            rLottieDrawable11.nativePtr = RLottieDrawable.create(string, nativePtrArgs.json, rLottieDrawable12.width, rLottieDrawable12.height, new int[3], false, nativePtrArgs.colorReplacement, false, nativePtrArgs.fitzModifier);
                                        }
                                        long j3 = RLottieDrawable.this.nativePtr;
                                        RLottieDrawable rLottieDrawable13 = RLottieDrawable.this;
                                        int i7 = rLottieDrawable13.currentFrame;
                                        Bitmap bitmap2 = rLottieDrawable13.backgroundBitmap;
                                        RLottieDrawable rLottieDrawable14 = RLottieDrawable.this;
                                        frame = RLottieDrawable.getFrame(j3, i7, bitmap2, rLottieDrawable14.width, rLottieDrawable14.height, rLottieDrawable14.backgroundBitmap.getRowBytes(), true);
                                    } else {
                                        frame = -1;
                                    }
                                }
                                if (frame == -1) {
                                    RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
                                    CountDownLatch countDownLatch = RLottieDrawable.this.frameWaitSync;
                                    if (countDownLatch != null) {
                                        countDownLatch.countDown();
                                        return;
                                    }
                                    return;
                                }
                                RLottieDrawable rLottieDrawable15 = RLottieDrawable.this;
                                rLottieDrawable15.nextRenderingBitmap = rLottieDrawable15.backgroundBitmap;
                                RLottieDrawable rLottieDrawable16 = RLottieDrawable.this;
                                int i8 = rLottieDrawable16.isDice;
                                if (i8 == 1) {
                                    int i9 = rLottieDrawable16.currentFrame + i5;
                                    int i10 = rLottieDrawable16.diceSwitchFramesCount;
                                    if (i10 == -1) {
                                        i10 = rLottieDrawable16.metaData[0];
                                    }
                                    if (i9 < i10) {
                                        rLottieDrawable16.currentFrame = i9;
                                    } else {
                                        rLottieDrawable16.currentFrame = 0;
                                        rLottieDrawable16.nextFrameIsLast = false;
                                        if (RLottieDrawable.this.secondNativePtr != 0) {
                                            RLottieDrawable.this.isDice = 2;
                                        }
                                        RLottieDrawable rLottieDrawable17 = RLottieDrawable.this;
                                        if (rLottieDrawable17.resetVibrationAfterRestart) {
                                            rLottieDrawable17.vibrationPattern = null;
                                            rLottieDrawable17.resetVibrationAfterRestart = false;
                                        }
                                    }
                                } else if (i8 == 2) {
                                    int i11 = rLottieDrawable16.currentFrame + i5;
                                    if (i11 < rLottieDrawable16.secondFramesCount) {
                                        rLottieDrawable16.currentFrame = i11;
                                    } else {
                                        rLottieDrawable16.nextFrameIsLast = true;
                                        RLottieDrawable.this.autoRepeatPlayCount++;
                                    }
                                } else {
                                    int i12 = rLottieDrawable16.customEndFrame;
                                    if (i12 >= 0 && rLottieDrawable16.playInDirectionOfCustomEndFrame) {
                                        int i13 = rLottieDrawable16.currentFrame;
                                        if (i13 > i12) {
                                            int i14 = i13 - i5;
                                            if (i14 >= i12) {
                                                rLottieDrawable16.currentFrame = i14;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        } else {
                                            int i15 = i13 + i5;
                                            if (i15 < i12) {
                                                rLottieDrawable16.currentFrame = i15;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    } else {
                                        int i16 = rLottieDrawable16.currentFrame + i5;
                                        if (i12 < 0) {
                                            i12 = rLottieDrawable16.metaData[0];
                                        }
                                        if (i16 < i12) {
                                            if (rLottieDrawable16.autoRepeat == 3) {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.autoRepeatPlayCount++;
                                            } else {
                                                rLottieDrawable16.currentFrame = i16;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            }
                                        } else {
                                            int i17 = rLottieDrawable16.autoRepeat;
                                            if (i17 == 1) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                                RLottieDrawable rLottieDrawable18 = RLottieDrawable.this;
                                                if (rLottieDrawable18.resetVibrationAfterRestart) {
                                                    rLottieDrawable18.vibrationPattern = null;
                                                    rLottieDrawable18.resetVibrationAfterRestart = false;
                                                }
                                                int i18 = rLottieDrawable18.autoRepeatCount;
                                                if (i18 > 0) {
                                                    rLottieDrawable18.autoRepeatCount = i18 - 1;
                                                }
                                            } else if (i17 == 2) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable rLottieDrawable19 = RLottieDrawable.this;
                                                rLottieDrawable19.autoRepeatPlayCount++;
                                                if (rLottieDrawable19.resetVibrationAfterRestart) {
                                                    rLottieDrawable19.vibrationPattern = null;
                                                    rLottieDrawable19.resetVibrationAfterRestart = false;
                                                }
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                FileLog.e(e3);
                            }
                        }
                        RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnable);
                        CountDownLatch countDownLatch2 = RLottieDrawable.this.frameWaitSync;
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                            return;
                        }
                        return;
                    }
                }
                CountDownLatch countDownLatch3 = RLottieDrawable.this.frameWaitSync;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
            }
        };
        this.srcRect = new android.graphics.Rect();
        this.rawBackgroundBitmapFrame = -1;
        this.width = i;
        this.height = i2;
        this.isDice = 1;
        if ("🎲".equals(str)) {
            res = AndroidUtilities.readRes(R.raw.diceloop);
            this.diceSwitchFramesCount = 60;
        } else {
            res = "🎯".equals(str) ? AndroidUtilities.readRes(R.raw.dartloop) : null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(res)) {
            this.timeBetweenFrames = 16;
        } else {
            this.nativePtr = createWithJson(res, "dice", iArr, null);
            this.timeBetweenFrames = Math.max(16, (int) (1000.0f / iArr[1]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkDispatchOnAnimationEnd() {
        Runnable runnable = this.onAnimationEndListener;
        if (runnable != null) {
            runnable.run();
            this.onAnimationEndListener = null;
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        this.onAnimationEndListener = runnable;
    }

    public boolean setBaseDice(File file) {
        if (this.nativePtr == 0 && !this.loadingInBackground) {
            final String res = AndroidUtilities.readRes(file);
            if (TextUtils.isEmpty(res)) {
                return false;
            }
            this.loadingInBackground = true;
            Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setBaseDice$3(res);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBaseDice$3(String str) {
        this.nativePtr = createWithJson(str, "dice", this.metaData, null);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setBaseDice$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBaseDice$2() {
        this.loadingInBackground = false;
        if (!this.secondLoadingInBackground && this.destroyAfterLoading) {
            recycle(true);
            return;
        }
        this.timeBetweenFrames = Math.max(16, (int) (1000.0f / this.metaData[1]));
        scheduleNextGetFrame();
        invalidateInternal();
    }

    public boolean hasBaseDice() {
        return this.nativePtr != 0 || this.loadingInBackground;
    }

    public boolean setDiceNumber(File file, boolean z) {
        if (this.secondNativePtr == 0 && !this.secondLoadingInBackground) {
            final String res = AndroidUtilities.readRes(file);
            if (TextUtils.isEmpty(res)) {
                return false;
            }
            if (z && this.nextRenderingBitmap == null && this.renderingBitmap == null && this.loadFrameTask == null) {
                this.isDice = 2;
                this.setLastFrame = true;
            }
            this.secondLoadingInBackground = true;
            Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setDiceNumber$6(res);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDiceNumber$6(String str) {
        if (this.destroyAfterLoading) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setDiceNumber$4();
                }
            });
            return;
        }
        final int[] iArr = new int[3];
        this.secondNativePtr = createWithJson(str, "dice", iArr, null);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setDiceNumber$5(iArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDiceNumber$4() {
        this.secondLoadingInBackground = false;
        if (this.loadingInBackground || !this.destroyAfterLoading) {
            return;
        }
        recycle(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDiceNumber$5(int[] iArr) {
        this.secondLoadingInBackground = false;
        if (this.destroyAfterLoading) {
            recycle(true);
            return;
        }
        this.secondFramesCount = iArr[0];
        this.timeBetweenFrames = Math.max(16, (int) (1000.0f / iArr[1]));
        scheduleNextGetFrame();
        invalidateInternal();
    }

    public RLottieDrawable(int i, String str, int i2, int i3, boolean z, int[] iArr) {
        int[] iArr2 = new int[3];
        this.metaData = iArr2;
        this.customEndFrame = -1;
        this.newColorUpdates = new HashMap();
        this.pendingColorUpdates = new HashMap();
        this.resetVibrationAfterRestart = false;
        this.allowVibration = true;
        this.parentViews = new ArrayList();
        this.diceSwitchFramesCount = -1;
        this.autoRepeat = 1;
        this.autoRepeatCount = -1;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dstRect = new RectF();
        this.dstRectBackground = new RectF[2];
        this.backgroundPaint = new Paint[2];
        this.uiRunnableNoFrame = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.loadFrameTask = null;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.2
            @Override // java.lang.Runnable
            public void run() {
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.singleFrameDecoded = true;
                rLottieDrawable.invalidateInternal();
                RLottieDrawable.this.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.onFrameReadyRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        this.uiRunnableGenerateCache = new AnonymousClass3();
        this.uiRunnableCacheFinished = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.4
            @Override // java.lang.Runnable
            public void run() {
                if (RLottieDrawable.this.cacheGenerateTask != null) {
                    BitmapsCache.decrementTaskCounter();
                    RLottieDrawable.this.cacheGenerateTask = null;
                }
                RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                rLottieDrawable.generatingCache = false;
                rLottieDrawable.decodeFrameFinishedInternal();
                Runnable runnable = RLottieDrawable.this.whenCacheDone;
                if (runnable != null) {
                    runnable.run();
                    RLottieDrawable.this.whenCacheDone = null;
                }
            }
        };
        this.loadFrameRunnable = new Runnable() { // from class: org.telegram.ui.Components.RLottieDrawable.5
            private long lastUpdate = 0;

            @Override // java.lang.Runnable
            public void run() {
                long j;
                int frame;
                BitmapsCache bitmapsCache;
                if (RLottieDrawable.this.isRecycled) {
                    return;
                }
                if (RLottieDrawable.this.canLoadFrames()) {
                    RLottieDrawable rLottieDrawable = RLottieDrawable.this;
                    if (rLottieDrawable.isDice != 2 || rLottieDrawable.secondNativePtr != 0) {
                        if (RLottieDrawable.this.backgroundBitmap == null) {
                            try {
                                RLottieDrawable rLottieDrawable2 = RLottieDrawable.this;
                                rLottieDrawable2.backgroundBitmap = Bitmap.createBitmap(rLottieDrawable2.width, rLottieDrawable2.height, Bitmap.Config.ARGB_8888);
                            } catch (Throwable th) {
                                FileLog.e(th);
                            }
                        }
                        if (RLottieDrawable.this.backgroundBitmap != null) {
                            try {
                                if (!RLottieDrawable.this.pendingColorUpdates.isEmpty()) {
                                    for (Map.Entry entry : RLottieDrawable.this.pendingColorUpdates.entrySet()) {
                                        RLottieDrawable.setLayerColor(RLottieDrawable.this.nativePtr, (String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                                    }
                                    RLottieDrawable.this.pendingColorUpdates.clear();
                                }
                            } catch (Exception unused) {
                            }
                            RLottieDrawable rLottieDrawable3 = RLottieDrawable.this;
                            if (rLottieDrawable3.pendingReplaceColors != null && rLottieDrawable3.nativePtr != 0) {
                                RLottieDrawable.replaceColors(RLottieDrawable.this.nativePtr, RLottieDrawable.this.pendingReplaceColors);
                                RLottieDrawable.this.pendingReplaceColors = null;
                            }
                            try {
                                RLottieDrawable rLottieDrawable4 = RLottieDrawable.this;
                                int i4 = rLottieDrawable4.isDice;
                                if (i4 != 1 && i4 == 2) {
                                    j = rLottieDrawable4.secondNativePtr;
                                    if (RLottieDrawable.this.setLastFrame) {
                                        RLottieDrawable rLottieDrawable5 = RLottieDrawable.this;
                                        rLottieDrawable5.currentFrame = rLottieDrawable5.secondFramesCount - 1;
                                    }
                                } else {
                                    j = rLottieDrawable4.nativePtr;
                                }
                                long j2 = j;
                                int i5 = RLottieDrawable.this.shouldLimitFps ? 2 : 1;
                                System.currentTimeMillis();
                                RLottieDrawable rLottieDrawable6 = RLottieDrawable.this;
                                if (rLottieDrawable6.precache && (bitmapsCache = rLottieDrawable6.bitmapsCache) != null) {
                                    try {
                                        frame = bitmapsCache.getFrame(rLottieDrawable6.currentFrame / i5, rLottieDrawable6.backgroundBitmap);
                                        try {
                                            if (!RLottieDrawable.this.bitmapsCache.needGenCache()) {
                                                RLottieDrawable rLottieDrawable7 = RLottieDrawable.this;
                                                if (rLottieDrawable7.allowDrawFramesWhileCacheGenerating && rLottieDrawable7.nativePtr != 0) {
                                                    RLottieDrawable.destroy(RLottieDrawable.this.nativePtr);
                                                    RLottieDrawable.this.nativePtr = 0L;
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            FileLog.e(e);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        frame = 0;
                                    }
                                } else {
                                    int i6 = rLottieDrawable6.currentFrame;
                                    Bitmap bitmap = rLottieDrawable6.backgroundBitmap;
                                    RLottieDrawable rLottieDrawable8 = RLottieDrawable.this;
                                    frame = RLottieDrawable.getFrame(j2, i6, bitmap, rLottieDrawable8.width, rLottieDrawable8.height, rLottieDrawable8.backgroundBitmap.getRowBytes(), true);
                                }
                                BitmapsCache bitmapsCache2 = RLottieDrawable.this.bitmapsCache;
                                if (bitmapsCache2 != null && bitmapsCache2.needGenCache()) {
                                    RLottieDrawable rLottieDrawable9 = RLottieDrawable.this;
                                    if (!rLottieDrawable9.genCacheSend) {
                                        rLottieDrawable9.genCacheSend = true;
                                        RLottieDrawable.uiHandler.post(rLottieDrawable9.uiRunnableGenerateCache);
                                    }
                                    RLottieDrawable rLottieDrawable10 = RLottieDrawable.this;
                                    if (rLottieDrawable10.allowDrawFramesWhileCacheGenerating) {
                                        if (rLottieDrawable10.nativePtr == 0) {
                                            RLottieDrawable rLottieDrawable11 = RLottieDrawable.this;
                                            String string = rLottieDrawable11.args.file.toString();
                                            RLottieDrawable rLottieDrawable12 = RLottieDrawable.this;
                                            NativePtrArgs nativePtrArgs = rLottieDrawable12.args;
                                            rLottieDrawable11.nativePtr = RLottieDrawable.create(string, nativePtrArgs.json, rLottieDrawable12.width, rLottieDrawable12.height, new int[3], false, nativePtrArgs.colorReplacement, false, nativePtrArgs.fitzModifier);
                                        }
                                        long j3 = RLottieDrawable.this.nativePtr;
                                        RLottieDrawable rLottieDrawable13 = RLottieDrawable.this;
                                        int i7 = rLottieDrawable13.currentFrame;
                                        Bitmap bitmap2 = rLottieDrawable13.backgroundBitmap;
                                        RLottieDrawable rLottieDrawable14 = RLottieDrawable.this;
                                        frame = RLottieDrawable.getFrame(j3, i7, bitmap2, rLottieDrawable14.width, rLottieDrawable14.height, rLottieDrawable14.backgroundBitmap.getRowBytes(), true);
                                    } else {
                                        frame = -1;
                                    }
                                }
                                if (frame == -1) {
                                    RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
                                    CountDownLatch countDownLatch = RLottieDrawable.this.frameWaitSync;
                                    if (countDownLatch != null) {
                                        countDownLatch.countDown();
                                        return;
                                    }
                                    return;
                                }
                                RLottieDrawable rLottieDrawable15 = RLottieDrawable.this;
                                rLottieDrawable15.nextRenderingBitmap = rLottieDrawable15.backgroundBitmap;
                                RLottieDrawable rLottieDrawable16 = RLottieDrawable.this;
                                int i8 = rLottieDrawable16.isDice;
                                if (i8 == 1) {
                                    int i9 = rLottieDrawable16.currentFrame + i5;
                                    int i10 = rLottieDrawable16.diceSwitchFramesCount;
                                    if (i10 == -1) {
                                        i10 = rLottieDrawable16.metaData[0];
                                    }
                                    if (i9 < i10) {
                                        rLottieDrawable16.currentFrame = i9;
                                    } else {
                                        rLottieDrawable16.currentFrame = 0;
                                        rLottieDrawable16.nextFrameIsLast = false;
                                        if (RLottieDrawable.this.secondNativePtr != 0) {
                                            RLottieDrawable.this.isDice = 2;
                                        }
                                        RLottieDrawable rLottieDrawable17 = RLottieDrawable.this;
                                        if (rLottieDrawable17.resetVibrationAfterRestart) {
                                            rLottieDrawable17.vibrationPattern = null;
                                            rLottieDrawable17.resetVibrationAfterRestart = false;
                                        }
                                    }
                                } else if (i8 == 2) {
                                    int i11 = rLottieDrawable16.currentFrame + i5;
                                    if (i11 < rLottieDrawable16.secondFramesCount) {
                                        rLottieDrawable16.currentFrame = i11;
                                    } else {
                                        rLottieDrawable16.nextFrameIsLast = true;
                                        RLottieDrawable.this.autoRepeatPlayCount++;
                                    }
                                } else {
                                    int i12 = rLottieDrawable16.customEndFrame;
                                    if (i12 >= 0 && rLottieDrawable16.playInDirectionOfCustomEndFrame) {
                                        int i13 = rLottieDrawable16.currentFrame;
                                        if (i13 > i12) {
                                            int i14 = i13 - i5;
                                            if (i14 >= i12) {
                                                rLottieDrawable16.currentFrame = i14;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        } else {
                                            int i15 = i13 + i5;
                                            if (i15 < i12) {
                                                rLottieDrawable16.currentFrame = i15;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    } else {
                                        int i16 = rLottieDrawable16.currentFrame + i5;
                                        if (i12 < 0) {
                                            i12 = rLottieDrawable16.metaData[0];
                                        }
                                        if (i16 < i12) {
                                            if (rLottieDrawable16.autoRepeat == 3) {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.autoRepeatPlayCount++;
                                            } else {
                                                rLottieDrawable16.currentFrame = i16;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                            }
                                        } else {
                                            int i17 = rLottieDrawable16.autoRepeat;
                                            if (i17 == 1) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = false;
                                                RLottieDrawable rLottieDrawable18 = RLottieDrawable.this;
                                                if (rLottieDrawable18.resetVibrationAfterRestart) {
                                                    rLottieDrawable18.vibrationPattern = null;
                                                    rLottieDrawable18.resetVibrationAfterRestart = false;
                                                }
                                                int i18 = rLottieDrawable18.autoRepeatCount;
                                                if (i18 > 0) {
                                                    rLottieDrawable18.autoRepeatCount = i18 - 1;
                                                }
                                            } else if (i17 == 2) {
                                                rLottieDrawable16.currentFrame = 0;
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable rLottieDrawable19 = RLottieDrawable.this;
                                                rLottieDrawable19.autoRepeatPlayCount++;
                                                if (rLottieDrawable19.resetVibrationAfterRestart) {
                                                    rLottieDrawable19.vibrationPattern = null;
                                                    rLottieDrawable19.resetVibrationAfterRestart = false;
                                                }
                                            } else {
                                                rLottieDrawable16.nextFrameIsLast = true;
                                                RLottieDrawable.this.checkDispatchOnAnimationEnd();
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                FileLog.e(e3);
                            }
                        }
                        RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnable);
                        CountDownLatch countDownLatch2 = RLottieDrawable.this.frameWaitSync;
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                            return;
                        }
                        return;
                    }
                }
                CountDownLatch countDownLatch3 = RLottieDrawable.this.frameWaitSync;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                RLottieDrawable.uiHandler.post(RLottieDrawable.this.uiRunnableNoFrame);
            }
        };
        this.srcRect = new android.graphics.Rect();
        this.rawBackgroundBitmapFrame = -1;
        this.width = i2;
        this.height = i3;
        this.autoRepeat = 0;
        String res = AndroidUtilities.readRes(i);
        if (TextUtils.isEmpty(res)) {
            return;
        }
        getPaint().setFlags(2);
        this.nativePtr = createWithJson(res, str, iArr2, iArr);
        this.timeBetweenFrames = Math.max(16, (int) (1000.0f / iArr2[1]));
        if (z) {
            setAllowDecodeSingleFrame(true);
        }
    }

    public void multiplySpeed(float f) {
        this.timeBetweenFrames = (int) (this.timeBetweenFrames * (1.0f / f));
    }

    public int getCurrentFrame() {
        return this.currentFrame;
    }

    public float getProgress() {
        return this.currentFrame / this.metaData[0];
    }

    public int getCustomEndFrame() {
        return this.customEndFrame;
    }

    public long getDuration() {
        int[] iArr = this.metaData;
        return (long) ((iArr[0] / iArr[1]) * 1000.0f);
    }

    public void setPlayInDirectionOfCustomEndFrame(boolean z) {
        this.playInDirectionOfCustomEndFrame = z;
    }

    public boolean setCustomEndFrame(int i) {
        if (this.customEndFrame == i || i > this.metaData[0]) {
            return false;
        }
        this.customEndFrame = i;
        return true;
    }

    public int getFramesCount() {
        return this.metaData[0];
    }

    public void addParentView(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return;
        }
        this.parentViews.add(imageReceiver);
    }

    public void removeParentView(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return;
        }
        this.parentViews.remove(imageReceiver);
        checkCacheCancel();
    }

    public void checkCacheCancel() {
        if (this.bitmapsCache == null || lottieCacheGenerateQueue == null || this.cacheGenerateTask == null) {
            return;
        }
        if (this.parentViews.isEmpty() && getCallback() == null) {
            View view = this.masterParent;
            if (view == null || !view.isAttachedToWindow()) {
                Runnable runnable = this.cacheGenerateTask;
                if (runnable != null) {
                    lottieCacheGenerateQueue.cancelRunnable(runnable);
                    BitmapsCache.decrementTaskCounter();
                    this.cacheGenerateTask = null;
                }
                this.generatingCache = false;
                this.genCacheSend = false;
            }
        }
    }

    protected boolean hasParentView() {
        return (this.parentViews.isEmpty() && this.masterParent == null && getCallback() == null) ? false : true;
    }

    protected void invalidateInternal() {
        if (this.isRecycled) {
            return;
        }
        int size = this.parentViews.size();
        for (int i = 0; i < size; i++) {
            ((ImageReceiver) this.parentViews.get(i)).invalidate();
        }
        View view = this.masterParent;
        if (view != null) {
            view.invalidate();
        }
        if (getCallback() != null) {
            invalidateSelf();
        }
    }

    public void setAllowDecodeSingleFrame(boolean z) {
        this.decodeSingleFrame = z;
        if (z) {
            scheduleNextGetFrame();
        }
    }

    public void recycle(boolean z) {
        this.isRunning = false;
        this.isRecycled = true;
        checkRunningTasks();
        if (this.loadingInBackground || this.secondLoadingInBackground) {
            this.destroyAfterLoading = true;
            return;
        }
        if (this.loadFrameTask == null && this.cacheGenerateTask == null && !this.generatingCache) {
            recycleNativePtr(z);
            BitmapsCache bitmapsCache = this.bitmapsCache;
            if (bitmapsCache != null) {
                bitmapsCache.recycle();
                this.bitmapsCache = null;
            }
            recycleResources();
            return;
        }
        this.destroyWhenDone = true;
    }

    public void setAutoRepeat(int i) {
        if (this.autoRepeat == 2 && i == 3 && this.currentFrame != 0) {
            return;
        }
        this.autoRepeat = i;
    }

    public void setAutoRepeatCount(int i) {
        this.autoRepeatCount = i;
    }

    public void setAutoRepeatTimeout(long j) {
        this.autoRepeatTimeout = j;
    }

    protected void finalize() throws Throwable {
        try {
            recycle(false);
        } finally {
            super.finalize();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.isRunning) {
            return;
        }
        if ((this.autoRepeat < 2 || this.autoRepeatPlayCount == 0) && this.customEndFrame != this.currentFrame) {
            this.isRunning = true;
            if (this.invalidateOnProgressSet) {
                this.isInvalid = true;
                if (this.loadFrameTask != null) {
                    this.doNotRemoveInvalidOnFrameReady = true;
                }
            }
            scheduleNextGetFrame();
            invalidateInternal();
        }
    }

    public boolean restart() {
        return restart(false);
    }

    public boolean restart(boolean z) {
        if (!z && ((this.autoRepeat < 2 || this.autoRepeatPlayCount == 0) && this.autoRepeatCount < 0)) {
            return false;
        }
        this.autoRepeatPlayCount = 0;
        this.autoRepeat = 2;
        start();
        return true;
    }

    public void setVibrationPattern(HashMap map) {
        this.vibrationPattern = map;
    }

    public boolean hasVibrationPattern() {
        return this.vibrationPattern != null;
    }

    public void beginApplyLayerColors() {
        this.applyingLayerColors = true;
    }

    public void commitApplyLayerColors() {
        if (this.applyingLayerColors) {
            this.applyingLayerColors = false;
            if (!this.isRunning && this.decodeSingleFrame) {
                if (this.currentFrame <= 2) {
                    this.currentFrame = 0;
                }
                this.nextFrameIsLast = false;
                this.singleFrameDecoded = false;
                if (!scheduleNextGetFrame()) {
                    this.forceFrameRedraw = true;
                }
            }
            invalidateInternal();
        }
    }

    public void replaceColors(int[] iArr) {
        this.newReplaceColors = iArr;
        requestRedrawColors();
    }

    public void setLayerColor(String str, int i) {
        this.newColorUpdates.put(str, Integer.valueOf(i));
        requestRedrawColors();
    }

    private void requestRedrawColors() {
        if (!this.applyingLayerColors && !this.isRunning && this.decodeSingleFrame) {
            if (this.currentFrame <= 2) {
                this.currentFrame = 0;
            }
            this.nextFrameIsLast = false;
            this.singleFrameDecoded = false;
            if (!scheduleNextGetFrame()) {
                this.forceFrameRedraw = true;
            }
        }
        invalidateInternal();
    }

    protected boolean scheduleNextGetFrame() {
        boolean z;
        if (this.loadFrameTask != null || this.nextRenderingBitmap != null || !canLoadFrames() || this.loadingInBackground || this.destroyWhenDone || (!this.isRunning && (!(z = this.decodeSingleFrame) || (z && this.singleFrameDecoded)))) {
            return false;
        }
        if (this.generatingCache && !this.allowDrawFramesWhileCacheGenerating) {
            return false;
        }
        if (!this.newColorUpdates.isEmpty()) {
            this.pendingColorUpdates.putAll(this.newColorUpdates);
            this.newColorUpdates.clear();
        }
        int[] iArr = this.newReplaceColors;
        if (iArr != null) {
            this.pendingReplaceColors = iArr;
            this.newReplaceColors = null;
        }
        this.loadFrameTask = this.loadFrameRunnable;
        if (this.shouldLimitFps && Thread.currentThread() == ApplicationLoader.applicationHandler.getLooper().getThread()) {
            DispatchQueuePoolBackground.execute(this.loadFrameTask, this.frameWaitSync != null);
        } else {
            loadFrameRunnableQueue.lambda$execute$0(this.loadFrameTask);
        }
        return true;
    }

    public boolean isHeavyDrawable() {
        return this.isDice == 0;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.isRunning = false;
    }

    public void setCurrentFrame(int i) {
        setCurrentFrame(i, true);
    }

    public void setCurrentFrame(int i, boolean z) {
        setCurrentFrame(i, z, false);
    }

    public void setCurrentFrame(int i, boolean z, boolean z2) {
        if (i < 0 || i > this.metaData[0]) {
            return;
        }
        if (this.currentFrame != i || z2) {
            this.currentFrame = i;
            this.nextFrameIsLast = false;
            this.singleFrameDecoded = false;
            if (this.invalidateOnProgressSet) {
                this.isInvalid = true;
                if (this.loadFrameTask != null) {
                    this.doNotRemoveInvalidOnFrameReady = true;
                }
            }
            if ((!z || z2) && this.waitingForNextTask && this.nextRenderingBitmap != null) {
                this.backgroundBitmap = this.nextRenderingBitmap;
                this.nextRenderingBitmap = null;
                this.loadFrameTask = null;
                this.waitingForNextTask = false;
            }
            if (!z && this.loadFrameTask == null) {
                this.frameWaitSync = new CountDownLatch(1);
            }
            if (z2 && !this.isRunning) {
                this.isRunning = true;
            }
            if (!scheduleNextGetFrame()) {
                this.forceFrameRedraw = true;
            } else if (!z) {
                try {
                    this.frameWaitSync.await();
                } catch (Exception e) {
                    FileLog.e(e);
                }
                this.frameWaitSync = null;
            }
            invalidateSelf();
        }
    }

    public void setProgressMs(long j) {
        setCurrentFrame((int) ((Math.max(0L, j) / ((long) this.timeBetweenFrames)) % ((long) this.metaData[0])), true, true);
    }

    public void setProgress(float f) {
        setProgress(f, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005 A[PHI: r0
      0x0005: PHI (r0v6 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setProgress(float r3, boolean r4) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r3 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            int[] r0 = r2.metaData
            r1 = 0
            r0 = r0[r1]
            float r0 = (float) r0
            float r0 = r0 * r3
            int r3 = (int) r0
            r2.setCurrentFrame(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.RLottieDrawable.setProgress(float, boolean):void");
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.isRunning;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.height;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.width;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        super.onBoundsChange(rect);
        this.applyTransformation = true;
    }

    private void setCurrentFrame(long j, long j2, long j3, boolean z) {
        WeakReference weakReference;
        Runnable runnable;
        WeakReference weakReference2;
        this.backgroundBitmap = this.renderingBitmap;
        this.renderingBitmap = this.nextRenderingBitmap;
        this.nextRenderingBitmap = null;
        if (this.isDice == 2 && (weakReference2 = this.onFinishCallback) != null && this.currentFrame - 1 >= this.finishFrame) {
            Runnable runnable2 = (Runnable) weakReference2.get();
            if (runnable2 != null) {
                runnable2.run();
            }
            this.onFinishCallback = null;
        }
        if (this.nextFrameIsLast || (this.autoRepeatCount == 0 && this.autoRepeat == 1)) {
            stop();
        }
        this.loadFrameTask = null;
        if (this.doNotRemoveInvalidOnFrameReady) {
            this.doNotRemoveInvalidOnFrameReady = false;
        } else if (this.isInvalid) {
            this.isInvalid = false;
        }
        this.singleFrameDecoded = true;
        this.waitingForNextTask = false;
        if (AndroidUtilities.screenRefreshRate <= 60.0f) {
            this.lastFrameTime = j;
        } else {
            this.lastFrameTime = j - Math.min(16L, j2 - j3);
        }
        if (z && this.forceFrameRedraw) {
            this.singleFrameDecoded = false;
            this.forceFrameRedraw = false;
        }
        if (this.isDice == 0 && (weakReference = this.onFinishCallback) != null && this.currentFrame >= this.finishFrame && (runnable = (Runnable) weakReference.get()) != null) {
            runnable.run();
        }
        scheduleNextGetFrame();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        drawInternal(canvas, null, false, 0L, 0);
    }

    public void drawInBackground(Canvas canvas, float f, float f2, float f3, float f4, int i, ColorFilter colorFilter, int i2) {
        RectF[] rectFArr = this.dstRectBackground;
        if (rectFArr[i2] == null) {
            rectFArr[i2] = new RectF();
            this.backgroundPaint[i2] = new Paint(1);
            this.backgroundPaint[i2].setFilterBitmap(true);
        }
        this.backgroundPaint[i2].setAlpha(i);
        this.backgroundPaint[i2].setColorFilter(colorFilter);
        this.dstRectBackground[i2].set(f, f2, f3 + f, f4 + f2);
        drawInternal(canvas, null, true, 0L, i2);
    }

    public void draw(Canvas canvas, Paint paint) {
        drawInternal(canvas, paint, false, 0L, 0);
    }

    public void drawInternal(Canvas canvas, Paint paint, boolean z, long j, int i) {
        float fWidth;
        float f;
        if (!canLoadFrames() || this.destroyWhenDone) {
            return;
        }
        if (!z) {
            updateCurrentFrame(j, false);
        }
        RectF rectF = z ? this.dstRectBackground[i] : this.dstRect;
        if (paint == null) {
            paint = z ? this.backgroundPaint[i] : getPaint();
        }
        if (paint.getAlpha() == 0 || this.isInvalid || this.renderingBitmap == null) {
            return;
        }
        boolean z2 = true;
        if (!z) {
            rectF.set(getBounds());
            if (this.applyTransformation) {
                this.scaleX = rectF.width() / this.width;
                this.scaleY = rectF.height() / this.height;
                this.applyTransformation = false;
                if (Math.abs(rectF.width() - this.width) < AndroidUtilities.dp(1.0f) && Math.abs(rectF.height() - this.height) < AndroidUtilities.dp(1.0f)) {
                    z2 = false;
                }
                this.needScale = z2;
            }
            float f2 = this.scaleX;
            f = this.scaleY;
            fWidth = f2;
            z2 = this.needScale;
        } else {
            fWidth = rectF.width() / this.width;
            float fHeight = rectF.height() / this.height;
            if (Math.abs(rectF.width() - this.width) < AndroidUtilities.dp(1.0f) && Math.abs(rectF.height() - this.height) < AndroidUtilities.dp(1.0f)) {
                z2 = false;
            }
            f = fHeight;
        }
        if (!z2) {
            canvas.drawBitmap(this.renderingBitmap, rectF.left, rectF.top, paint);
        } else if (this.scaleByCanvas) {
            this.srcRect.set(0, 0, this.renderingBitmap.getWidth(), this.renderingBitmap.getHeight());
            canvas.drawBitmap(this.renderingBitmap, this.srcRect, rectF, paint);
        } else {
            canvas.save();
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(fWidth, f);
            canvas.drawBitmap(this.renderingBitmap, 0.0f, 0.0f, paint);
            canvas.restore();
        }
        if (!this.isRunning || z) {
            return;
        }
        invalidateInternal();
    }

    public void updateCurrentFrame(long j, boolean z) {
        int i;
        Integer num;
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        long j2 = j;
        long j3 = j2 - this.lastFrameTime;
        if (z && !this.shouldLimitFps) {
            i = this.timeBetweenFrames - 16;
        } else {
            float f = AndroidUtilities.screenRefreshRate;
            if (f <= 60.0f || (z && f <= 80.0f)) {
                i = this.timeBetweenFrames - 6;
            } else {
                i = this.timeBetweenFrames;
            }
        }
        if (this.isRunning) {
            if (this.renderingBitmap == null && this.nextRenderingBitmap == null) {
                scheduleNextGetFrame();
                return;
            }
            if (this.nextRenderingBitmap != null) {
                if (this.renderingBitmap == null || (j3 >= i && !this.skipFrameUpdate)) {
                    HashMap map = this.vibrationPattern;
                    if (map != null && this.allowVibration && (num = (Integer) map.get(Integer.valueOf(this.currentFrame - 1))) != null) {
                        try {
                            Activity activity = LaunchActivity.instance;
                            if (activity == null) {
                                activity = BubbleActivity.instance;
                            }
                            activity.getWindow().getDecorView().performHapticFeedback(num.intValue() == 1 ? 0 : 3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    setCurrentFrame(j2, j3, i, false);
                    return;
                }
                return;
            }
            return;
        }
        if ((this.forceFrameRedraw || (this.decodeSingleFrame && j3 >= i)) && this.nextRenderingBitmap != null) {
            setCurrentFrame(j2, j3, i, true);
        }
    }

    public void setAllowVibration(boolean z) {
        this.allowVibration = z;
    }

    public void resetVibrationAfterRestart(boolean z) {
        this.resetVibrationAfterRestart = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.height;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.width;
    }

    public Bitmap getAnimatedBitmap() {
        if (this.renderingBitmap != null) {
            return this.renderingBitmap;
        }
        if (this.nextRenderingBitmap != null) {
            return this.nextRenderingBitmap;
        }
        return null;
    }

    public boolean hasBitmap() {
        return (this.isRecycled || (this.renderingBitmap == null && this.nextRenderingBitmap == null) || this.isInvalid) ? false : true;
    }

    public void setInvalidateOnProgressSet(boolean z) {
        this.invalidateOnProgressSet = z;
    }

    public boolean isGeneratingCache() {
        return this.cacheGenerateTask != null;
    }

    public boolean isLastFrame() {
        return this.currentFrame == getFramesCount() - 1;
    }

    @Override // org.telegram.messenger.utils.BitmapsCache.Cacheable
    public void prepareForGenerateCache() {
        File file;
        String string = this.args.file.toString();
        NativePtrArgs nativePtrArgs = this.args;
        long jCreate = create(string, nativePtrArgs.json, this.width, this.height, this.createdForFirstFrame ? this.metaData : new int[3], false, nativePtrArgs.colorReplacement, false, nativePtrArgs.fitzModifier);
        this.generateCacheNativePtr = jCreate;
        if (jCreate != 0 || (file = this.file) == null) {
            return;
        }
        file.delete();
    }

    public void setGeneratingFrame(int i) {
        this.generateCacheFramePointer = i;
    }

    @Override // org.telegram.messenger.utils.BitmapsCache.Cacheable
    public int getNextFrame(Bitmap bitmap) {
        long j = this.generateCacheNativePtr;
        if (j == 0) {
            return -1;
        }
        int i = this.shouldLimitFps ? 2 : 1;
        if (getFrame(j, this.generateCacheFramePointer, bitmap, this.width, this.height, bitmap.getRowBytes(), true) == -5) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return getNextFrame(bitmap);
        }
        int i2 = this.generateCacheFramePointer + i;
        this.generateCacheFramePointer = i2;
        return i2 > this.metaData[0] ? 0 : 1;
    }

    public void cacheFrame(int i) {
        if (this.rawBackgroundBitmapFrame != i || this.rawBackgroundBitmap == null) {
            if (this.rawBackgroundBitmap == null) {
                this.rawBackgroundBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
            }
            long j = this.nativePtr;
            this.rawBackgroundBitmapFrame = i;
            Bitmap bitmap = this.rawBackgroundBitmap;
            getFrame(j, i, bitmap, this.width, this.height, bitmap.getRowBytes(), true);
        }
    }

    public void drawFrame(Canvas canvas, int i) {
        cacheFrame(i);
        if (this.rawBackgroundBitmap != null) {
            android.graphics.Rect rect = AndroidUtilities.rectTmp2;
            rect.set(0, 0, this.width, this.height);
            canvas.drawBitmap(this.rawBackgroundBitmap, rect, getBounds(), getPaint());
        }
    }

    @Override // org.telegram.messenger.utils.BitmapsCache.Cacheable
    public void releaseForGenerateCache() {
        long j = this.generateCacheNativePtr;
        if (j != 0) {
            destroy(j);
            this.generateCacheNativePtr = 0L;
        }
    }

    public void setMasterParent(View view) {
        this.masterParent = view;
    }

    public boolean canLoadFrames() {
        return this.precache ? this.bitmapsCache != null || this.fallbackCache : this.nativePtr != 0;
    }

    private class NativePtrArgs {
        public int[] colorReplacement;
        File file;
        public int fitzModifier;
        String json;

        private NativePtrArgs(RLottieDrawable rLottieDrawable) {
        }
    }

    public void setAllowDrawFramesWhileCacheGenerating(boolean z) {
        this.allowDrawFramesWhileCacheGenerating = z;
    }
}

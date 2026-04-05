package ru.ok.android.externcalls.sdk.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.webrtc.GlRectDrawer;
import org.webrtc.Logging;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: compiled from: TextureViewRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public class TextureViewRenderer extends TextureView implements VideoSink {
    public static final Companion Companion = new Companion(null);
    private static long textureViewCounter;
    private final Point alternateLayoutOutPoint;
    private boolean clearImageOnSizeChange;
    private final Runnable deliverPostponedFrameRunnable;
    private volatile boolean doRender;
    private FrameDecorator frameDecorator;
    private volatile Function1 frameSkipPredicate;
    private final AtomicBoolean isFirstFrameRendered;
    private boolean isInitialized;
    private boolean isReleased;
    private VideoRendererInterface.FrameSizeListener lastSizeListener;
    private final AtomicBoolean layoutReadyToRender;
    private final FrameSize measureFrameSize;
    private volatile boolean needsClearImage;
    private final AtomicReference postponedFrame;
    private final Runnable postponedFrameSafeguard;
    private final PostponedFrameStatistics postponedFrameStatistics;
    private RendererCommon.RendererEvents rendererEvents;
    private final String resourceName;
    private final FrameSize rotatedFrameSize;
    private Surface surface;
    private int textureHeight;
    private int textureWidth;
    private boolean useAlternateLayout;
    private final RendererCommon.VideoLayoutMeasure videoLayoutMeasure;
    private final VideoRendererInterface videoRenderer;

    /* JADX INFO: compiled from: TextureViewRenderer.kt */
    public interface SizeChangeListener {
    }

    public final SizeChangeListener getSizeChangeListener() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureViewRenderer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String resourceName = getResourceName();
        this.resourceName = resourceName;
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        this.videoRenderer = VideoRendererInterface.Companion.createRenderer(resourceName);
        this.isFirstFrameRendered = new AtomicBoolean(false);
        this.rotatedFrameSize = new FrameSize(0, 0, 0, 7, null);
        this.measureFrameSize = new FrameSize(0, 0, 0, 7, null);
        this.doRender = true;
        this.layoutReadyToRender = new AtomicBoolean(false);
        this.postponedFrame = new AtomicReference(null);
        this.postponedFrameSafeguard = new Runnable() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                TextureViewRenderer.postponedFrameSafeguard$lambda$0(this.f$0);
            }
        };
        this.deliverPostponedFrameRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                TextureViewRenderer.deliverPostponedFrameRunnable$lambda$1(this.f$0);
            }
        };
        this.frameDecorator = FrameDecorator.Companion.getEMPTY();
        this.alternateLayoutOutPoint = new Point();
        this.postponedFrameStatistics = new PostponedFrameStatistics(resourceName);
        this.clearImageOnSizeChange = true;
        setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                ThreadUtils.checkIsOnMainThread();
                Surface surface = TextureViewRenderer.this.surface;
                if (surface != null) {
                    surface.release();
                }
                TextureViewRenderer.this.surface = null;
                TextureViewRenderer textureViewRenderer = TextureViewRenderer.this;
                Surface surface2 = new Surface(surfaceTexture);
                TextureViewRenderer.this.videoRenderer.createEglSurface(surface2);
                textureViewRenderer.surface = surface2;
                TextureViewRenderer.this.updateTextureSize(i2, i3);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                ThreadUtils.checkIsOnMainThread();
                TextureViewRenderer.this.logD("surfaceChanged: size: " + i2 + "x" + i3);
                TextureViewRenderer.this.updateTextureSize(i2, i3);
                if (TextureViewRenderer.this.getClearImageOnSizeChange()) {
                    TextureViewRenderer.this.needsClearImage = true;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                ThreadUtils.checkIsOnMainThread();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                TextureViewRenderer.this.videoRenderer.releaseEglSurface(new Function0() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer$1$onSurfaceTextureDestroyed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m18482invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m18482invoke() {
                        countDownLatch.countDown();
                    }
                });
                ThreadUtils.awaitUninterruptibly(countDownLatch);
                Surface surface = TextureViewRenderer.this.surface;
                if (surface != null) {
                    surface.release();
                }
                TextureViewRenderer.this.surface = null;
                TextureViewRenderer.this.updateTextureSize(0, 0);
                return true;
            }
        });
    }

    public /* synthetic */ TextureViewRenderer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setSizeChangeListener(SizeChangeListener sizeChangeListener) {
        notifyTextureSizeChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postponedFrameSafeguard$lambda$0(TextureViewRenderer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dropPostponedFrameIfExists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deliverPostponedFrameRunnable$lambda$1(TextureViewRenderer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.deliverPostponedFrame();
    }

    public boolean getUseAlternateLayout() {
        return this.useAlternateLayout;
    }

    public void setUseAlternateLayout(boolean z) {
        this.useAlternateLayout = z;
    }

    public final boolean getClearImageOnSizeChange() {
        return this.clearImageOnSizeChange;
    }

    public final void setClearImageOnSizeChange(boolean z) {
        this.clearImageOnSizeChange = z;
    }

    public boolean getHasImage() {
        return this.isFirstFrameRendered.get();
    }

    public boolean init(CallOpenGLRenderer renderer, RendererCommon.RendererEvents rendererEvents, RendererCommon.GlDrawer drawer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        if (this.isInitialized) {
            return false;
        }
        ThreadUtils.checkIsOnMainThread();
        this.rendererEvents = rendererEvents;
        this.rotatedFrameSize.set(0, 0, 0, false);
        this.videoRenderer.init(renderer, drawer);
        this.isInitialized = true;
        return true;
    }

    public boolean init(CallOpenGLRenderer renderer, RendererCommon.RendererEvents rendererEvents, FrameDecorator frameDecorator) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(frameDecorator, "frameDecorator");
        this.frameDecorator = frameDecorator;
        return init(renderer, rendererEvents, new GlRectDrawer());
    }

    public void setFrameDecorator(FrameDecorator decorator) {
        Intrinsics.checkNotNullParameter(decorator, "decorator");
        this.frameDecorator = decorator;
    }

    public void setFrameSizeListener(final Function2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        maybeReleaseLastSizeListener();
        VideoRendererInterface videoRendererInterface = this.videoRenderer;
        VideoRendererInterface.FrameSizeListener frameSizeListener = new VideoRendererInterface.FrameSizeListener() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer$$ExternalSyntheticLambda2
            @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface.FrameSizeListener
            public final void onFrame(int i, int i2) {
                TextureViewRenderer.setFrameSizeListener$lambda$2(listener, i, i2);
            }
        };
        this.lastSizeListener = frameSizeListener;
        videoRendererInterface.addFrameSizeListener(frameSizeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFrameSizeListener$lambda$2(Function2 listener, int i, int i2) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void setFrameSkipCondition(Function1 function1) {
        this.frameSkipPredicate = function1;
    }

    public void release() {
        if (this.isReleased) {
            return;
        }
        dropPostponedFrameIfExists();
        this.rendererEvents = null;
        maybeReleaseLastSizeListener();
        this.videoRenderer.release();
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.isFirstFrameRendered.set(false);
        this.isReleased = true;
    }

    public void setMirror(boolean z) {
        this.videoRenderer.setMirror(z);
    }

    public void setScalingType(RendererCommon.ScalingType scalingType) {
        Intrinsics.checkNotNullParameter(scalingType, "scalingType");
        ThreadUtils.checkIsOnMainThread();
        this.videoLayoutMeasure.setScalingType(scalingType);
    }

    public void setRenderEventsListener(RendererCommon.RendererEvents rendererEvents) {
        this.rendererEvents = rendererEvents;
    }

    public final void setFpsReduction(float f) {
        this.videoRenderer.setFpsReduction(f);
    }

    public final void setRender(boolean z) {
        this.doRender = z;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (this.doRender) {
            VideoFrame videoFrameApply = this.frameDecorator.apply(frame);
            Function1 function1 = this.frameSkipPredicate;
            if (function1 == null || !((Boolean) function1.invoke(frame)).booleanValue()) {
                handleFrame(videoFrameApply, false);
            }
        }
    }

    private final void handleFrame(VideoFrame videoFrame, boolean z) {
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        if (!updateFrameDimensionsAndReportEvents(buffer.getWidth(), buffer.getHeight(), videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), videoFrame.getRotation(), z)) {
            this.postponedFrameStatistics.rejected();
            return;
        }
        if (this.layoutReadyToRender.get()) {
            if (this.isFirstFrameRendered.compareAndSet(false, true)) {
                logD("Reporting first rendered frame.");
                RendererCommon.RendererEvents rendererEvents = this.rendererEvents;
                if (rendererEvents != null) {
                    rendererEvents.onFirstFrameRendered();
                }
            }
            if (this.needsClearImage) {
                this.needsClearImage = false;
                this.videoRenderer.clearImage();
            }
            this.videoRenderer.onFrame(videoFrame);
            dropPostponedFrameIfExists();
            if (z) {
                this.postponedFrameStatistics.delivered();
                return;
            }
            return;
        }
        logD("skipping frame");
        if (isAttachedToWindow() && isShown()) {
            postponeFrame(videoFrame, z);
        }
    }

    private final void postponeFrame(VideoFrame videoFrame, boolean z) {
        videoFrame.retain();
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.postponedFrameSafeguard);
        }
        VideoFrame videoFrame2 = (VideoFrame) this.postponedFrame.getAndSet(videoFrame);
        if (videoFrame2 != null) {
            videoFrame2.release();
            this.postponedFrameStatistics.dropped();
        }
        Handler handler2 = getHandler();
        if (handler2 != null) {
            handler2.postDelayed(this.postponedFrameSafeguard, 250L);
        }
        this.postponedFrameStatistics.postponed(z);
    }

    private final void dropPostponedFrameIfExists() {
        VideoFrame videoFrame = (VideoFrame) this.postponedFrame.getAndSet(null);
        if (videoFrame != null) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacks(this.deliverPostponedFrameRunnable);
                handler.removeCallbacks(this.postponedFrameSafeguard);
            }
            videoFrame.release();
            this.postponedFrameStatistics.dropped();
        }
    }

    private final void deliverPostponedFrame() {
        VideoFrame videoFrame = (VideoFrame) this.postponedFrame.getAndSet(null);
        if (videoFrame != null) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacks(this.postponedFrameSafeguard);
            }
            try {
                handleFrame(videoFrame, true);
            } finally {
                videoFrame.release();
            }
        }
    }

    private final void maybeReleaseLastSizeListener() {
        VideoRendererInterface.FrameSizeListener frameSizeListener = this.lastSizeListener;
        if (frameSizeListener != null) {
            this.videoRenderer.removeFrameSizeListener(frameSizeListener);
        }
        this.lastSizeListener = null;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Point pointMeasure;
        ThreadUtils.checkIsOnMainThread();
        this.rotatedFrameSize.get(this.measureFrameSize);
        if (getUseAlternateLayout()) {
            int size = View.MeasureSpec.getSize(i2);
            int size2 = View.MeasureSpec.getSize(i);
            float fRatio = this.measureFrameSize.ratio();
            int i3 = (int) (size * fRatio);
            if (i3 <= size2) {
                size2 = i3;
            }
            if (size2 > View.MeasureSpec.getSize(i) * 2) {
                size2 = View.MeasureSpec.getSize(i) * 2;
            }
            this.alternateLayoutOutPoint.set(size2, (int) (size2 / fRatio));
            pointMeasure = this.alternateLayoutOutPoint;
        } else {
            pointMeasure = this.videoLayoutMeasure.measure(i, i2, this.measureFrameSize.width(), this.measureFrameSize.height());
            Intrinsics.checkNotNull(pointMeasure);
        }
        setMeasuredDimension(pointMeasure.x, pointMeasure.y);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        logD("layout view");
        this.videoRenderer.setLayoutAspectRatio((i3 - i) / (i4 - i2));
        if (!this.layoutReadyToRender.compareAndSet(false, true) || getHandler() == null) {
            return;
        }
        removeCallbacks(this.deliverPostponedFrameRunnable);
        post(this.deliverPostponedFrameRunnable);
    }

    private final String getResourceName() {
        try {
            return getResources().getResourceEntryName(getId()) + ": ";
        } catch (Resources.NotFoundException unused) {
            long j = textureViewCounter;
            textureViewCounter = 1 + j;
            return "tvr" + j;
        }
    }

    private final boolean updateFrameDimensionsAndReportEvents(int i, int i2, final int i3, final int i4, int i5, boolean z) {
        if (!this.rotatedFrameSize.set(i3, i4, i5, z)) {
            return true;
        }
        if (z) {
            return false;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.deliverPostponedFrameRunnable);
        }
        this.layoutReadyToRender.set(false);
        logD("Reporting frame resolution changed to " + i + "x" + i2 + " with rotation " + i5);
        RendererCommon.RendererEvents rendererEvents = this.rendererEvents;
        if (rendererEvents != null) {
            rendererEvents.onFrameResolutionChanged(i, i2, i5);
        }
        post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TextureViewRenderer.updateFrameDimensionsAndReportEvents$lambda$8(this.f$0, i3, i4);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFrameDimensionsAndReportEvents$lambda$8(TextureViewRenderer this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        this$0.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str) {
        Logging.d("TextureViewRenderer", this.resourceName + "  " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTextureSize(int i, int i2) {
        this.textureWidth = i;
        this.textureHeight = i2;
        notifyTextureSizeChanged();
    }

    private final void notifyTextureSizeChanged() {
        post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.ui.TextureViewRenderer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TextureViewRenderer.notifyTextureSizeChanged$lambda$9(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyTextureSizeChanged$lambda$9(TextureViewRenderer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    /* JADX INFO: compiled from: TextureViewRenderer.kt */
    private static final class PostponedFrameStatistics {
        private long deliveredCount;
        private long droppedCount;
        private long lastLogTime;
        private final String name;
        private long postponedCount;
        private long rejectedCount;
        private long repostponedCount;

        public PostponedFrameStatistics(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public final void postponed(boolean z) {
            if (z) {
                this.repostponedCount++;
            } else {
                this.postponedCount++;
            }
            logStatisticsIfNeeded();
        }

        public final void delivered() {
            this.deliveredCount++;
            logStatisticsIfNeeded();
        }

        public final void dropped() {
            this.droppedCount++;
            logStatisticsIfNeeded();
        }

        public final void rejected() {
            this.rejectedCount++;
            logStatisticsIfNeeded();
        }

        private final void logStatisticsIfNeeded() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.lastLogTime < 20000) {
                return;
            }
            long j = this.postponedCount;
            double percent = j > 0 ? toPercent(this.deliveredCount / j) : 0.0d;
            long j2 = this.postponedCount;
            double percent2 = j2 > 0 ? toPercent(this.rejectedCount / j2) : 0.0d;
            long j3 = this.postponedCount;
            double percent3 = j3 > 0 ? toPercent(this.droppedCount / j3) : 0.0d;
            double d = percent2;
            Logging.d("TextureViewRenderer_pfs_" + this.name, "postponed: " + this.postponedCount + ", re-postponed: " + this.repostponedCount + ", dropped: " + this.droppedCount + " (" + percent3 + "%), delivered: " + this.deliveredCount + " (" + percent + "%), rejected: " + this.rejectedCount + " (" + d + "%)");
            this.repostponedCount = 0L;
            this.postponedCount = 0L;
            this.deliveredCount = 0L;
            this.rejectedCount = 0L;
            this.droppedCount = 0L;
            this.lastLogTime = jElapsedRealtime;
        }

        private final double toPercent(double d) {
            return MathKt.roundToLong(d * ((double) AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND)) / 100.0d;
        }
    }

    /* JADX INFO: compiled from: TextureViewRenderer.kt */
    private static final class FrameSize {
        private int frameRotation;
        private int rotatedFrameHeight;
        private int rotatedFrameWidth;

        public FrameSize(int i, int i2, int i3) {
            this.rotatedFrameWidth = i;
            this.rotatedFrameHeight = i2;
            this.frameRotation = i3;
        }

        public /* synthetic */ FrameSize(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
        }

        public final synchronized boolean set(int i, int i2, int i3, boolean z) {
            return unsafeSet(i, i2, i3, z);
        }

        private final boolean unsafeSet(int i, int i2, int i3, boolean z) {
            if (this.rotatedFrameWidth == i && this.rotatedFrameHeight == i2 && this.frameRotation == i3) {
                return false;
            }
            if (!z) {
                this.rotatedFrameWidth = i;
                this.rotatedFrameHeight = i2;
                this.frameRotation = i3;
            }
            return true;
        }

        public final float ratio() {
            return this.rotatedFrameWidth / this.rotatedFrameHeight;
        }

        public final int width() {
            return this.rotatedFrameWidth;
        }

        public final int height() {
            return this.rotatedFrameHeight;
        }

        public final synchronized void get(FrameSize size) {
            Intrinsics.checkNotNullParameter(size, "size");
            size.unsafeSet(this.rotatedFrameWidth, this.rotatedFrameHeight, this.frameRotation, false);
        }
    }

    /* JADX INFO: compiled from: TextureViewRenderer.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

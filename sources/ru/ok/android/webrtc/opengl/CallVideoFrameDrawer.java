package ru.ok.android.webrtc.opengl;

import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okcalls.f1;
import org.webrtc.RendererCommon;
import org.webrtc.VideoFrame;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class CallVideoFrameDrawer extends CallOpenGLDrawer {
    public static final AtomicInteger m = new AtomicInteger(0);
    public final String b;
    public final CopyOnWriteArrayList c;
    public final AtomicReference d;
    public final CallRendererFpsControl e;
    public final CallRendererFrameTransform f;
    public CallOpenGLRenderer g;
    public final Object h;
    public Surface i;
    public final String j;
    public RendererCommon.GlDrawer k;
    public final CallVideoFrameDrawerStatistics l;

    public static final class CallVideoFrameDrawerError extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallVideoFrameDrawerError(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public interface FrameListener {
        void onFrame(int i, int i2);
    }

    public CallVideoFrameDrawer(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.b = name;
        this.c = new CopyOnWriteArrayList();
        this.d = new AtomicReference(null);
        this.e = new CallRendererFpsControl();
        this.f = new CallRendererFrameTransform();
        this.h = new Object();
        this.j = "CallOpenGL_drawer_" + name;
        this.l = new CallVideoFrameDrawerStatistics(name, new f1(this));
    }

    public final void addFrameListener(FrameListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.add(listener);
    }

    public final void clearImage() {
        synchronized (this.h) {
            CallOpenGLRenderer callOpenGLRenderer = this.g;
            if (callOpenGLRenderer != null) {
                callOpenGLRenderer.clearImage(this);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void createEglSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.h) {
            try {
                CallOpenGLRenderer callOpenGLRenderer = this.g;
                if (callOpenGLRenderer != null) {
                    callOpenGLRenderer.getLogger$webrtc_android_sdk_release().log(this.j, "External request for surface creation");
                    callOpenGLRenderer.createSurface(this, surface);
                } else {
                    this.i = surface;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final RendererCommon.GlDrawer getDrawer$webrtc_android_sdk_release() {
        return this.k;
    }

    public final void init(CallOpenGLRenderer renderer, RendererCommon.GlDrawer glDrawer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        synchronized (this.h) {
            try {
                if (this.g != null) {
                    return;
                }
                this.g = renderer;
                renderer.initDrawer$webrtc_android_sdk_release(this, glDrawer);
                Surface surface = this.i;
                if (surface != null) {
                    renderer.getLogger$webrtc_android_sdk_release().log(this.j, "Got postponed surface request, process and reset reference");
                    renderer.createSurface(this, surface);
                }
                this.i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onFrame(VideoFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        getStatistics$webrtc_android_sdk_release().frameReceived();
        synchronized (this.h) {
            try {
                CallOpenGLRenderer callOpenGLRenderer = this.g;
                if (callOpenGLRenderer == null) {
                    return;
                }
                AtomicReference atomicReference = this.d;
                frame.retain();
                Object andSet = atomicReference.getAndSet(frame);
                if (andSet == null) {
                    callOpenGLRenderer.render$webrtc_android_sdk_release(this);
                }
                Unit unit = Unit.INSTANCE;
                VideoFrame videoFrame = (VideoFrame) andSet;
                if (videoFrame != null) {
                    videoFrame.release();
                    getStatistics$webrtc_android_sdk_release().frameDropped();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public void onInitialize$webrtc_android_sdk_release(CallOpenGLContext context, Object obj) {
        RTCLog logger$webrtc_android_sdk_release;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.webrtc.RendererCommon.GlDrawer");
        this.k = (RendererCommon.GlDrawer) obj;
        getStatistics$webrtc_android_sdk_release().reset(System.nanoTime());
        CallOpenGLRenderer callOpenGLRenderer = this.g;
        if (callOpenGLRenderer == null || (logger$webrtc_android_sdk_release = callOpenGLRenderer.getLogger$webrtc_android_sdk_release()) == null) {
            throw new CallVideoFrameDrawerError("Render is missing inside onInitialize() callback");
        }
        int iIncrementAndGet = m.incrementAndGet();
        logger$webrtc_android_sdk_release.log(this.j, "Instance " + this.b + " initialized. Total count is " + iIncrementAndGet);
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public void onRelease$webrtc_android_sdk_release(CallOpenGLContext context) {
        RTCLog logger$webrtc_android_sdk_release;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this.h) {
            this.i = null;
            CallOpenGLRenderer callOpenGLRenderer = this.g;
            if (callOpenGLRenderer != null && (logger$webrtc_android_sdk_release = callOpenGLRenderer.getLogger$webrtc_android_sdk_release()) != null) {
                this.g = null;
                VideoFrame videoFrame = (VideoFrame) this.d.getAndSet(null);
                if (videoFrame != null) {
                    videoFrame.release();
                    Unit unit = Unit.INSTANCE;
                }
                RendererCommon.GlDrawer glDrawer = this.k;
                if (glDrawer != null) {
                    glDrawer.release();
                }
                this.k = null;
                int iDecrementAndGet = m.decrementAndGet();
                logger$webrtc_android_sdk_release.log(this.j, "Instance " + this.b + " released. Remaining count is " + iDecrementAndGet);
            }
        }
    }

    public final void release() {
        synchronized (this.h) {
            CallOpenGLRenderer callOpenGLRenderer = this.g;
            if (callOpenGLRenderer == null) {
                return;
            }
            callOpenGLRenderer.releaseDrawer$webrtc_android_sdk_release(this);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void releaseEglSurface(Function0 onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        synchronized (this.h) {
            this.i = null;
            CallOpenGLRenderer callOpenGLRenderer = this.g;
            if (callOpenGLRenderer != null) {
                callOpenGLRenderer.getLogger$webrtc_android_sdk_release().log(this.j, "External request for surface release");
                callOpenGLRenderer.releaseSurface(this, onDone);
            } else {
                Unit unit = Unit.INSTANCE;
                onDone.invoke();
            }
        }
    }

    public final void removeFrameListener(FrameListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.remove(listener);
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public void render$webrtc_android_sdk_release(CallOpenGLRenderer renderer, CallOpenGLContext context) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(context, "context");
        VideoFrame videoFrame = (VideoFrame) this.d.getAndSet(null);
        if (videoFrame == null) {
            return;
        }
        if (this.e.shouldRenderFrame()) {
            try {
                int rotatedWidth = videoFrame.getRotatedWidth();
                int rotatedHeight = videoFrame.getRotatedHeight();
                renderer.render$webrtc_android_sdk_release(context, this, videoFrame, this.f.getModifiers(rotatedWidth / rotatedHeight));
                getStatistics$webrtc_android_sdk_release().frameRendered();
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((FrameListener) it.next()).onFrame(rotatedWidth, rotatedHeight);
                }
            } finally {
                videoFrame.release();
            }
        }
    }

    public final void setFpsReduction(float f) {
        this.e.setFpsReduction(f);
    }

    public final void setLayoutAspectRatio(float f) {
        this.f.setLayoutAspectRatio(f);
    }

    public final void setMirror(boolean z) {
        this.f.setMirror(z);
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public CallVideoFrameDrawerStatistics getStatistics$webrtc_android_sdk_release() {
        return this.l;
    }
}

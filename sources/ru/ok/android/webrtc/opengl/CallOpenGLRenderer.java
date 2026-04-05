package ru.ok.android.webrtc.opengl;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okcalls.o0;
import okcalls.q0;
import okcalls.r0;
import okcalls.s0;
import okcalls.t0;
import okcalls.u0;
import okcalls.v0;
import okcalls.w0;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.GlRectDrawer;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoFrameDrawer;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.opengl.CallRendererFrameTransform;

/* JADX INFO: loaded from: classes5.dex */
public final class CallOpenGLRenderer {
    public static final Companion Companion = new Companion(null);
    public final RTCLog a;
    public final EglBase.Context b;
    public final int[] c;
    public final AnonymousClass1 d;
    public final String e;
    public final CallOpenGLContext f;
    public final Matrix g;
    public final VideoFrameDrawer h;
    public final GlRectDrawer i;
    public final ArrayList j;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Runnable, ru.ok.android.webrtc.opengl.CallOpenGLRenderer$1] */
    public CallOpenGLRenderer(RTCLog logger, EglBase.Context sharedContext, int[] configAttributes, String str) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sharedContext, "sharedContext");
        Intrinsics.checkNotNullParameter(configAttributes, "configAttributes");
        this.a = logger;
        this.b = sharedContext;
        this.c = configAttributes;
        this.e = "CallOpenGL_renderer_" + str;
        Intrinsics.checkNotNull(sharedContext, "null cannot be cast to non-null type org.webrtc.EglBase14.Context");
        EGLContext rawContext = ((EglBase14.Context) sharedContext).getRawContext();
        Intrinsics.checkNotNullExpressionValue(rawContext, "getRawContext(...)");
        this.f = new CallOpenGLContext(logger, rawContext, configAttributes, new s0(this), str);
        this.g = new Matrix();
        this.h = new VideoFrameDrawer();
        this.i = new GlRectDrawer();
        this.j = new ArrayList();
        ?? r8 = new Runnable() { // from class: ru.ok.android.webrtc.opengl.CallOpenGLRenderer.1
            @Override // java.lang.Runnable
            public void run() {
                List list = CallOpenGLRenderer.this.j;
                CallOpenGLRenderer callOpenGLRenderer = CallOpenGLRenderer.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((CallOpenGLDrawer) it.next()).getStatistics$webrtc_android_sdk_release().log(callOpenGLRenderer.getLogger$webrtc_android_sdk_release());
                }
                CallOpenGLRenderer.this.postDelayed$webrtc_android_sdk_release(this, 5000L);
            }
        };
        postDelayed$webrtc_android_sdk_release(r8, 5000L);
        this.d = r8;
    }

    public static final void access$onReleaseContext(CallOpenGLRenderer callOpenGLRenderer, CallOpenGLContext callOpenGLContext) {
        callOpenGLContext.cancel(callOpenGLRenderer.d);
        callOpenGLRenderer.a.log(callOpenGLRenderer.e, "Statistics report task cancelled");
        callOpenGLRenderer.a(callOpenGLContext);
        callOpenGLRenderer.i.release();
        callOpenGLRenderer.a.log(callOpenGLRenderer.e, "Shared holder released");
        callOpenGLRenderer.h.release();
        callOpenGLRenderer.a.log(callOpenGLRenderer.e, "Frame drawer released");
    }

    public static final void access$releaseDrawerImpl(CallOpenGLRenderer callOpenGLRenderer, CallOpenGLContext callOpenGLContext, CallOpenGLDrawer callOpenGLDrawer) {
        callOpenGLRenderer.getClass();
        EGLSurface surface$webrtc_android_sdk_release = callOpenGLDrawer.getSurface$webrtc_android_sdk_release();
        callOpenGLDrawer.setSurface$webrtc_android_sdk_release(null);
        callOpenGLContext.releaseSurface(surface$webrtc_android_sdk_release);
        callOpenGLDrawer.onRelease$webrtc_android_sdk_release(callOpenGLContext);
    }

    public static final void access$releaseDrawerSurface(CallOpenGLRenderer callOpenGLRenderer, CallOpenGLContext callOpenGLContext, CallOpenGLDrawer callOpenGLDrawer) {
        callOpenGLRenderer.getClass();
        EGLSurface surface$webrtc_android_sdk_release = callOpenGLDrawer.getSurface$webrtc_android_sdk_release();
        callOpenGLDrawer.setSurface$webrtc_android_sdk_release(null);
        callOpenGLContext.releaseSurface(surface$webrtc_android_sdk_release);
    }

    public final void a(CallOpenGLContext callOpenGLContext) {
        this.a.log(this.e, "Will now release " + this.j.size() + " registered drawers");
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            CallOpenGLDrawer callOpenGLDrawer = (CallOpenGLDrawer) obj;
            EGLSurface surface$webrtc_android_sdk_release = callOpenGLDrawer.getSurface$webrtc_android_sdk_release();
            callOpenGLDrawer.setSurface$webrtc_android_sdk_release(null);
            callOpenGLContext.releaseSurface(surface$webrtc_android_sdk_release);
            callOpenGLDrawer.onRelease$webrtc_android_sdk_release(callOpenGLContext);
        }
        this.a.log(this.e, this.j.size() + " drawers were released");
        this.j.clear();
    }

    public final void clearImage(CallVideoFrameDrawer owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f.postAtFrontOfQueue("clearImage", new o0(owner));
    }

    public final void createSurface(CallOpenGLDrawer drawer, Surface surface) {
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.f.postAtFrontOfQueue("createSurface", new q0(drawer, surface));
    }

    public final RTCLog getLogger$webrtc_android_sdk_release() {
        return this.a;
    }

    public final void initDrawer$webrtc_android_sdk_release(CallOpenGLDrawer frameDrawer, Object obj) {
        Intrinsics.checkNotNullParameter(frameDrawer, "frameDrawer");
        this.f.postAtFrontOfQueue("initDrawer", new r0(frameDrawer, obj, this));
    }

    public final boolean post$webrtc_android_sdk_release(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.f.post("post", block);
    }

    public final boolean postDelayed$webrtc_android_sdk_release(Runnable block, long j) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.f.postDelayed(block, j);
    }

    public final void release() {
        ThreadUtils.awaitUninterruptibly(this.f.release());
    }

    public final void releaseDrawer$webrtc_android_sdk_release(CallOpenGLDrawer frameDrawer) {
        Intrinsics.checkNotNullParameter(frameDrawer, "frameDrawer");
        this.f.postAtFrontOfQueue("releaseDrawer", new t0(this, frameDrawer));
    }

    public final void releaseSurface(CallOpenGLDrawer drawer, Function0 function0) {
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        if (this.f.postAtFrontOfQueue("releaseSurface", new u0(this, drawer, function0)) || function0 == null) {
            return;
        }
        function0.invoke();
    }

    public final void render$webrtc_android_sdk_release(CallOpenGLDrawer display) {
        Intrinsics.checkNotNullParameter(display, "display");
        this.f.post("render", new v0(display, this));
    }

    public final void renderLater$webrtc_android_sdk_release(CallOpenGLDrawer display, long j) {
        Intrinsics.checkNotNullParameter(display, "display");
        this.f.postDelayed("renderLater", new w0(display, this), j);
    }

    public final void render$webrtc_android_sdk_release(CallOpenGLContext glContext, CallVideoFrameDrawer frameDrawer, VideoFrame frame, CallRendererFrameTransform.Modifiers modifiers) {
        Intrinsics.checkNotNullParameter(glContext, "glContext");
        Intrinsics.checkNotNullParameter(frameDrawer, "frameDrawer");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(modifiers, "modifiers");
        EGLSurface surface$webrtc_android_sdk_release = frameDrawer.getSurface$webrtc_android_sdk_release();
        if (surface$webrtc_android_sdk_release == null || Intrinsics.areEqual(surface$webrtc_android_sdk_release, EGL14.EGL_NO_SURFACE)) {
            return;
        }
        long jNanoTime = System.nanoTime();
        glContext.makeCurrent(surface$webrtc_android_sdk_release);
        glContext.checkForErrors("makeCurrent()");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        this.g.reset();
        this.g.preTranslate(0.5f, 0.5f);
        modifiers.apply(this.g);
        this.g.preTranslate(-0.5f, -0.5f);
        VideoFrameDrawer videoFrameDrawer = this.h;
        RendererCommon.GlDrawer drawer$webrtc_android_sdk_release = frameDrawer.getDrawer$webrtc_android_sdk_release();
        if (drawer$webrtc_android_sdk_release == null) {
            drawer$webrtc_android_sdk_release = this.i;
        }
        videoFrameDrawer.drawFrame(frame, drawer$webrtc_android_sdk_release, this.g, 0, 0, glContext.getSurfaceWidth(surface$webrtc_android_sdk_release), glContext.getSurfaceHeight(surface$webrtc_android_sdk_release));
        glContext.checkForErrors("drawFrame()");
        long jNanoTime2 = System.nanoTime();
        glContext.swapBuffers(surface$webrtc_android_sdk_release);
        long jNanoTime3 = System.nanoTime();
        frameDrawer.getStatistics$webrtc_android_sdk_release().trackDurations(jNanoTime3 - jNanoTime, jNanoTime3 - jNanoTime2);
        glContext.checkForErrors("swapBuffers()");
    }
}

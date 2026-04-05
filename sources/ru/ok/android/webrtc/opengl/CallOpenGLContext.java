package ru.ok.android.webrtc.opengl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okcalls.m0;
import okcalls.n0;
import org.webrtc.EglBase;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class CallOpenGLContext {
    public static final AtomicInteger l = new AtomicInteger(0);
    public final RTCLog a;
    public final Function1 b;
    public final HandlerThread c;
    public EGLContext d;
    public EGLDisplay e;
    public EGLConfig f;
    public EGLSurface g;
    public final Object h;
    public boolean i;
    public final String j;
    public final n0 k;

    public static class CallOpenGLContextException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallOpenGLContextException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public static final class CallOpenGLContextGLException extends CallOpenGLContextException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallOpenGLContextGLException(int i, String message) {
            super(message + ": 0x" + Integer.toHexString(i));
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public static final class CallOpenGLContextNotInitialized extends CallOpenGLContextException {
        public CallOpenGLContextNotInitialized() {
            super("VoipGLRenderer not initialized");
        }
    }

    public CallOpenGLContext(RTCLog logger, EGLContext sharedContext, int[] configAttributes, Function1 onBeforeRelease, String str) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sharedContext, "sharedContext");
        Intrinsics.checkNotNullParameter(configAttributes, "configAttributes");
        Intrinsics.checkNotNullParameter(onBeforeRelease, "onBeforeRelease");
        this.a = logger;
        this.b = onBeforeRelease;
        HandlerThread handlerThread = new HandlerThread((str == null ? "VoipGLRenderer" : str) + "Thread");
        this.c = handlerThread;
        this.g = EGL14.EGL_NO_SURFACE;
        this.h = new Object();
        str = str == null ? "CallOpenGL" : str;
        this.j = str;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.k = new n0(looper, logger, str + "_timings", new m0(this));
        a(sharedContext, configAttributes);
    }

    public static final void a(Function1 block, CallOpenGLContext this$0) {
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        block.invoke(this$0);
    }

    public static final void b(Function1 block, CallOpenGLContext this$0) {
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        block.invoke(this$0);
    }

    public static final void c(Function1 block, CallOpenGLContext this$0) {
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        block.invoke(this$0);
    }

    public final void cancel(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.k.removeCallbacks(runnable);
    }

    public final void checkForErrors(String context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            throw new CallOpenGLContextGLException(iEglGetError, context);
        }
    }

    public final void clearImage(EGLSurface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (surface == EGL14.EGL_NO_SURFACE) {
            return;
        }
        EGLDisplay eGLDisplay = this.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        makeCurrent(surface);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        EGL14.eglSwapBuffers(eGLDisplay, surface);
        checkForErrors("clearImage()");
    }

    public final EGLSurface createSurface(Surface surface) {
        EGLDisplay eGLDisplay;
        EGLConfig eGLConfig;
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (!surface.isValid() || (eGLDisplay = this.e) == null || (eGLConfig = this.f) == null) {
            return null;
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
        if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
            throw new CallOpenGLContextGLException(EGL14.eglGetError(), "createSurface()");
        }
        Intrinsics.checkNotNull(eGLSurfaceEglCreateWindowSurface);
        makeCurrent(eGLSurfaceEglCreateWindowSurface);
        GLES20.glPixelStorei(3317, 1);
        int iIncrementAndGet = l.incrementAndGet();
        this.a.log(this.j, "Surface created, total count is " + iIncrementAndGet);
        return eGLSurfaceEglCreateWindowSurface;
    }

    public final int getSurfaceHeight(EGLSurface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        EGLDisplay eGLDisplay = this.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, surface, 12374, iArr, 0);
        return iArr[0];
    }

    public final int getSurfaceWidth(EGLSurface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        EGLDisplay eGLDisplay = this.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, surface, 12375, iArr, 0);
        return iArr[0];
    }

    public final void makeCurrent(EGLSurface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (surface == EGL14.EGL_NO_SURFACE) {
            throw new CallOpenGLContextException("Wrong surface in makeCurrent()");
        }
        EGLContext eGLContext = this.d;
        if (eGLContext == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        EGLDisplay eGLDisplay = this.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        if (Intrinsics.areEqual(EGL14.eglGetCurrentContext(), this.d) && Intrinsics.areEqual(this.g, surface)) {
            return;
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay, surface, surface, eGLContext)) {
            throw new CallOpenGLContextGLException(EGL14.eglGetError(), "makeCurrent()");
        }
        this.g = surface;
    }

    public final boolean post(String name, final Function1 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return this.k.post(new Runnable() { // from class: ru.ok.android.webrtc.opengl.CallOpenGLContext$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CallOpenGLContext.a(block, this);
                }
            });
        } catch (IllegalStateException e) {
            this.a.reportException(this.j, "OpenGL tread died, is it fine?", e);
            return false;
        }
    }

    public final boolean postAtFrontOfQueue(String name, final Function1 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return this.k.postAtFrontOfQueue(new Runnable() { // from class: ru.ok.android.webrtc.opengl.CallOpenGLContext$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CallOpenGLContext.b(block, this);
                }
            });
        } catch (IllegalStateException e) {
            this.a.reportException(this.j, "OpenGL tread died, is it fine?", e);
            return false;
        }
    }

    public final boolean postDelayed(String name, final Function1 block, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return this.k.postDelayed(new Runnable() { // from class: ru.ok.android.webrtc.opengl.CallOpenGLContext$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallOpenGLContext.c(block, this);
                }
            }, j);
        } catch (IllegalStateException e) {
            this.a.reportException(this.j, "OpenGL tread died, is it fine?", e);
            return false;
        }
    }

    public final CountDownLatch release() {
        this.a.log(this.j, "Release requested");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.h) {
            if (!this.i) {
                this.a.log(this.j, "Already released, ignore");
                countDownLatch.countDown();
                return countDownLatch;
            }
            this.i = false;
            Unit unit = Unit.INSTANCE;
            this.k.postAtFrontOfQueue(new Runnable() { // from class: ru.ok.android.webrtc.opengl.CallOpenGLContext$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CallOpenGLContext.a(this.f$0, countDownLatch);
                }
            });
            this.a.log(this.j, "Release action submitted");
            return countDownLatch;
        }
    }

    public final void releaseSurface(EGLSurface eGLSurface) {
        if (eGLSurface == null || eGLSurface == EGL14.EGL_NO_SURFACE) {
            return;
        }
        EGLDisplay eGLDisplay = this.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        int iDecrementAndGet = l.decrementAndGet();
        this.a.log(this.j, "Surface destroyed, total count is " + iDecrementAndGet);
    }

    public final void swapBuffers(EGLSurface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        EGLDisplay eGLDisplay = this.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContextNotInitialized();
        }
        EGL14.eglSwapBuffers(eGLDisplay, surface);
        checkForErrors("swapBuffers()");
    }

    public final void a(final EGLContext eGLContext, final int[] iArr) {
        this.a.log(this.j, "OpenGL context initialization requested");
        synchronized (this.h) {
            if (this.i) {
                this.a.log(this.j, "OpenGL context is already initialized");
                return;
            }
            this.i = true;
            this.k.postAtFrontOfQueue(new Runnable() { // from class: ru.ok.android.webrtc.opengl.CallOpenGLContext$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CallOpenGLContext.a(this.f$0, iArr, eGLContext);
                }
            });
            this.a.log(this.j, "OpenGL context initialization task submitted");
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean postDelayed(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        try {
            return this.k.postDelayed(runnable, j);
        } catch (IllegalStateException e) {
            this.a.reportException(this.j, "OpenGL tread died, is it fine?", e);
            return false;
        }
    }

    public static final void a(CallOpenGLContext this$0, int[] configAttributes, EGLContext sharedContext) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(configAttributes, "$configAttributes");
        Intrinsics.checkNotNullParameter(sharedContext, "$sharedContext");
        this$0.a.log(this$0.j, "Initialize OpenGL context on openGL thread");
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            this$0.a.log(this$0.j, "No default display found, will not initialize");
            return;
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            Intrinsics.checkNotNull(eGLDisplayEglGetDisplay);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, configAttributes, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
                if (iArr2[0] > 0) {
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    if (eGLConfig != null) {
                        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, sharedContext, new int[]{12440, EglBase.getOpenGlesVersionFromConfig(EglBase.CONFIG_PLAIN), 12344}, 0);
                        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                            this$0.d = eGLContextEglCreateContext;
                            this$0.e = eGLDisplayEglGetDisplay;
                            this$0.f = eGLConfig;
                            return;
                        }
                        throw new CallOpenGLContextGLException(EGL14.eglGetError(), "Failed to create EGL context");
                    }
                    throw new CallOpenGLContextException("Returned matching OpenGL context is null");
                }
                throw new CallOpenGLContextException("No valid OpenGL context present, can not continue");
            }
            throw new CallOpenGLContextGLException(EGL14.eglGetError(), "getEglConfig()");
        }
        throw new CallOpenGLContextGLException(EGL14.eglGetError(), "Unable to initialize EGL14");
    }

    public static final void a(CallOpenGLContext this$0, CountDownLatch openGlReleaseLock) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(openGlReleaseLock, "$openGlReleaseLock");
        try {
            this$0.a.log(this$0.j, "Starting release process");
            EGLContext eGLContext = this$0.d;
            if (eGLContext == null) {
                return;
            }
            this$0.a.log(this$0.j, "Not yet released, continue");
            EGLDisplay eGLDisplay = this$0.e;
            if (eGLDisplay != null) {
                GLES20.glUseProgram(0);
                try {
                    this$0.b.invoke(this$0);
                } catch (Throwable th) {
                    this$0.a.reportException(this$0.j, "Error on call dependent release callback", th);
                }
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                this$0.g = eGLSurface;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(eGLDisplay);
                this$0.d = null;
                this$0.e = null;
                this$0.f = null;
                this$0.a.log(this$0.j, "Quitting handler thread");
                this$0.c.quit();
                return;
            }
            throw new CallOpenGLContextNotInitialized();
        } finally {
            this$0.a.log(this$0.j, "Released, notify awaiting...");
            openGlReleaseLock.countDown();
        }
    }
}

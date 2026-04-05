package ru.ok.android.webrtc.animoji.render;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okcalls.e;
import okcalls.f;
import okcalls.h;
import okcalls.i;
import okcalls.j;
import org.webrtc.YuvConverter;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper;
import ru.ok.android.webrtc.animoji.render.api.AnimojiRenderInterface;
import ru.ok.android.webrtc.animoji.render.api.AnimojiSvgResource;
import ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallOpenGLDrawer;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiRenderWrapperImpl extends CallOpenGLDrawer implements AnimojiRenderWrapper {
    public final AnimojiRenderDispatch b;
    public final CallParticipant.ParticipantId c;
    public final RTCLog d;
    public final CallOpenGLRenderer e;
    public final String f;
    public final AnimojiStatHandle h;
    public YuvConverter j;
    public long k;
    public long l;
    public final f m;
    public final f n;
    public final AtomicReference o;
    public volatile Integer p;
    public final AtomicBoolean q;
    public final Runnable r;
    public final AtomicReference s;
    public final AtomicBoolean t;
    public final AtomicBoolean u;
    public final AtomicBoolean v;
    public final Matrix w;
    public boolean x;
    public final Runnable y;
    public final AnimojiRendererStatistics z;
    public static final Companion Companion = new Companion(null);
    public static final AtomicInteger A = new AtomicInteger(0);

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public AnimojiRenderWrapperImpl(AnimojiRenderDispatch animojiRenderDispatch, CallParticipant.ParticipantId key, RTCLog logger, CallOpenGLRenderer renderer, Function1 requestRenderInterface, String resourcePackPath, AnimojiSvgResource svgResource, AnimojiStatHandle statHandle) {
        Intrinsics.checkNotNullParameter(animojiRenderDispatch, "animojiRenderDispatch");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(requestRenderInterface, "requestRenderInterface");
        Intrinsics.checkNotNullParameter(resourcePackPath, "resourcePackPath");
        Intrinsics.checkNotNullParameter(svgResource, "svgResource");
        Intrinsics.checkNotNullParameter(statHandle, "statHandle");
        this.b = animojiRenderDispatch;
        this.c = key;
        this.d = logger;
        this.e = renderer;
        this.f = resourcePackPath;
        this.h = statHandle;
        this.m = new f();
        this.n = new f();
        this.o = new AtomicReference(null);
        this.q = new AtomicBoolean(false);
        this.s = new AtomicReference(null);
        this.t = new AtomicBoolean(false);
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.w = new Matrix();
        this.y = new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapperImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderWrapperImpl.b(this.f$0);
            }
        };
        String stringValue = key.toStringValue();
        Intrinsics.checkNotNullExpressionValue(stringValue, "toStringValue(...)");
        this.z = new AnimojiRendererStatistics(stringValue);
        this.r = new Runnable() { // from class: ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapperImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AnimojiRenderWrapperImpl.a(this.f$0);
            }
        };
        requestRenderInterface.invoke(new e(this));
    }

    public static final void a(AnimojiRenderWrapperImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a();
    }

    public static final /* synthetic */ AnimojiRenderInterface access$getRenderInterface$p(AnimojiRenderWrapperImpl animojiRenderWrapperImpl) {
        animojiRenderWrapperImpl.getClass();
        return null;
    }

    public static final void b(AnimojiRenderWrapperImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e.post$webrtc_android_sdk_release(new j(this$0));
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void notifyAnimojiChanged() {
        a(0L);
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void onBgColor(int i) {
        if (this.v.get()) {
            return;
        }
        this.p = Integer.valueOf(i);
        this.e.post$webrtc_android_sdk_release(new h(this, i));
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public void onInitialize$webrtc_android_sdk_release(CallOpenGLContext context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void onLandmarks(float[] landmarks) {
        Intrinsics.checkNotNullParameter(landmarks, "landmarks");
        if (landmarks.length == 0 || this.v.get()) {
            return;
        }
        this.o.set(landmarks);
        if (this.q.compareAndSet(false, true)) {
            this.e.post$webrtc_android_sdk_release(new i(this));
        } else {
            this.d.log("AnimojiRenderWrapper", "landmark contention");
        }
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public void onRelease$webrtc_android_sdk_release(CallOpenGLContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.v.compareAndSet(false, true)) {
            stopDrawing();
            Disposable disposable = (Disposable) this.s.getAndSet(null);
            if (disposable != null) {
                disposable.dispose();
            }
            YuvConverter yuvConverter = this.j;
            if (yuvConverter != null) {
                yuvConverter.release();
            }
            this.j = null;
            context.releaseSurface(getSurface$webrtc_android_sdk_release());
            setSurface$webrtc_android_sdk_release(null);
            throw null;
        }
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void onSetFrameSize(int i, int i2, AnimojiRenderWrapper.AntiAlias antiAlias) {
        Intrinsics.checkNotNullParameter(antiAlias, "antiAlias");
        int scale = (int) (antiAlias.getScale() * i);
        int scale2 = (int) (antiAlias.getScale() * i2);
        if (scale < 256 || scale2 < 256) {
            double dMin = 256.0d / ((double) Integer.min(scale, scale2));
            scale = (int) (((double) scale) * dMin);
            scale2 = (int) (((double) scale2) * dMin);
        }
        f fVar = this.m;
        synchronized (fVar) {
            fVar.a = scale;
            fVar.b = scale2;
        }
        this.h.onRenderResolutionChanged(this.c, scale2, scale);
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void release() {
        if (this.v.get()) {
            return;
        }
        this.e.releaseDrawer$webrtc_android_sdk_release(this);
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public void render$webrtc_android_sdk_release(CallOpenGLRenderer renderer, CallOpenGLContext context) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.v.get() && this.u.compareAndSet(false, true)) {
            EGLSurface surface$webrtc_android_sdk_release = getSurface$webrtc_android_sdk_release();
            if (surface$webrtc_android_sdk_release == null || surface$webrtc_android_sdk_release == EGL14.EGL_NO_SURFACE) {
                this.d.log("AnimojiRenderWrapper", this.c + ": No surface present while render requested. Did you call initialize()?");
                this.x = true;
                return;
            }
            this.d.log("AnimojiRenderWrapper", this.c + ": No render interface present while render requested. Did you call initialize()?");
            this.x = true;
        }
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void startDrawing() {
        if (this.v.get()) {
            this.d.log("AnimojiRenderWrapper", "Already released, ignore start drawing request");
        } else if (this.t.compareAndSet(false, true)) {
            this.e.render$webrtc_android_sdk_release(this);
        } else {
            this.d.log("AnimojiRenderWrapper", "Drawing is already started, ignore");
        }
    }

    @Override // ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapper
    public void stopDrawing() {
        if (this.t.compareAndSet(true, false)) {
            return;
        }
        this.d.log("AnimojiRenderWrapper", "Drawing is already stopped, ignore");
    }

    public String toString() {
        return "AnimojiRenderWrapper-" + this.c;
    }

    public final void a(boolean z) {
        this.u.set(false);
        if (z) {
            getStatistics$webrtc_android_sdk_release().frameDispatched(System.nanoTime() - this.l);
        }
        if (!this.t.get() || this.v.get()) {
            return;
        }
        this.e.renderLater$webrtc_android_sdk_release(this, Math.max(4L, 33 - (SystemClock.elapsedRealtime() - this.k)));
    }

    @Override // ru.ok.android.webrtc.opengl.CallOpenGLDrawer
    public AnimojiRendererStatistics getStatistics$webrtc_android_sdk_release() {
        return this.z;
    }

    public final void a() {
        if (this.v.get()) {
            return;
        }
        RTCLog rTCLog = this.d;
        CallParticipant.ParticipantId participantId = this.c;
        AnimojiRenderWrapper.Companion companion = AnimojiRenderWrapper.Companion;
        rTCLog.log("AnimojiRenderWrapper", "GLEffects is not ready for " + participantId + ", retrying in " + companion.getSvgRetryIntervalMs() + " ms");
        a(companion.getSvgRetryIntervalMs());
    }

    public final void a(long j) {
        Disposable disposable;
        if (this.v.get() || (disposable = (Disposable) this.s.getAndSet(Schedulers.io().scheduleDirect(this.r, j, TimeUnit.MILLISECONDS))) == null) {
            return;
        }
        disposable.dispose();
    }
}

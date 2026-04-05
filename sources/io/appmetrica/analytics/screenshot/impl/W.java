package io.appmetrica.analytics.screenshot.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class W {
    public final C0758e a;
    public final a0 b;
    public final C0769p c;

    public W(C0758e c0758e, a0 a0Var, C0769p c0769p) {
        this.a = c0758e;
        this.b = a0Var;
        this.c = c0769p;
    }

    public final C0758e a() {
        return this.a;
    }

    public final C0769p b() {
        return this.c;
    }

    public final a0 c() {
        return this.b;
    }

    public final String toString() {
        return "ScreenshotConfig(apiCaptorConfig=" + this.a + ", serviceCaptorConfig=" + this.b + ", contentObserverCaptorConfig=" + this.c + ')';
    }

    public W() {
        this(new C0758e(), new a0(), new C0769p());
    }
}

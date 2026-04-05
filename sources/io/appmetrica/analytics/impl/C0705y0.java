package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0705y0 implements Ta {
    public static volatile C0705y0 e = null;
    public static volatile boolean f = false;
    public static volatile boolean g;
    public final Context a;
    public final C0530r0 b;
    public final FutureTask c;
    public final Ba d;

    public C0705y0(Context context) {
        this.a = context;
        C0530r0 c0530r0C = C0128b4.l().c();
        this.b = c0530r0C;
        this.d = c0530r0C.a(context, C0128b4.l().g());
        this.c = new FutureTask(new Callable() { // from class: io.appmetrica.analytics.impl.y0$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.p();
            }
        });
    }

    public static C0705y0 a(Context context) {
        C0705y0 c0705y0 = e;
        if (c0705y0 == null) {
            synchronized (C0705y0.class) {
                try {
                    c0705y0 = e;
                    if (c0705y0 == null) {
                        c0705y0 = new C0705y0(context);
                        c0705y0.j();
                        C0128b4.l().c.a().execute(new RunnableC0680x0(c0705y0));
                        e = c0705y0;
                    }
                } finally {
                }
            }
        }
        return c0705y0;
    }

    public static void b(boolean z) {
        c().a(z, true);
    }

    public static void clearAppEnvironment() {
        c().clearAppEnvironment();
    }

    public static synchronized boolean k() {
        return f;
    }

    public static boolean l() {
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean m() {
        /*
            java.lang.Class<io.appmetrica.analytics.impl.y0> r0 = io.appmetrica.analytics.impl.C0705y0.class
            monitor-enter(r0)
            io.appmetrica.analytics.impl.y0 r1 = io.appmetrica.analytics.impl.C0705y0.e     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1d
            java.util.concurrent.FutureTask r2 = r1.c     // Catch: java.lang.Throwable -> L1b
            boolean r2 = r2.isDone()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L1d
            io.appmetrica.analytics.impl.Ca r1 = r1.f()     // Catch: java.lang.Throwable -> L1b
            io.appmetrica.analytics.impl.jc r1 = r1.i()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1d
            r1 = 1
            goto L1e
        L1b:
            r1 = move-exception
            goto L20
        L1d:
            r1 = 0
        L1e:
            monitor-exit(r0)
            return r1
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0705y0.m():boolean");
    }

    public static synchronized void n() {
        e = null;
        f = false;
        g = false;
    }

    public static void putAppEnvironmentValue(String str, String str2) {
        c().putAppEnvironmentValue(str, str2);
    }

    public static synchronized void q() {
        f = true;
    }

    public static void r() {
        g = true;
    }

    public static C0705y0 s() {
        return e;
    }

    public static void setDataSendingEnabled(boolean z) {
        c().setDataSendingEnabled(z);
    }

    public static void setUserProfileID(String str) {
        c().setUserProfileID(str);
    }

    public final void c(AppMetricaConfig appMetricaConfig) {
        this.d.a(appMetricaConfig, this);
    }

    public final void d(AppMetricaConfig appMetricaConfig) {
        f().b(appMetricaConfig);
        C0128b4.l().c.a().execute(new RunnableC0656w1(this.a));
    }

    public final String e() {
        return f().e();
    }

    public final Ca f() {
        try {
            return (Ca) this.c.get();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public final Map<String, String> g() {
        return f().g();
    }

    public final AdvIdentifiersResult h() {
        return f().h();
    }

    public final C0342jc i() {
        return f().i();
    }

    public final void j() {
        R3 r3 = C0128b4.l().c;
        Runnable runnable = new Runnable() { // from class: io.appmetrica.analytics.impl.y0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.o();
            }
        };
        r3.a.getClass();
        new InterruptionSafeThread(runnable, "IAA-INIT_CORE-" + ThreadFactoryC0743zd.a.incrementAndGet()).start();
    }

    public final void o() {
        C0128b4.l().r.a(this.a);
        new V3(this.a).a(this.a);
        C0128b4.l().a(this.a).a();
        this.c.run();
    }

    public final Ca p() {
        Ca ca;
        C0530r0 c0530r0 = this.b;
        Context context = this.a;
        Ba ba = this.d;
        synchronized (c0530r0) {
            try {
                if (c0530r0.d == null) {
                    if (c0530r0.a(context)) {
                        c0530r0.d = new E0();
                    } else {
                        c0530r0.d = new C0(context, ba);
                    }
                }
                ca = c0530r0.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ca;
    }

    public final void b(AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        f().a(appMetricaLibraryAdapterConfig);
        C0128b4.l().c.a().execute(new RunnableC0656w1(this.a));
    }

    public final Ra c(ReporterConfig reporterConfig) {
        return f().c(reporterConfig);
    }

    public static Hc c() {
        if (m()) {
            return e.f();
        }
        return C0128b4.l().b;
    }

    public final X9 d() {
        return f().d();
    }

    public final C0205e4 b() {
        return this.d.a();
    }

    public static void a(Location location) {
        c().a(location);
    }

    public static void a(boolean z) {
        c().a(z);
    }

    public static void a(String str, String str2) {
        c().a(str, str2);
    }

    public static void a(String str) {
        c().a(str);
    }

    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        f().a(deferredDeeplinkParametersListener);
    }

    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        f().a(deferredDeeplinkListener);
    }

    public final void a(ReporterConfig reporterConfig) {
        f().a(reporterConfig);
    }

    public final void a(StartupParamsCallback startupParamsCallback, List<String> list) {
        f().a(startupParamsCallback, list);
    }

    public static synchronized void a(C0705y0 c0705y0) {
        e = c0705y0;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final Sa a() {
        return f().a();
    }
}

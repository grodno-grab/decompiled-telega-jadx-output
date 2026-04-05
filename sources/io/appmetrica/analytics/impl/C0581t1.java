package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.internal.js.AppMetricaInitializerJsInterface;
import io.appmetrica.analytics.internal.js.AppMetricaJsInterface;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0581t1 {
    public final C0730z0 a;
    public final Ho b;
    public final C0474oi c;
    public final D7 d;
    public final C0300hl e;
    public final A2 f;
    public final C0276gn g;
    public final Wk h;

    public C0581t1(C0730z0 c0730z0, A2 a2, C0300hl c0300hl, Ho ho, C0276gn c0276gn, C0474oi c0474oi, D7 d7, Wk wk) {
        this.a = c0730z0;
        this.b = ho;
        this.c = c0474oi;
        this.d = d7;
        this.f = a2;
        this.g = c0276gn;
        this.e = c0300hl;
        this.h = wk;
    }

    public static IHandlerExecutor c() {
        return C0128b4.l().c.a();
    }

    public final void a(final Context context, final AppMetricaConfig appMetricaConfig) {
        A2 a2 = this.f;
        a2.f.a(context);
        a2.b.a(appMetricaConfig);
        C0276gn c0276gn = this.g;
        Context applicationContext = context.getApplicationContext();
        c0276gn.e.a(applicationContext);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(appMetricaConfig.apiKey);
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, Boolean.TRUE)).booleanValue()) {
            orCreatePublicLogger.info("Session auto tracking enabled", new Object[0]);
            c0276gn.d.a();
        } else {
            orCreatePublicLogger.info("Session auto tracking disabled", new Object[0]);
        }
        c0276gn.a.getClass();
        C0705y0 c0705y0A = C0705y0.a(applicationContext);
        c0705y0A.d.a(appMetricaConfig, c0705y0A);
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.t1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(context, appMetricaConfig);
            }
        });
        this.a.getClass();
        C0730z0.b();
    }

    public final String b() {
        this.a.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        if (c0705y0 == null) {
            return null;
        }
        return c0705y0.f().e();
    }

    public final C0342jc d() {
        this.a.getClass();
        return C0705y0.e.f().i();
    }

    public final void e() {
        d().a.a(this.h.a());
    }

    public final void f() {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new W0(this));
    }

    public final void c(Activity activity) {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0280h1(this, activity));
    }

    public final void b(Context context, AppMetricaConfig appMetricaConfig) {
        C0730z0 c0730z0 = this.a;
        Context applicationContext = context.getApplicationContext();
        c0730z0.getClass();
        C0705y0 c0705y0A = C0705y0.a(applicationContext);
        c0705y0A.f().b(this.d.a(appMetricaConfig));
        Context context2 = c0705y0A.a;
        ((C0739z9) C0128b4.l().c.a()).execute(new RunnableC0656w1(context2));
    }

    public final void d(String str) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new T0(this, str));
    }

    public C0581t1() {
        this(C0128b4.l().d(), new Ho());
    }

    public final void c(String str, String str2) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.r.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0457o1(this, str, str2));
    }

    public final void d(String str, String str2) {
        A2 a2 = this.f;
        a2.a.a(null);
        if (a2.n.a(str).a) {
            this.g.getClass();
            IHandlerExecutor iHandlerExecutorC = c();
            ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0177d1(this, str, str2));
        }
    }

    public C0581t1(C0730z0 c0730z0, Ho ho) {
        this(c0730z0, new A2(c0730z0), new C0300hl(c0730z0), ho, new C0276gn(c0730z0, ho), C0474oi.a(), C0128b4.l().j(), C0128b4.l().o());
    }

    public final void b(String str) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.r.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0432n1(this, str));
    }

    public final void c(boolean z) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new Q0(this, z));
    }

    public final void b(Activity activity) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.c.a(activity);
        this.g.getClass();
        Intent intentA = C0276gn.a(activity);
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new M0(this, intentA));
    }

    public final void c(String str) {
        if (this.e.a((Void) null).a && this.f.m.a(str).a) {
            this.g.getClass();
            IHandlerExecutor iHandlerExecutorC = c();
            ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0202e1(this, str));
        }
    }

    public final void a(Activity activity) {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0407m1(this, activity));
    }

    public final void b(boolean z) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new S0(this, z));
    }

    public final void b(String str, String str2) {
        this.f.k.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0125b1(this, str, str2));
    }

    public final void a(Application application) {
        this.f.e.a(application);
        this.g.c.a(application);
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.t1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        });
    }

    public final void b(final Object... objArr) {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.t1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C0581t1.a(objArr);
            }
        });
    }

    public final void a(String str, Map<String, Object> map) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.r.a(str);
        this.g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0482p1(this, str, listFromMap));
    }

    public final void b(Context context) {
        this.f.f.a(context);
        this.g.e.a(context);
        this.a.getClass();
        C0705y0.a(context);
    }

    public final void a(String str, Throwable th) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.s.a(str);
        this.g.getClass();
        if (th == null) {
            th = new N1();
            th.fillInStackTrace();
        }
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0507q1(this, str, th));
    }

    public final void a(String str, String str2, Throwable th) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.t.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0531r1(this, str, str2, th));
    }

    public final void a(Throwable th) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.u.a(th);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0556s1(this, th));
    }

    public final void a(String str) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.i.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new N0(this, str));
    }

    public final void a(Intent intent) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.d.a(intent);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new O0(this, intent));
    }

    public final void a(Location location) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new P0(this, location));
    }

    public final void a(boolean z) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new R0(this, z));
    }

    public final void a(UserProfile userProfile) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.v.a(userProfile);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new U0(this, userProfile));
    }

    public final void a(Revenue revenue) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.w.a(revenue);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new V0(this, revenue));
    }

    public final void a(AdRevenue adRevenue) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.x.a(adRevenue);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new X0(this, adRevenue));
    }

    public final void a(ECommerceEvent eCommerceEvent) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.y.a(eCommerceEvent);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new Y0(this, eCommerceEvent));
    }

    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.g.a(deferredDeeplinkParametersListener);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new Z0(this, deferredDeeplinkParametersListener));
    }

    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.g.a(deferredDeeplinkListener);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0099a1(this, deferredDeeplinkListener));
    }

    public final Ra a(Context context, String str) {
        A2 a2 = this.f;
        a2.f.a(context);
        a2.j.a(str);
        C0276gn c0276gn = this.g;
        c0276gn.e.a(context.getApplicationContext());
        return this.c.a(context.getApplicationContext(), str);
    }

    public final void a(Context context, ReporterConfig reporterConfig) {
        A2 a2 = this.f;
        a2.f.a(context);
        a2.h.a(reporterConfig);
        C0276gn c0276gn = this.g;
        c0276gn.e.a(context.getApplicationContext());
        C0474oi c0474oi = this.c;
        Context applicationContext = context.getApplicationContext();
        if (((C0271gi) c0474oi.a.get(reporterConfig.apiKey)) == null) {
            synchronized (c0474oi.a) {
                try {
                    if (((C0271gi) c0474oi.a.get(reporterConfig.apiKey)) == null) {
                        String str = reporterConfig.apiKey;
                        IHandlerExecutor iHandlerExecutorA = C0128b4.l().c.a();
                        c0474oi.b.getClass();
                        if (C0705y0.e == null) {
                            ((C0739z9) iHandlerExecutorA).b.post(new RunnableC0424mi(c0474oi, applicationContext));
                        }
                        C0271gi c0271gi = new C0271gi(applicationContext.getApplicationContext(), str, new C0730z0());
                        c0474oi.a.put(str, c0271gi);
                        c0271gi.a(reporterConfig);
                    }
                } finally {
                }
            }
        }
    }

    public final void a(WebView webView) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.l.a(webView);
        Ho ho = this.g.b;
        ho.getClass();
        try {
            if (webView.getSettings().getJavaScriptEnabled()) {
                webView.addJavascriptInterface(new AppMetricaJsInterface(this), "AppMetrica");
                webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(this), "AppMetricaInitializer");
                Eo eo = new Eo();
                synchronized (ho) {
                    try {
                        PublicLogger publicLogger = ho.b;
                        if (publicLogger == null) {
                            ho.a.add(eo);
                        } else {
                            eo.consume(publicLogger);
                        }
                    } finally {
                    }
                }
            } else {
                ho.a(new Fo());
            }
        } catch (Throwable th) {
            ho.a(new Go(th));
        }
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0151c1(this));
    }

    public final IdentifiersResult a(Context context) {
        this.f.f.a(context);
        C0276gn c0276gn = this.g;
        Context applicationContext = context.getApplicationContext();
        c0276gn.e.a(applicationContext);
        c0276gn.f.a(applicationContext);
        return C0128b4.l().a(context.getApplicationContext()).a();
    }

    public final void a(String str, String str2) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0228f1(this, str, str2));
    }

    public final void a() {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0254g1(this));
    }

    public final void a(Context context, StartupParamsCallback startupParamsCallback, List<String> list) {
        A2 a2 = this.f;
        a2.f.a(context);
        a2.o.a(startupParamsCallback);
        C0276gn c0276gn = this.g;
        c0276gn.e.a(context.getApplicationContext());
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0306i1(this, context, startupParamsCallback, list));
    }

    public final void a(AnrListener anrListener) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.p.a(anrListener);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0331j1(this, anrListener));
    }

    public final void a(ExternalAttribution externalAttribution) {
        A2 a2 = this.f;
        a2.a.a(null);
        a2.q.a(externalAttribution);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0357k1(this, externalAttribution));
    }

    public static /* synthetic */ void a(Object[] objArr) {
        ModuleAdRevenueProcessor moduleAdRevenueProcessorB = C0128b4.l().m().b();
        if (moduleAdRevenueProcessorB != null) {
            moduleAdRevenueProcessorB.process(objArr);
        }
    }

    public final void a(Map<Thread, StackTraceElement[]> map) {
        this.f.z.a(map);
        this.g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor iHandlerExecutorC = c();
        ((C0739z9) iHandlerExecutorC).b.post(new RunnableC0382l1(this, listFromMap));
    }

    public static Ia a(C0581t1 c0581t1) {
        return c0581t1.d().a;
    }
}

package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: loaded from: classes4.dex */
public final class Wk {
    public final C0455o a;
    public final C0411m5 b;
    public final ActivityLifecycleListener c;
    public final ActivityLifecycleListener d;
    public final C0505q e;
    public final C0405m f;
    public boolean g;

    public Wk(C0455o c0455o, C0405m c0405m) {
        this(c0455o, c0405m, new C0411m5(), new C0505q());
    }

    public final void a(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            C0411m5 c0411m5 = this.b;
            InterfaceC0112ae interfaceC0112ae = new InterfaceC0112ae() { // from class: io.appmetrica.analytics.impl.Wk$$ExternalSyntheticLambda2
                @Override // io.appmetrica.analytics.impl.InterfaceC0112ae
                public final void consume(Object obj) {
                    this.f$0.a(activity, (C0291hc) obj);
                }
            };
            c0411m5.getClass();
            C0128b4.l().c.a().execute(new RunnableC0386l5(c0411m5, interfaceC0112ae));
        }
    }

    public final void b(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            C0411m5 c0411m5 = this.b;
            InterfaceC0112ae interfaceC0112ae = new InterfaceC0112ae() { // from class: io.appmetrica.analytics.impl.Wk$$ExternalSyntheticLambda3
                @Override // io.appmetrica.analytics.impl.InterfaceC0112ae
                public final void consume(Object obj) {
                    this.f$0.b(activity, (C0291hc) obj);
                }
            };
            c0411m5.getClass();
            C0128b4.l().c.a().execute(new RunnableC0386l5(c0411m5, interfaceC0112ae));
        }
    }

    public Wk(C0455o c0455o, C0405m c0405m, C0411m5 c0411m5, C0505q c0505q) {
        this.g = false;
        this.a = c0455o;
        this.f = c0405m;
        this.b = c0411m5;
        this.e = c0505q;
        this.c = new ActivityLifecycleListener() { // from class: io.appmetrica.analytics.impl.Wk$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                this.f$0.a(activity, activityEvent);
            }
        };
        this.d = new ActivityLifecycleListener() { // from class: io.appmetrica.analytics.impl.Wk$$ExternalSyntheticLambda1
            @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                this.f$0.b(activity, activityEvent);
            }
        };
    }

    public final void b(Activity activity, C0291hc c0291hc) {
        if (this.g && this.e.a(activity, EnumC0480p.PAUSED)) {
            c0291hc.b(activity);
        }
    }

    public final void a(Activity activity, C0291hc c0291hc) {
        if (this.g && this.e.a(activity, EnumC0480p.RESUMED)) {
            c0291hc.a(activity);
        }
    }

    public final synchronized EnumC0430n a() {
        try {
            if (!this.g) {
                this.a.registerListener(this.c, ActivityEvent.RESUMED);
                this.a.registerListener(this.d, ActivityEvent.PAUSED);
                this.g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a.b;
    }
}

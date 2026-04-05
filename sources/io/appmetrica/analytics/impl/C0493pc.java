package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0493pc extends X4 implements Ma, La {
    public final C0397lg w;
    public final C0497pg x;
    public final E6 y;

    public C0493pc(Context context, C0249fm c0249fm, Q4 q4, C0460o4 c0460o4, C0397lg c0397lg, E6 e6, V4 v4) {
        this(context, q4, c0460o4, new C0356k0(), new TimePassedChecker(), new C0542rc(context, q4, c0460o4, v4, c0249fm, new C0368kc(e6), C0441na.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0441na.k().w(), C0441na.k().l(), new C0213ec()), c0397lg, e6);
    }

    @Override // io.appmetrica.analytics.impl.X4
    public final void C() {
        this.w.a(this.x);
    }

    public final boolean D() {
        boolean zOptBoolean;
        xo xoVar = this.t;
        synchronized (xoVar) {
            zOptBoolean = xoVar.a.a().optBoolean("referrer_handled", false);
        }
        return zOptBoolean;
    }

    @Override // io.appmetrica.analytics.impl.X4, io.appmetrica.analytics.impl.Pa, io.appmetrica.analytics.impl.Ea
    public final synchronized void a(C0460o4 c0460o4) {
        super.a(c0460o4);
        this.y.a(c0460o4.i);
    }

    @Override // io.appmetrica.analytics.impl.X4, io.appmetrica.analytics.impl.Ea
    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.MAIN;
    }

    @Override // io.appmetrica.analytics.impl.La
    public final void a() {
        xo xoVar = this.t;
        synchronized (xoVar) {
            yo yoVar = xoVar.a;
            yoVar.a(yoVar.a().put("referrer_handled", true));
        }
    }

    public C0493pc(Context context, Q4 q4, C0460o4 c0460o4, C0356k0 c0356k0, TimePassedChecker timePassedChecker, C0542rc c0542rc, C0397lg c0397lg, E6 e6) {
        super(context, q4, c0356k0, timePassedChecker, c0542rc, c0460o4);
        this.w = c0397lg;
        X8 x8K = k();
        x8K.a(EnumC0135bb.EVENT_TYPE_REGULAR, new Hg(x8K.b()));
        this.x = c0542rc.a(this);
        this.y = e6;
        C0441na.k().x().onMainReporterCreated(new C0650vk(this, c0460o4));
    }
}

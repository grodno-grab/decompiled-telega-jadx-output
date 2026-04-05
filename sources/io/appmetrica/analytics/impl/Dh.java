package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* JADX INFO: loaded from: classes4.dex */
public final class Dh extends X4 {
    public final String w;
    public final E6 x;

    public Dh(Context context, Q4 q4, C0460o4 c0460o4, E6 e6, C0249fm c0249fm, V4 v4, InterfaceC0564s9 interfaceC0564s9) {
        this(context, q4, new C0356k0(), new TimePassedChecker(), new C0155c5(context, q4, c0460o4, v4, c0249fm, new C0722yh(e6), C0441na.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0441na.k().l(), interfaceC0564s9), e6, c0460o4);
    }

    @Override // io.appmetrica.analytics.impl.X4, io.appmetrica.analytics.impl.Pa, io.appmetrica.analytics.impl.Ea
    public final synchronized void a(C0460o4 c0460o4) {
        super.a(c0460o4);
        this.x.a(this.w, c0460o4.i);
    }

    public Dh(Context context, Q4 q4, C0356k0 c0356k0, TimePassedChecker timePassedChecker, C0155c5 c0155c5, E6 e6, C0460o4 c0460o4) {
        super(context, q4, c0356k0, timePassedChecker, c0155c5, c0460o4);
        this.w = q4.b();
        this.x = e6;
    }
}

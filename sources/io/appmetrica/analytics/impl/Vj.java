package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: loaded from: classes4.dex */
public final class Vj extends X4 {
    public Vj(Context context, C0249fm c0249fm, Q4 q4, C0460o4 c0460o4, InterfaceC0296hh interfaceC0296hh, V4 v4, P4 p4) {
        this(context, q4, new C0356k0(), new TimePassedChecker(), new C0155c5(context, q4, c0460o4, v4, c0249fm, interfaceC0296hh, C0441na.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0441na.k().l(), p4), c0460o4);
    }

    @Override // io.appmetrica.analytics.impl.X4, io.appmetrica.analytics.impl.Ea
    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.SELF_SDK;
    }

    public Vj(Context context, Q4 q4, C0356k0 c0356k0, TimePassedChecker timePassedChecker, C0155c5 c0155c5, C0460o4 c0460o4) {
        super(context, q4, c0356k0, timePassedChecker, c0155c5, c0460o4);
    }
}

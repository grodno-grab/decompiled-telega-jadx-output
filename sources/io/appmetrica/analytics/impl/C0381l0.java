package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0381l0 {
    public final List a;
    public final boolean b;

    public C0381l0(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final String toString() {
        return "AppMetricaConfigExtension(autoCollectedDataSubscribers=" + this.a + ", needClearEnvironment=" + this.b + ')';
    }
}

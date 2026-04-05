package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0201e0 implements Cn {
    public final /* synthetic */ C0227f0 a;

    public C0201e0(C0227f0 c0227f0) {
        this.a = c0227f0;
    }

    @Override // io.appmetrica.analytics.impl.Cn
    public final Thread a() {
        return this.a.b;
    }

    @Override // io.appmetrica.analytics.impl.Cn
    public final StackTraceElement[] b() {
        C0227f0 c0227f0 = this.a;
        return (StackTraceElement[]) c0227f0.a.get(c0227f0.b);
    }

    @Override // io.appmetrica.analytics.impl.Cn
    public final Map<Thread, StackTraceElement[]> c() {
        return this.a.a;
    }
}

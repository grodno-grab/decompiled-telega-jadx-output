package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0343jd extends SafeRunnable {
    public final /* synthetic */ C0444nd a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public C0343jd(C0444nd c0444nd, int i, String str) {
        this.a = c0444nd;
        this.b = i;
        this.c = str;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0444nd.a(this.a).a(new F9(this.b, this.c));
    }
}

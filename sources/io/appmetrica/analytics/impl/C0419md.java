package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0419md extends SafeRunnable {
    public final /* synthetic */ String a;

    public C0419md(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0730z0 c0730z0 = C0128b4.l().p;
        String str = this.a;
        c0730z0.getClass();
        C0705y0.c().a(str);
    }
}

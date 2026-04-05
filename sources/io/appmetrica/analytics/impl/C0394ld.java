package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0394ld extends SafeRunnable {
    public final /* synthetic */ C0444nd a;
    public final /* synthetic */ String b;
    public final /* synthetic */ byte[] c;

    public C0394ld(C0444nd c0444nd, String str, byte[] bArr) {
        this.a = c0444nd;
        this.b = str;
        this.c = bArr;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0444nd.a(this.a).setSessionExtra(this.b, this.c);
    }
}

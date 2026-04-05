package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0549rj implements Qa {
    public final /* synthetic */ Throwable a;

    public C0549rj(Throwable th) {
        this.a = th;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportUnhandledException(this.a);
    }
}

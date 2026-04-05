package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0500pj implements Qa {
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;

    public C0500pj(String str, Throwable th) {
        this.a = str;
        this.b = th;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportError(this.a, this.b);
    }
}

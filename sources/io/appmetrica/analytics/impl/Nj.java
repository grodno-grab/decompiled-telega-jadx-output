package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Nj implements Qa {
    public final /* synthetic */ String a;

    public Nj(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportEvent(this.a);
    }
}

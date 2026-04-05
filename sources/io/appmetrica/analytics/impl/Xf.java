package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Xf implements InterfaceC0571sg {
    public final /* synthetic */ C0217eg a;

    public Xf(C0217eg c0217eg) {
        this.a = c0217eg;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0571sg
    public final void a(C0447ng c0447ng) {
        C0217eg c0217eg = this.a;
        C0217eg.a(c0217eg, c0447ng, (Wf) c0217eg.d.getValue());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0571sg
    public final void a(Throwable th) {
        C0217eg c0217eg = this.a;
        C0217eg.a(c0217eg, null, (Wf) c0217eg.d.getValue());
    }
}

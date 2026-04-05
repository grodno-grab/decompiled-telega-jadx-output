package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0188dc implements InterfaceC0539r9 {
    public final C0361k5 a;

    public C0188dc(InterfaceC0639v9 interfaceC0639v9, L6 l6, Qg qg, C0460o4 c0460o4, Q4 q4, We we) {
        C0162cc c0162cc = new C0162cc(l6, qg, this, c0460o4, we);
        this.a = new C0361k5(interfaceC0639v9, c0162cc.a(), c0162cc.b(), q4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0539r9
    public final InterfaceC0515q9 a() {
        return this.a;
    }

    public final C0361k5 b() {
        return this.a;
    }
}

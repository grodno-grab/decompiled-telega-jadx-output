package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class Ke implements InterfaceC0617uc, ActivationBarrierCallback {
    public final InterfaceC0539r9 a;
    public final C0592tc b;
    public final C0592tc c;

    public Ke(InterfaceC0539r9 interfaceC0539r9, Qg qg, C0460o4 c0460o4, We we) {
        this.a = interfaceC0539r9;
        C0592tc c0592tc = new C0592tc(qg, c0460o4, we);
        this.b = c0592tc;
        this.c = c0592tc;
        if (c0592tc.b()) {
            return;
        }
        C0441na.k().a().subscribe(TimeUnit.SECONDS.toMillis(I7.a.longValue()), C0441na.k().w().d(), this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0617uc
    public final F8 a() {
        return this.c;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        this.b.a();
        ((C0361k5) this.a.a()).e();
    }
}

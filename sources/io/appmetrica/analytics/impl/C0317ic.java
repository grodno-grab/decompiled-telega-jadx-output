package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0317ic {
    public int a = 5;
    public final C0200e b;

    public C0317ic(InterfaceC0253g0 interfaceC0253g0) {
        this.b = new C0200e(new Db(interfaceC0253g0));
    }

    public static final void b(AnrListener anrListener) {
        anrListener.onAppNotResponding();
    }

    public final void a(final AnrListener anrListener) {
        C0200e c0200e = this.b;
        c0200e.a.add(new InterfaceC0149c() { // from class: io.appmetrica.analytics.impl.ic$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.impl.InterfaceC0149c
            public final void onAppNotResponding() {
                C0317ic.b(anrListener);
            }
        });
    }
}

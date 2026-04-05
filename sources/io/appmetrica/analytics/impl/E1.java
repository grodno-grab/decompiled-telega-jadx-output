package io.appmetrica.analytics.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class E1 implements InterfaceC0196dk {
    public static final D1 b = new D1();
    public static final int c = 1;
    public final InterfaceC0555s0 a;

    public E1(InterfaceC0555s0 interfaceC0555s0) {
        this.a = interfaceC0555s0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0196dk
    public final void reportData(int i, Bundle bundle) {
        ((B1) this.a).a(bundle);
    }
}

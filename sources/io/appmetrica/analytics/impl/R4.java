package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class R4 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public final void a(InterfaceC0231f4 interfaceC0231f4) {
        this.a.add(interfaceC0231f4);
    }

    public final void b(InterfaceC0231f4 interfaceC0231f4) {
        this.a.remove(interfaceC0231f4);
    }

    public final List<InterfaceC0231f4> a() {
        return this.a;
    }
}

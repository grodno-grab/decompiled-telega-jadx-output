package io.appmetrica.analytics.screenshot.impl;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class V {
    public final List a;

    public V(InterfaceC0762i interfaceC0762i) {
        this.a = interfaceC0762i.a();
    }

    public final void a(C0765l c0765l) {
        for (T t : this.a) {
            C0766m c0766m = null;
            if (c0765l != null) {
                C0765l c0765l2 = c0765l.a ? c0765l : null;
                if (c0765l2 != null) {
                    c0766m = c0765l2.b;
                }
            }
            t.a(c0766m);
        }
    }
}

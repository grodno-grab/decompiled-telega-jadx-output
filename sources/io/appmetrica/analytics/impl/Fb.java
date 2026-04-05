package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class Fb {
    public final O2 a;
    public final C0255g2 b;
    public final ArrayList c;

    public Fb(O2 o2, C0255g2 c0255g2) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = o2;
        arrayList.add(o2);
        this.b = c0255g2;
        arrayList.add(c0255g2);
    }

    public final synchronized void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((InterfaceC0401lk) it.next()).onCreate();
        }
    }

    public final synchronized void a(C0416ma c0416ma) {
        this.c.add(c0416ma);
    }
}

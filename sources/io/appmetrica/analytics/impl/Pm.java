package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class Pm {
    public final HashMap a;

    public Pm() {
        HashMap map = new HashMap();
        this.a = map;
        Jm jm = new Jm();
        Km km = new Km();
        Lm lm = new Lm();
        Mm mm = new Mm();
        map.put(C0352jm.class, jm);
        map.put(T1.class, km);
        map.put(C0191df.class, lm);
        map.put(C0558s3.class, mm);
    }

    public static Qm a(Class cls) {
        return (Qm) Om.a.a.get(cls);
    }
}

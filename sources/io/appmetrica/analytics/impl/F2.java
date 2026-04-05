package io.appmetrica.analytics.impl;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class F2 {
    public final Ff a;
    public final Ea b;

    public F2(Ff ff, Ea ea) {
        this.a = ff;
        this.b = ea;
    }

    public final boolean a(P5 p5, E2 e2) {
        Iterator it = ((V8) this.a.a(p5.d)).a.iterator();
        while (it.hasNext()) {
            if (e2.a(it.next(), p5)) {
                return true;
            }
        }
        return false;
    }

    public final Ff b() {
        return this.a;
    }

    public final Ea a() {
        return this.b;
    }
}

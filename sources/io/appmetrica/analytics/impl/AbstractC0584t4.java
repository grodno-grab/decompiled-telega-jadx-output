package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0584t4 extends Ad {
    public final Object f;

    public AbstractC0584t4(int i, String str, Object obj, so soVar, J2 j2) {
        super(i, str, soVar, j2);
        this.f = obj;
    }

    @Override // io.appmetrica.analytics.impl.Ad, io.appmetrica.analytics.impl.InterfaceC0225eo
    public final void a(Cdo cdo) {
        if (f()) {
            J2 j2 = this.d;
            int i = this.b;
            C0251fo c0251foA = j2.a(cdo, (C0251fo) ((HashMap) cdo.a.get(i)).get(this.a), this);
            if (c0251foA != null) {
                a(c0251foA);
            }
        }
    }

    public abstract void a(C0251fo c0251fo);

    public final Object g() {
        return this.f;
    }
}

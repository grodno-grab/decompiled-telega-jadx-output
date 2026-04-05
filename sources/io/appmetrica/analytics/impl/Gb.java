package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class Gb implements InterfaceC0332j2 {
    public final C0410m4 a;

    public Gb(C0410m4 c0410m4) {
        this.a = c0410m4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0332j2
    public final C0251fo a(Cdo cdo, C0251fo c0251fo) {
        int i = cdo.b;
        int i2 = this.a.a;
        if (i == i2) {
            if (((C0251fo) ((HashMap) cdo.a.get(c0251fo.b)).get(new String(c0251fo.a))) != null) {
                ((HashMap) cdo.a.get(c0251fo.b)).put(new String(c0251fo.a), c0251fo);
            }
        } else if (i < i2) {
            ((HashMap) cdo.a.get(c0251fo.b)).put(new String(c0251fo.a), c0251fo);
            cdo.b++;
        }
        return c0251fo;
    }
}

package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class C4 extends Ff {
    public final B4 a;

    public C4(C0684x4 c0684x4) {
        this.a = new B4(c0684x4);
    }

    @Override // io.appmetrica.analytics.impl.Ff
    public final W8 a(int i) {
        ArrayList arrayList = new ArrayList();
        int iOrdinal = EnumC0135bb.a(i).ordinal();
        if (iOrdinal == 12) {
            arrayList.add(this.a.a);
        } else if (iOrdinal == 14) {
            arrayList.add(this.a.b);
        } else if (iOrdinal == 34) {
            arrayList.add(this.a.c);
        }
        return new V8(arrayList);
    }
}

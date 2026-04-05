package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0516qa extends C2 {
    public final InterfaceC0590ta b;

    public C0516qa(int i) {
        this(i, null);
    }

    public int b(Object obj) {
        return 0;
    }

    public C0516qa(int i, InterfaceC0590ta interfaceC0590ta) {
        super(i);
        this.b = interfaceC0590ta;
    }

    @Override // io.appmetrica.analytics.impl.C2, io.appmetrica.analytics.impl.InterfaceC0590ta
    public final Mn a(List<Object> list) {
        int iB;
        int i = 0;
        if (list == null || (list.size() <= this.a && this.b == null)) {
            iB = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iB = 0;
            int i2 = 0;
            for (Object obj : list) {
                if (i2 < this.a) {
                    InterfaceC0590ta interfaceC0590ta = this.b;
                    if (interfaceC0590ta != null) {
                        Mn mnA = interfaceC0590ta.a(obj);
                        Object obj2 = mnA.a;
                        iB += mnA.b.getBytesTruncated();
                        lo.a(obj, mnA.a);
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i++;
                    iB += b(obj);
                }
                i2++;
            }
            list = arrayList;
        }
        return new Mn(list, new C0435n4(i, iB));
    }

    public final InterfaceC0590ta b() {
        return this.b;
    }
}

package io.appmetrica.analytics.impl;

import java.util.LinkedList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0390l9 extends Ff {
    public final C0423mh a;
    public final C0473oh b;
    public final C0115ah c;

    public C0390l9(X4 x4) {
        this.a = new C0423mh(x4);
        this.b = new C0473oh(x4);
        this.c = new C0115ah(x4);
    }

    @Override // io.appmetrica.analytics.impl.Ff
    public final W8 a(int i) {
        LinkedList linkedList = new LinkedList();
        int iOrdinal = EnumC0135bb.a(i).ordinal();
        if (iOrdinal == 1) {
            linkedList.add(this.a);
        } else if (iOrdinal == 3) {
            linkedList.add(this.c);
        } else if (iOrdinal == 27) {
            linkedList.add(this.b);
            linkedList.add(this.a);
        }
        return new V8(linkedList);
    }
}

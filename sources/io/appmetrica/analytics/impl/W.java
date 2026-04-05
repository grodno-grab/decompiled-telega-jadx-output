package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class W implements ProtobufConverter {
    public final C0703xn a;

    public W(C0703xn c0703xn) {
        this.a = c0703xn;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final R5 fromModel(V v) {
        R5 r5 = new R5();
        C0678wn c0678wn = v.a;
        if (c0678wn != null) {
            r5.a = this.a.fromModel(c0678wn);
        }
        r5.b = new C0104a6[v.b.size()];
        Iterator it = v.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            r5.b[i] = this.a.fromModel((C0678wn) it.next());
            i++;
        }
        String str = v.c;
        if (str != null) {
            r5.c = str;
        }
        return r5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final V a(R5 r5) {
        throw new UnsupportedOperationException();
    }
}

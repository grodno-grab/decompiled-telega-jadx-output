package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class P8 implements ProtobufConverter {
    public static C0614u9 a(O8 o8) {
        C0614u9 c0614u9 = new C0614u9();
        c0614u9.d = new int[o8.b.size()];
        Iterator it = o8.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            c0614u9.d[i] = ((Integer) it.next()).intValue();
            i++;
        }
        c0614u9.c = o8.d;
        c0614u9.b = o8.c;
        c0614u9.a = o8.a;
        return c0614u9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return a((O8) obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C0614u9 c0614u9 = (C0614u9) obj;
        return new O8(c0614u9.a, c0614u9.b, c0614u9.c, CollectionUtils.hashSetFromIntArray(c0614u9.d));
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0703xn implements ProtobufConverter {
    public final Bl a;

    public C0703xn() {
        this(new Bl());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0104a6 fromModel(C0678wn c0678wn) {
        C0104a6 c0104a6 = new C0104a6();
        Integer num = c0678wn.e;
        c0104a6.e = num == null ? -1 : num.intValue();
        c0104a6.d = c0678wn.d;
        c0104a6.b = c0678wn.b;
        c0104a6.a = c0678wn.a;
        c0104a6.c = c0678wn.c;
        Bl bl = this.a;
        List list = c0678wn.f;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Dl((StackTraceElement) it.next()));
        }
        c0104a6.f = bl.fromModel(arrayList);
        return c0104a6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0703xn(Bl bl) {
        this.a = bl;
    }

    public final C0678wn a(C0104a6 c0104a6) {
        throw new UnsupportedOperationException();
    }
}

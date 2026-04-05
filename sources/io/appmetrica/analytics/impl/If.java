package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class If implements Converter {
    public final C0540ra a;

    public If() {
        this(new C0540ra(20, 100));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(List<String> list) {
        Mn mnA = this.a.a((List<Object>) list);
        List list2 = (List) mnA.a;
        C0464o8[] c0464o8Arr = new C0464o8[0];
        if (list2 != null) {
            c0464o8Arr = new C0464o8[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                C0464o8 c0464o8 = new C0464o8();
                c0464o8Arr[i] = c0464o8;
                c0464o8.a = StringUtils.getUTF8Bytes((String) list2.get(i));
            }
        }
        mnA.b.getBytesTruncated();
        return new Di(c0464o8Arr, mnA.b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public If(C0540ra c0540ra) {
        this.a = c0540ra;
    }

    public final List<String> a(Di di) {
        throw new UnsupportedOperationException();
    }
}

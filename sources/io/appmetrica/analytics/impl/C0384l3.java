package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0384l3 implements Converter {
    public final C0540ra a;

    public C0384l3() {
        this(new C0540ra(20, 100));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(List<String> list) {
        Mn mnA = this.a.a((List<Object>) list);
        C0235f8 c0235f8 = new C0235f8();
        c0235f8.a = StringUtils.getUTF8Bytes((List<String>) mnA.a);
        InterfaceC0127b3 interfaceC0127b3 = mnA.b;
        int i = ((C0435n4) interfaceC0127b3).a;
        return new Di(c0235f8, interfaceC0127b3);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0384l3(C0540ra c0540ra) {
        this.a = c0540ra;
    }

    public final List<String> a(Di di) {
        throw new UnsupportedOperationException();
    }
}

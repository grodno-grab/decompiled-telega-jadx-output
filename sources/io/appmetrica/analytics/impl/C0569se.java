package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0569se implements Converter {
    public final C0640va a;

    public C0569se() {
        this(new C0640va(20480, 100, 1000));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(Map<String, String> map) {
        Mn mnA = this.a.a(map);
        C0389l8 c0389l8 = new C0389l8();
        c0389l8.b = ((C0435n4) mnA.b).b;
        Map map2 = (Map) mnA.a;
        if (map2 != null) {
            c0389l8.a = new C0364k8[map2.size()];
            int i = 0;
            for (Map.Entry entry : map2.entrySet()) {
                c0389l8.a[i] = new C0364k8();
                c0389l8.a[i].a = StringUtils.getUTF8Bytes((String) entry.getKey());
                c0389l8.a[i].b = StringUtils.getUTF8Bytes((String) entry.getValue());
                i++;
            }
        }
        InterfaceC0127b3 interfaceC0127b3 = mnA.b;
        int i2 = ((C0435n4) interfaceC0127b3).a;
        return new Di(c0389l8, interfaceC0127b3);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0569se(C0640va c0640va) {
        this.a = c0640va;
    }

    public final Map<String, String> a(Di di) {
        throw new UnsupportedOperationException();
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Yi implements Converter {
    public final C0569se a;
    public final C0384l3 b;
    public final C0565sa c;
    public final C0565sa d;

    public Yi() {
        this(new C0569se(), new C0384l3(), new C0565sa(100), new C0565sa(1000));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(C0169cj c0169cj) {
        Di diFromModel;
        C0514q8 c0514q8 = new C0514q8();
        Mn mnA = this.c.a(c0169cj.a);
        c0514q8.a = StringUtils.getUTF8Bytes((String) mnA.a);
        List<String> list = c0169cj.b;
        Di diA = null;
        if (list != null) {
            diFromModel = this.b.fromModel(list);
            c0514q8.b = (C0235f8) diFromModel.a;
        } else {
            diFromModel = null;
        }
        Mn mnA2 = this.d.a(c0169cj.c);
        c0514q8.c = StringUtils.getUTF8Bytes((String) mnA2.a);
        Map<String, String> map = c0169cj.d;
        if (map != null) {
            diA = this.a.fromModel(map);
            c0514q8.d = (C0389l8) diA.a;
        }
        return new Di(c0514q8, new C0101a3(C0101a3.b(mnA, diFromModel, mnA2, diA)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Yi(C0569se c0569se, C0384l3 c0384l3, C0565sa c0565sa, C0565sa c0565sa2) {
        this.a = c0569se;
        this.b = c0384l3;
        this.c = c0565sa;
        this.d = c0565sa2;
    }

    public final C0169cj a(Di di) {
        throw new UnsupportedOperationException();
    }
}

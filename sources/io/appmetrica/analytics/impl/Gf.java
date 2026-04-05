package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Gf implements Converter {
    public final C0569se a;
    public final C0695xf b;
    public final C0384l3 c;
    public final If d;
    public final C0565sa e;
    public final C0565sa f;

    public Gf() {
        this(new C0569se(), new C0695xf(), new C0384l3(), new If(), new C0565sa(100), new C0565sa(1000));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(Hf hf) {
        Di diFromModel;
        Di diFromModel2;
        Di diA;
        Di diA2;
        C0439n8 c0439n8 = new C0439n8();
        Mn mnA = this.e.a(hf.a);
        c0439n8.a = StringUtils.getUTF8Bytes((String) mnA.a);
        Mn mnA2 = this.f.a(hf.b);
        c0439n8.b = StringUtils.getUTF8Bytes((String) mnA2.a);
        List<String> list = hf.c;
        Di diFromModel3 = null;
        if (list != null) {
            diFromModel = this.c.fromModel(list);
            c0439n8.c = (C0235f8) diFromModel.a;
        } else {
            diFromModel = null;
        }
        Map<String, String> map = hf.d;
        if (map != null) {
            diFromModel2 = this.a.fromModel(map);
            c0439n8.d = (C0389l8) diFromModel2.a;
        } else {
            diFromModel2 = null;
        }
        C0745zf c0745zf = hf.e;
        if (c0745zf != null) {
            diA = this.b.fromModel(c0745zf);
            c0439n8.e = (C0414m8) diA.a;
        } else {
            diA = null;
        }
        C0745zf c0745zf2 = hf.f;
        if (c0745zf2 != null) {
            diA2 = this.b.fromModel(c0745zf2);
            c0439n8.f = (C0414m8) diA2.a;
        } else {
            diA2 = null;
        }
        List<String> list2 = hf.g;
        if (list2 != null) {
            diFromModel3 = this.d.fromModel(list2);
            c0439n8.g = (C0464o8[]) diFromModel3.a;
        }
        return new Di(c0439n8, new C0101a3(C0101a3.b(mnA, mnA2, diFromModel, diFromModel2, diA, diA2, diFromModel3)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Gf(C0569se c0569se, C0695xf c0695xf, C0384l3 c0384l3, If r4, C0565sa c0565sa, C0565sa c0565sa2) {
        this.a = c0569se;
        this.b = c0695xf;
        this.c = c0384l3;
        this.d = r4;
        this.e = c0565sa;
        this.f = c0565sa2;
    }

    public final Hf a(Di di) {
        throw new UnsupportedOperationException();
    }
}

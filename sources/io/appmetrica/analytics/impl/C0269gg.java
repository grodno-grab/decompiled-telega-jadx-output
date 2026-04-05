package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0269gg implements Converter {
    public final Yi a;
    public final C0565sa b;
    public final C0565sa c;

    public C0269gg() {
        this(new Yi(), new C0565sa(100), new C0565sa(2048));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(C0696xg c0696xg) {
        Di diFromModel;
        C0489p8 c0489p8 = new C0489p8();
        Mn mnA = this.b.a(c0696xg.a);
        c0489p8.a = StringUtils.getUTF8Bytes((String) mnA.a);
        Mn mnA2 = this.c.a(c0696xg.b);
        c0489p8.b = StringUtils.getUTF8Bytes((String) mnA2.a);
        C0169cj c0169cj = c0696xg.c;
        if (c0169cj != null) {
            diFromModel = this.a.fromModel(c0169cj);
            c0489p8.c = (C0514q8) diFromModel.a;
        } else {
            diFromModel = null;
        }
        return new Di(c0489p8, new C0101a3(C0101a3.b(mnA, mnA2, diFromModel)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0269gg(Yi yi, C0565sa c0565sa, C0565sa c0565sa2) {
        this.a = yi;
        this.b = c0565sa;
        this.c = c0565sa2;
    }

    public final C0696xg a(Di di) {
        throw new UnsupportedOperationException();
    }
}

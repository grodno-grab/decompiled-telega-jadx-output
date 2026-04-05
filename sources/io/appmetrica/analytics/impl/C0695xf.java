package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0695xf implements Converter {
    public final Y a;
    public final C0720yf b;

    public C0695xf() {
        this(new Y(), new C0720yf(30));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(C0745zf c0745zf) {
        int bytesTruncated;
        C0414m8 c0414m8 = new C0414m8();
        Di diFromModel = this.a.fromModel(c0745zf.a);
        c0414m8.a = (C0158c8) diFromModel.a;
        Mn mnA = this.b.a(c0745zf.b);
        if (lo.a((Collection) mnA.a)) {
            bytesTruncated = 0;
        } else {
            c0414m8.b = new C0158c8[((List) mnA.a).size()];
            bytesTruncated = 0;
            for (int i = 0; i < ((List) mnA.a).size(); i++) {
                Di diFromModel2 = this.a.fromModel((Z) ((List) mnA.a).get(i));
                c0414m8.b[i] = (C0158c8) diFromModel2.a;
                bytesTruncated += diFromModel2.b.getBytesTruncated();
            }
        }
        return new Di(c0414m8, new C0101a3(C0101a3.b(diFromModel, mnA, new C0101a3(bytesTruncated))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0695xf(Y y, C0720yf c0720yf) {
        this.a = y;
        this.b = c0720yf;
    }

    public final C0745zf a(Di di) {
        throw new UnsupportedOperationException();
    }
}

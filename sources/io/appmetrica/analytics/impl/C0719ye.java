package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0719ye implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0602tm fromModel(C0694xe c0694xe) {
        C0602tm c0602tm = new C0602tm();
        c0602tm.a = c0694xe.a;
        c0602tm.b = c0694xe.b;
        return c0602tm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C0602tm c0602tm = (C0602tm) obj;
        return new C0694xe(c0602tm.a, c0602tm.b);
    }

    public final C0694xe a(C0602tm c0602tm) {
        return new C0694xe(c0602tm.a, c0602tm.b);
    }
}

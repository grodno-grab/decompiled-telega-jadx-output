package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0230f3 implements ProtobufConverter {
    public final C0478om a(C0179d3 c0179d3) {
        C0478om c0478om = new C0478om();
        c0478om.a = c0179d3.a;
        return c0478om;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        C0478om c0478om = new C0478om();
        c0478om.a = ((C0179d3) obj).a;
        return c0478om;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C0179d3(((C0478om) obj).a);
    }

    public final C0179d3 a(C0478om c0478om) {
        return new C0179d3(c0478om.a);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0636v6 implements ProtobufConverter {
    public final Eg a;

    public C0636v6() {
        this(new Eg());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final X5 fromModel(C0611u6 c0611u6) {
        X5 x5FromModel = this.a.fromModel(c0611u6.a);
        x5FromModel.g = 1;
        W5 w5 = new W5();
        x5FromModel.h = w5;
        w5.a = StringUtils.correctIllFormedString(c0611u6.b);
        return x5FromModel;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0636v6(Eg eg) {
        this.a = eg;
    }

    public final C0611u6 a(X5 x5) {
        throw new UnsupportedOperationException();
    }
}

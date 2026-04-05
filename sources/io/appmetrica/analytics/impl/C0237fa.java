package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0237fa implements ProtobufConverter {
    public final AbstractC0420me a;

    public C0237fa() {
        this(new Sl());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0552rm fromModel(C0385l4 c0385l4) {
        C0552rm c0552rm = new C0552rm();
        c0552rm.b = c0385l4.b;
        c0552rm.a = c0385l4.a;
        c0552rm.c = c0385l4.c;
        c0552rm.d = c0385l4.d;
        c0552rm.e = c0385l4.e;
        c0552rm.f = this.a.a(c0385l4.f);
        return c0552rm;
    }

    public C0237fa(Sl sl) {
        this.a = sl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0385l4 toModel(C0552rm c0552rm) {
        C0334j4 c0334j4 = new C0334j4();
        c0334j4.d = c0552rm.d;
        c0334j4.c = c0552rm.c;
        c0334j4.b = c0552rm.b;
        c0334j4.a = c0552rm.a;
        c0334j4.e = c0552rm.e;
        c0334j4.f = this.a.a(c0552rm.f);
        return new C0385l4(c0334j4);
    }
}

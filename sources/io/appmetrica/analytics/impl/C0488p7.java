package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0488p7 implements ProtobufConverter {
    public final C0395le a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0488p7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0463o7 fromModel(C0537r7 c0537r7) {
        C0463o7 c0463o7 = new C0463o7();
        Long l = c0537r7.a;
        if (l != null) {
            c0463o7.a = l.longValue();
        }
        Long l2 = c0537r7.b;
        if (l2 != null) {
            c0463o7.b = l2.longValue();
        }
        Boolean bool = c0537r7.c;
        if (bool != null) {
            c0463o7.c = this.a.fromModel(bool).intValue();
        }
        return c0463o7;
    }

    public C0488p7(C0395le c0395le) {
        this.a = c0395le;
    }

    public /* synthetic */ C0488p7(C0395le c0395le, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0395le() : c0395le);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0537r7 toModel(C0463o7 c0463o7) {
        C0463o7 c0463o72 = new C0463o7();
        long j = c0463o7.a;
        Long lValueOf = Long.valueOf(j);
        if (j == c0463o72.a) {
            lValueOf = null;
        }
        long j2 = c0463o7.b;
        return new C0537r7(lValueOf, j2 != c0463o72.b ? Long.valueOf(j2) : null, this.a.a(c0463o7.c));
    }
}

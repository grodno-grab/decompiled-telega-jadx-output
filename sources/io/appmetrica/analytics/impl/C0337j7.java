package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0337j7 implements Converter {
    public final C0395le a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0337j7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0438n7 fromModel(C0312i7 c0312i7) {
        C0438n7 c0438n7 = new C0438n7();
        Boolean bool = c0312i7.a;
        if (bool != null) {
            c0438n7.a = this.a.fromModel(bool).intValue();
        }
        Double d = c0312i7.c;
        if (d != null) {
            c0438n7.c = d.doubleValue();
        }
        Double d2 = c0312i7.b;
        if (d2 != null) {
            c0438n7.b = d2.doubleValue();
        }
        Long l = c0312i7.h;
        if (l != null) {
            c0438n7.h = l.longValue();
        }
        Integer num = c0312i7.f;
        if (num != null) {
            c0438n7.f = num.intValue();
        }
        Integer num2 = c0312i7.e;
        if (num2 != null) {
            c0438n7.e = num2.intValue();
        }
        Integer num3 = c0312i7.g;
        if (num3 != null) {
            c0438n7.g = num3.intValue();
        }
        Integer num4 = c0312i7.d;
        if (num4 != null) {
            c0438n7.d = num4.intValue();
        }
        String str = c0312i7.i;
        if (str != null) {
            c0438n7.i = str;
        }
        String str2 = c0312i7.j;
        if (str2 != null) {
            c0438n7.j = str2;
        }
        return c0438n7;
    }

    public C0337j7(C0395le c0395le) {
        this.a = c0395le;
    }

    public /* synthetic */ C0337j7(C0395le c0395le, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0395le() : c0395le);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0312i7 toModel(C0438n7 c0438n7) {
        if (c0438n7 == null) {
            return new C0312i7(null, null, null, null, null, null, null, null, null, null);
        }
        C0438n7 c0438n72 = new C0438n7();
        Boolean boolA = this.a.a(c0438n7.a);
        double d = c0438n7.c;
        Double dValueOf = !((d > c0438n72.c ? 1 : (d == c0438n72.c ? 0 : -1)) == 0) ? Double.valueOf(d) : null;
        double d2 = c0438n7.b;
        Double dValueOf2 = !(d2 == c0438n72.b) ? Double.valueOf(d2) : null;
        long j = c0438n7.h;
        Long lValueOf = j != c0438n72.h ? Long.valueOf(j) : null;
        int i = c0438n7.f;
        Integer numValueOf = i != c0438n72.f ? Integer.valueOf(i) : null;
        int i2 = c0438n7.e;
        Integer numValueOf2 = i2 != c0438n72.e ? Integer.valueOf(i2) : null;
        int i3 = c0438n7.g;
        Integer numValueOf3 = i3 != c0438n72.g ? Integer.valueOf(i3) : null;
        int i4 = c0438n7.d;
        Integer numValueOf4 = i4 != c0438n72.d ? Integer.valueOf(i4) : null;
        String str = c0438n7.i;
        String str2 = !Intrinsics.areEqual(str, c0438n72.i) ? str : null;
        String str3 = c0438n7.j;
        return new C0312i7(boolA, dValueOf2, dValueOf, numValueOf4, numValueOf2, numValueOf, numValueOf3, lValueOf, str2, !Intrinsics.areEqual(str3, c0438n72.j) ? str3 : null);
    }
}

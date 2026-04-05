package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0131b7 implements ProtobufConverter {
    public final C0395le a;
    public final C0337j7 b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0131b7() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0413m7 fromModel(C0183d7 c0183d7) {
        C0413m7 c0413m7 = new C0413m7();
        Integer num = c0183d7.a;
        if (num != null) {
            c0413m7.a = num.intValue();
        }
        String str = c0183d7.b;
        if (str != null) {
            c0413m7.b = StringUtils.correctIllFormedString(str);
        }
        String str2 = c0183d7.c;
        if (str2 != null) {
            c0413m7.c = StringUtils.correctIllFormedString(str2);
        }
        Long l = c0183d7.d;
        if (l != null) {
            c0413m7.d = l.longValue();
        }
        C0312i7 c0312i7 = c0183d7.e;
        if (c0312i7 != null) {
            c0413m7.e = this.b.fromModel(c0312i7);
        }
        String str3 = c0183d7.f;
        if (str3 != null) {
            c0413m7.f = str3;
        }
        String str4 = c0183d7.g;
        if (str4 != null) {
            c0413m7.g = str4;
        }
        Long l2 = c0183d7.h;
        if (l2 != null) {
            c0413m7.h = l2.longValue();
        }
        Integer num2 = c0183d7.i;
        if (num2 != null) {
            c0413m7.i = num2.intValue();
        }
        Integer num3 = c0183d7.j;
        if (num3 != null) {
            c0413m7.j = num3.intValue();
        }
        String str5 = c0183d7.k;
        if (str5 != null) {
            c0413m7.k = str5;
        }
        I8 i8 = c0183d7.l;
        if (i8 != null) {
            c0413m7.l = i8.a;
        }
        String str6 = c0183d7.m;
        if (str6 != null) {
            c0413m7.m = str6;
        }
        EnumC0186da enumC0186da = c0183d7.n;
        if (enumC0186da != null) {
            c0413m7.n = enumC0186da.a;
        }
        EnumC0415m9 enumC0415m9 = c0183d7.o;
        if (enumC0415m9 != null) {
            c0413m7.o = enumC0415m9.a;
        }
        Boolean bool = c0183d7.p;
        if (bool != null) {
            c0413m7.p = this.a.fromModel(bool).intValue();
        }
        Integer num4 = c0183d7.q;
        if (num4 != null) {
            c0413m7.q = num4.intValue();
        }
        byte[] bArr = c0183d7.r;
        if (bArr != null) {
            c0413m7.r = bArr;
        }
        return c0413m7;
    }

    public C0131b7(C0395le c0395le, C0337j7 c0337j7) {
        this.a = c0395le;
        this.b = c0337j7;
    }

    public /* synthetic */ C0131b7(C0395le c0395le, C0337j7 c0337j7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0395le() : c0395le, (i & 2) != 0 ? new C0337j7(null, 1, null) : c0337j7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0183d7 toModel(C0413m7 c0413m7) {
        EnumC0415m9 enumC0415m9;
        C0413m7 c0413m72 = new C0413m7();
        int i = c0413m7.a;
        Integer numValueOf = i != c0413m72.a ? Integer.valueOf(i) : null;
        String str = c0413m7.b;
        String str2 = !Intrinsics.areEqual(str, c0413m72.b) ? str : null;
        String str3 = c0413m7.c;
        String str4 = !Intrinsics.areEqual(str3, c0413m72.c) ? str3 : null;
        long j = c0413m7.d;
        Long lValueOf = j != c0413m72.d ? Long.valueOf(j) : null;
        C0312i7 model = this.b.toModel(c0413m7.e);
        String str5 = c0413m7.f;
        String str6 = !Intrinsics.areEqual(str5, c0413m72.f) ? str5 : null;
        String str7 = c0413m7.g;
        String str8 = !Intrinsics.areEqual(str7, c0413m72.g) ? str7 : null;
        long j2 = c0413m7.h;
        Long lValueOf2 = Long.valueOf(j2);
        if (j2 == c0413m72.h) {
            lValueOf2 = null;
        }
        int i2 = c0413m7.i;
        Integer numValueOf2 = i2 != c0413m72.i ? Integer.valueOf(i2) : null;
        int i3 = c0413m7.j;
        Integer numValueOf3 = i3 != c0413m72.j ? Integer.valueOf(i3) : null;
        String str9 = c0413m7.k;
        String str10 = !Intrinsics.areEqual(str9, c0413m72.k) ? str9 : null;
        int i4 = c0413m7.l;
        Integer numValueOf4 = Integer.valueOf(i4);
        if (i4 == c0413m72.l) {
            numValueOf4 = null;
        }
        I8 i8A = numValueOf4 != null ? I8.a(Integer.valueOf(numValueOf4.intValue())) : null;
        String str11 = c0413m7.m;
        String str12 = !Intrinsics.areEqual(str11, c0413m72.m) ? str11 : null;
        int i5 = c0413m7.n;
        Integer numValueOf5 = Integer.valueOf(i5);
        if (i5 == c0413m72.n) {
            numValueOf5 = null;
        }
        EnumC0186da enumC0186daA = numValueOf5 != null ? EnumC0186da.a(Integer.valueOf(numValueOf5.intValue())) : null;
        int i6 = c0413m7.o;
        Integer numValueOf6 = Integer.valueOf(i6);
        if (i6 == c0413m72.o) {
            numValueOf6 = null;
        }
        if (numValueOf6 != null) {
            int iIntValue = numValueOf6.intValue();
            EnumC0415m9[] enumC0415m9ArrValues = EnumC0415m9.values();
            int length = enumC0415m9ArrValues.length;
            int i7 = 0;
            while (true) {
                if (i7 < length) {
                    EnumC0415m9 enumC0415m92 = enumC0415m9ArrValues[i7];
                    EnumC0415m9[] enumC0415m9Arr = enumC0415m9ArrValues;
                    if (enumC0415m92.a == iIntValue) {
                        enumC0415m9 = enumC0415m92;
                        break;
                    }
                    i7++;
                    enumC0415m9ArrValues = enumC0415m9Arr;
                } else {
                    enumC0415m9 = EnumC0415m9.NATIVE;
                    break;
                }
            }
        } else {
            enumC0415m9 = null;
        }
        Boolean boolA = this.a.a(c0413m7.p);
        int i8 = c0413m7.q;
        Integer numValueOf7 = i8 != c0413m72.q ? Integer.valueOf(i8) : null;
        byte[] bArr = c0413m7.r;
        return new C0183d7(numValueOf, str2, str4, lValueOf, model, str6, str8, lValueOf2, numValueOf2, numValueOf3, str10, i8A, str12, enumC0186daA, enumC0415m9, boolA, numValueOf7, !Arrays.equals(bArr, c0413m72.r) ? bArr : null);
    }
}

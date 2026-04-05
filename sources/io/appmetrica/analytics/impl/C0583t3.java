package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0583t3 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0683x3 fromModel(C0558s3 c0558s3) {
        C0683x3 c0683x3 = new C0683x3();
        c0683x3.a = a(c0558s3.a);
        int size = c0558s3.b.size();
        C0608u3[] c0608u3Arr = new C0608u3[size];
        for (int i = 0; i < size; i++) {
            c0608u3Arr[i] = a((C0533r3) c0558s3.b.get(i));
        }
        c0683x3.b = c0608u3Arr;
        return c0683x3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0558s3 toModel(C0683x3 c0683x3) {
        C0608u3 c0608u3 = c0683x3.a;
        if (c0608u3 == null) {
            c0608u3 = new C0608u3();
        }
        C0533r3 c0533r3A = a(c0608u3);
        C0608u3[] c0608u3Arr = c0683x3.b;
        ArrayList arrayList = new ArrayList(c0608u3Arr.length);
        for (C0608u3 c0608u32 : c0608u3Arr) {
            arrayList.add(a(c0608u32));
        }
        return new C0558s3(c0533r3A, arrayList);
    }

    public static C0608u3 a(C0533r3 c0533r3) {
        C0658w3 c0658w3;
        C0608u3 c0608u3 = new C0608u3();
        Map map = c0533r3.a;
        int i = 0;
        if (map != null) {
            c0658w3 = new C0658w3();
            int size = map.size();
            C0633v3[] c0633v3Arr = new C0633v3[size];
            for (int i2 = 0; i2 < size; i2++) {
                c0633v3Arr[i2] = new C0633v3();
            }
            c0658w3.a = c0633v3Arr;
            int i3 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                C0633v3 c0633v3 = c0658w3.a[i3];
                c0633v3.a = str;
                c0633v3.b = str2;
                i3++;
            }
        } else {
            c0658w3 = null;
        }
        c0608u3.a = c0658w3;
        int iOrdinal = c0533r3.b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i = 2;
                if (iOrdinal != 2) {
                    i = 3;
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } else {
                i = 1;
            }
        }
        c0608u3.b = i;
        return c0608u3;
    }

    public static C0533r3 a(C0608u3 c0608u3) {
        LinkedHashMap linkedHashMap;
        S7 s7;
        C0658w3 c0658w3 = c0608u3.a;
        if (c0658w3 != null) {
            C0633v3[] c0633v3Arr = c0658w3.a;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c0633v3Arr.length), 16));
            for (C0633v3 c0633v3 : c0633v3Arr) {
                Pair pair = TuplesKt.to(c0633v3.a, c0633v3.b);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        int i = c0608u3.b;
        if (i == 0) {
            s7 = S7.b;
        } else if (i == 1) {
            s7 = S7.c;
        } else if (i == 2) {
            s7 = S7.d;
        } else if (i != 3) {
            s7 = S7.b;
        } else {
            s7 = S7.e;
        }
        return new C0533r3(linkedHashMap, s7);
    }
}

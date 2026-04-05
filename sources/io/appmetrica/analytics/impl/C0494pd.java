package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0494pd implements Converter {
    public final C0700xk a = C0441na.k().p();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0577sm[] fromModel(Map<String, ? extends Object> map) {
        C0577sm c0577sm;
        Map<String, Yc> mapC = this.a.c();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Yc yc = mapC.get(key);
            if (yc == null || value == null) {
                c0577sm = null;
            } else {
                c0577sm = new C0577sm();
                c0577sm.a = key;
                c0577sm.b = (byte[]) yc.c.fromModel(value);
            }
            if (c0577sm != null) {
                arrayList.add(c0577sm);
            }
        }
        Object[] array = arrayList.toArray(new C0577sm[0]);
        if (array != null) {
            return (C0577sm[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, Object> toModel(C0577sm[] c0577smArr) {
        Map<String, Yc> mapC = this.a.c();
        ArrayList arrayList = new ArrayList();
        for (C0577sm c0577sm : c0577smArr) {
            Yc yc = mapC.get(c0577sm.a);
            Pair pair = yc != null ? TuplesKt.to(c0577sm.a, yc.c.toModel(c0577sm.b)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }
}

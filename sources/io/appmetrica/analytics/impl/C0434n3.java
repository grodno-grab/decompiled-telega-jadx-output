package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0434n3 implements InterfaceC0148bo {
    @Override // io.appmetrica.analytics.impl.InterfaceC0148bo, kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C0533r3> invoke(List<C0533r3> list, C0533r3 c0533r3) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                S7 s7 = ((C0533r3) it.next()).b;
                S7 s72 = c0533r3.b;
                if (s7 == s72) {
                    if (s72 != S7.c) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C0533r3) obj).b != S7.c) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt.plus(arrayList, c0533r3);
                }
            }
        }
        return CollectionsKt.plus(list, c0533r3);
    }
}

package io.appmetrica.analytics.impl;

import android.util.Pair;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0433n2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0453nm fromModel(C0408m2 c0408m2) {
        C0403lm c0403lm;
        C0453nm c0453nm = new C0453nm();
        c0453nm.a = new C0428mm[c0408m2.a.size()];
        for (int i = 0; i < c0408m2.a.size(); i++) {
            C0428mm c0428mm = new C0428mm();
            Pair pair = (Pair) c0408m2.a.get(i);
            c0428mm.a = (String) pair.first;
            if (pair.second != null) {
                c0428mm.b = new C0403lm();
                C0383l2 c0383l2 = (C0383l2) pair.second;
                if (c0383l2 == null) {
                    c0403lm = null;
                } else {
                    C0403lm c0403lm2 = new C0403lm();
                    c0403lm2.a = c0383l2.a;
                    c0403lm = c0403lm2;
                }
                c0428mm.b = c0403lm;
            }
            c0453nm.a[i] = c0428mm;
        }
        return c0453nm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0408m2 toModel(C0453nm c0453nm) {
        ArrayList arrayList = new ArrayList();
        for (C0428mm c0428mm : c0453nm.a) {
            String str = c0428mm.a;
            C0403lm c0403lm = c0428mm.b;
            arrayList.add(new Pair(str, c0403lm == null ? null : new C0383l2(c0403lm.a)));
        }
        return new C0408m2(arrayList);
    }
}

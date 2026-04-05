package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0258g5 implements Bo {
    public final List a;

    public C0258g5(List<? extends Pair> list) {
        this.a = list;
    }

    @Override // io.appmetrica.analytics.impl.Bo
    public final String a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            String strA = ((Bo) ((Pair) it.next()).getSecond()).a();
            if (strA != null && strA.length() > 0) {
                return strA;
            }
        }
        return null;
    }

    @Override // io.appmetrica.analytics.impl.Bo
    public final void a(String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Bo) ((Pair) it.next()).getSecond()).a(str);
        }
    }
}

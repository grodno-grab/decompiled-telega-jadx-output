package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public final class V3 extends Jc {
    public final Ve a;

    public V3(Context context) {
        this(new Ve(C0128b4.l().c(context).b(context)));
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final void a(int i) {
        this.a.c(i);
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final int b() {
        return (int) this.a.a(-1L);
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final SparseArray<Ic> c() {
        return new SparseArray<>();
    }

    public V3(Ve ve) {
        this.a = ve;
    }
}

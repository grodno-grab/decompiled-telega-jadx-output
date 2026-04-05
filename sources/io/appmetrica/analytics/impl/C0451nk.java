package io.appmetrica.analytics.impl;

import android.util.SparseArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0451nk extends Jc {
    public final wo a;

    public C0451nk() {
        this(C0441na.k().D().b());
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final void a(int i) {
        wo woVar = this.a;
        synchronized (woVar) {
            yo yoVar = woVar.a;
            yoVar.a(yoVar.a().put("last_migration_api_level", i));
        }
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final int b() {
        int iOptInt;
        wo woVar = this.a;
        synchronized (woVar) {
            iOptInt = woVar.a.a().optInt("last_migration_api_level", -1);
        }
        return iOptInt;
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final SparseArray<Ic> c() {
        SparseArray<Ic> sparseArray = new SparseArray<>(1);
        sparseArray.put(112, new C0476ok(this.a));
        sparseArray.put(115, new C0501pk());
        sparseArray.put(116, new C0575sk());
        return sparseArray;
    }

    public C0451nk(wo woVar) {
        this.a = woVar;
    }
}

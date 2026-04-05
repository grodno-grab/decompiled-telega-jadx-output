package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0362k6 implements Fa {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    @Override // io.appmetrica.analytics.impl.Fa
    public final void a(Throwable th, V v) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Fa) it.next()).a(th, v);
        }
    }

    public final void a(Fa... faArr) {
        CollectionsKt.addAll(this.a, faArr);
    }

    public final void a(List<? extends Fa> list) {
        this.a.addAll(list);
    }

    public final void a() {
        this.a.clear();
    }
}

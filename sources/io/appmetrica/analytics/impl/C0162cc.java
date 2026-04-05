package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0162cc {
    public final Qg a;
    public final InterfaceC0539r9 b;
    public final C0460o4 c;
    public final We d;
    public final N4 e;
    public final C0642vc f = new C0642vc();
    public final Lazy g = LazyKt.lazy(new C0136bc(this));

    public C0162cc(L6 l6, Qg qg, InterfaceC0539r9 interfaceC0539r9, C0460o4 c0460o4, We we) {
        this.a = qg;
        this.b = interfaceC0539r9;
        this.c = c0460o4;
        this.d = we;
        this.e = new N4(l6, qg);
    }

    public final List<F8> a() {
        return this.e.a();
    }

    public final List<F8> b() {
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(this.e.c), (Iterable) CollectionsKt.listOf((F8) this.g.getValue()));
    }
}

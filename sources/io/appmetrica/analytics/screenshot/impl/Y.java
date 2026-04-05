package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class Y implements Converter {
    public final C0760g a;
    public final c0 b;
    public final r c;

    public Y() {
        this(null, null, null, 7, null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Q fromModel(W w) {
        Q q = new Q();
        C0758e c0758e = w.a;
        q.a = c0758e != null ? this.a.fromModel(c0758e) : null;
        a0 a0Var = w.b;
        q.b = a0Var != null ? this.b.fromModel(a0Var) : null;
        C0769p c0769p = w.c;
        q.c = c0769p != null ? this.c.fromModel(c0769p) : null;
        return q;
    }

    public Y(C0760g c0760g, c0 c0Var, r rVar) {
        this.a = c0760g;
        this.b = c0Var;
        this.c = rVar;
    }

    public /* synthetic */ Y(C0760g c0760g, c0 c0Var, r rVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0760g() : c0760g, (i & 2) != 0 ? new c0() : c0Var, (i & 4) != 0 ? new r() : rVar);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W toModel(Q q) {
        C0758e c0758e;
        a0 a0Var;
        N n = q.a;
        if (n != null) {
            this.a.getClass();
            c0758e = new C0758e(n.a);
        } else {
            c0758e = null;
        }
        P p = q.b;
        if (p != null) {
            this.b.getClass();
            a0Var = new a0(p.a, p.b);
        } else {
            a0Var = null;
        }
        O o = q.c;
        return new W(c0758e, a0Var, o != null ? this.c.toModel(o) : null);
    }
}

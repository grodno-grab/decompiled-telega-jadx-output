package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Bg implements Ql, Ga {
    public final Context a;
    public final Q4 b;
    public final R4 c;
    public final Am d;
    public final Pa e;

    public Bg(Context context, Q4 q4, C0485p4 c0485p4, Y4 y4, R4 r4, Hl hl) {
        this.a = context;
        this.b = q4;
        this.c = r4;
        Am amA = hl.a(context, q4, c0485p4.a);
        this.d = amA;
        this.e = y4.a(context, q4, c0485p4.b, amA);
        hl.a(q4, this);
    }

    public final Q4 a() {
        return this.b;
    }

    public final Context b() {
        return this.a;
    }

    public final void a(InterfaceC0231f4 interfaceC0231f4) {
        this.c.a.add(interfaceC0231f4);
    }

    public final void b(InterfaceC0231f4 interfaceC0231f4) {
        this.c.a.remove(interfaceC0231f4);
    }

    @Override // io.appmetrica.analytics.impl.Ql
    public final void a(C0249fm c0249fm) {
        ((X4) this.e).a(c0249fm);
    }

    @Override // io.appmetrica.analytics.impl.Ql
    public final void a(Jl jl, C0249fm c0249fm) {
        ((X4) this.e).getClass();
    }

    @Override // io.appmetrica.analytics.impl.Ga
    public final void a(C0485p4 c0485p4) {
        this.d.a(c0485p4.a);
        this.e.a(c0485p4.b);
    }

    public final void a(P5 p5, C0485p4 c0485p4) {
        if (!AbstractC0664w9.c.contains(EnumC0135bb.a(p5.d))) {
            this.e.a(c0485p4.b);
        }
        ((X4) this.e).a(p5);
    }

    public Bg(Context context, Q4 q4, C0485p4 c0485p4, Y4 y4) {
        this(context, q4, c0485p4, y4, new R4(), Hl.a());
    }
}

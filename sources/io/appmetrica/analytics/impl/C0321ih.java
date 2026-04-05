package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0321ih extends M5 {
    public final X4 b;
    public final InterfaceC0296hh c;
    public final C3 d;

    public C0321ih(X4 x4, InterfaceC0296hh interfaceC0296hh) {
        this(x4, interfaceC0296hh, new C3());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.M5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C0373kh load(L5 l5) {
        C0373kh c0373kh = (C0373kh) super.load(l5);
        c0373kh.m = ((C0244fh) l5.componentArguments).a;
        c0373kh.r = this.b.t.a();
        c0373kh.w = this.b.q.a();
        C0244fh c0244fh = (C0244fh) l5.componentArguments;
        c0373kh.d = c0244fh.b;
        c0373kh.e = c0244fh.c;
        c0373kh.f = c0244fh.d;
        c0373kh.i = c0244fh.e;
        c0373kh.g = c0244fh.f;
        c0373kh.h = c0244fh.g;
        Boolean boolValueOf = Boolean.valueOf(c0244fh.h);
        InterfaceC0296hh interfaceC0296hh = this.c;
        c0373kh.j = boolValueOf;
        c0373kh.k = interfaceC0296hh;
        C0244fh c0244fh2 = (C0244fh) l5.componentArguments;
        c0373kh.v = c0244fh2.j;
        C0249fm c0249fm = l5.a;
        C0385l4 c0385l4 = c0249fm.n;
        c0373kh.n = c0385l4.a;
        C0694xe c0694xe = c0249fm.s;
        if (c0694xe != null) {
            c0373kh.s = c0694xe.a;
            c0373kh.t = c0694xe.b;
        }
        c0373kh.o = c0385l4.b;
        c0373kh.q = c0249fm.e;
        c0373kh.p = c0249fm.k;
        C3 c3 = this.d;
        Map<String, String> map = c0244fh2.i;
        C0733z3 c0733z3F = C0441na.I.f();
        c3.getClass();
        c0373kh.u = C3.a(map, c0249fm, c0733z3F);
        c0373kh.x = this.b.v.e.keySet();
        return c0373kh;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    public final BaseRequestConfig createBlankConfig() {
        return new C0373kh(this.b);
    }

    public C0321ih(X4 x4, InterfaceC0296hh interfaceC0296hh, C3 c3) {
        super(x4.getContext(), x4.b().c());
        this.b = x4;
        this.c = interfaceC0296hh;
        this.d = c3;
    }

    public final C0373kh a() {
        return new C0373kh(this.b);
    }
}

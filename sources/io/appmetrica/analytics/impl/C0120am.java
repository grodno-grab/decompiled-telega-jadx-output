package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0120am extends M5 {
    public final C0733z3 b;

    public C0120am(Context context, String str) {
        this(context, str, new SafePackageManager(), C0441na.k().f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.M5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0146bm load(L5 l5) {
        C0146bm c0146bm = (C0146bm) super.load(l5);
        C0249fm c0249fm = l5.a;
        c0146bm.d = c0249fm.f;
        c0146bm.e = c0249fm.g;
        Zl zl = (Zl) l5.componentArguments;
        String str = zl.a;
        if (str != null) {
            c0146bm.f = str;
            c0146bm.g = zl.b;
        }
        Map<String, String> map = zl.c;
        c0146bm.h = map;
        c0146bm.i = (C0533r3) this.b.a(new C0533r3(map, S7.c));
        Zl zl2 = (Zl) l5.componentArguments;
        c0146bm.k = zl2.d;
        c0146bm.j = zl2.e;
        C0249fm c0249fm2 = l5.a;
        c0146bm.l = c0249fm2.p;
        c0146bm.m = c0249fm2.r;
        long j = c0249fm2.v;
        if (c0146bm.n == 0) {
            c0146bm.n = j;
        }
        return c0146bm;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    public final BaseRequestConfig createBlankConfig() {
        return new C0146bm();
    }

    public C0120am(Context context, String str, SafePackageManager safePackageManager, C0733z3 c0733z3) {
        super(context, str, safePackageManager);
        this.b = c0733z3;
    }

    public final C0146bm a() {
        return new C0146bm();
    }
}

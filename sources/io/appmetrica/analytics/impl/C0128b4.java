package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import java.io.File;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0128b4 {
    public static volatile C0128b4 w;
    public final C0536r6 a;
    public final D7 b;
    public final R3 c;
    public final F1 d;
    public final C0455o e;
    public final Wk f;
    public final E5 g;
    public final C0405m h;
    public final C0429mn i;
    public C0643vd j;
    public final C0530r0 k;
    public volatile Y3 l;
    public final Sc m;
    public volatile Ve n;
    public C0143bj o;
    public final C0730z0 p;
    public final K1 q;
    public final C0160ca r;
    public volatile C0124b0 s;
    public volatile M9 t;
    public volatile G7 u;
    public volatile C0154c4 v;

    public C0128b4(C0536r6 c0536r6, C0455o c0455o, R3 r3) {
        this(c0536r6, c0455o, r3, new C0405m(c0455o));
    }

    public static C0128b4 l() {
        if (w == null) {
            synchronized (C0128b4.class) {
                try {
                    if (w == null) {
                        w = new C0128b4(new C0536r6(), new C0455o(), new R3());
                    }
                } finally {
                }
            }
        }
        return w;
    }

    public final C0455o a() {
        return this.e;
    }

    public final Ve b(Context context) {
        Ve ve = this.n;
        if (ve == null) {
            synchronized (this) {
                try {
                    ve = this.n;
                    if (ve == null) {
                        ve = new Ve(c(context).a(context));
                        this.n = ve;
                    }
                } finally {
                }
            }
        }
        return ve;
    }

    public final C0530r0 c() {
        return this.k;
    }

    public final C0730z0 d() {
        return this.p;
    }

    public final F1 e() {
        return this.d;
    }

    public final K1 f() {
        return this.q;
    }

    public final R3 g() {
        return this.c;
    }

    public final E5 h() {
        return this.g;
    }

    public final C0536r6 i() {
        return this.a;
    }

    public final D7 j() {
        return this.b;
    }

    public final C0160ca k() {
        return this.r;
    }

    public final Y3 m() {
        Y3 y3 = this.l;
        if (y3 == null) {
            synchronized (this) {
                try {
                    y3 = this.l;
                    if (y3 == null) {
                        y3 = new Y3();
                        this.l = y3;
                    }
                } finally {
                }
            }
        }
        return y3;
    }

    public final C0536r6 n() {
        return this.a;
    }

    public final Wk o() {
        return this.f;
    }

    public C0128b4(C0536r6 c0536r6, C0455o c0455o, R3 r3, C0405m c0405m) {
        this(c0536r6, new D7(), r3, c0405m, new F1(), c0455o, new Wk(c0455o, c0405m), new E5(c0455o), new C0429mn(), new C0530r0());
    }

    public final synchronized C0643vd a(Context context) {
        try {
            if (this.j == null) {
                this.j = new C0643vd(context, new mo());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    public final C0154c4 c(Context context) {
        File file;
        C0154c4 c0154c4 = this.v;
        if (c0154c4 == null) {
            synchronized (this) {
                c0154c4 = this.v;
                if (c0154c4 == null) {
                    String systemProperty = SystemPropertiesHelper.readSystemProperty("ro.yndx.metrica.db.dir");
                    String systemProperty2 = SystemPropertiesHelper.readSystemProperty("debug.yndx.iaa.db.dir");
                    if (StringsKt.isBlank(systemProperty)) {
                        systemProperty = systemProperty2;
                    }
                    if (!StringsKt.isBlank(systemProperty)) {
                        file = new File(systemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                            file = null;
                        }
                        c0154c4 = new C0154c4(file);
                        this.v = c0154c4;
                    }
                    file = null;
                    c0154c4 = new C0154c4(file);
                    this.v = c0154c4;
                }
            }
        }
        return c0154c4;
    }

    public C0128b4(C0536r6 c0536r6, D7 d7, R3 r3, C0405m c0405m, F1 f1, C0455o c0455o, Wk wk, E5 e5, C0429mn c0429mn, C0530r0 c0530r0) {
        this.m = new Sc();
        this.p = new C0730z0();
        this.q = new K1();
        this.r = new C0160ca();
        new C7();
        this.u = new G7();
        this.a = c0536r6;
        this.b = d7;
        this.c = r3;
        this.h = c0405m;
        this.d = f1;
        this.e = c0455o;
        this.f = wk;
        this.g = e5;
        this.i = c0429mn;
        this.k = c0530r0;
    }

    public final C0124b0 b() {
        C0124b0 c0124b0 = this.s;
        if (c0124b0 == null) {
            synchronized (this) {
                try {
                    c0124b0 = this.s;
                    if (c0124b0 == null) {
                        c0124b0 = new C0124b0(this.p, this.f, this.c);
                        this.s = c0124b0;
                    }
                } finally {
                }
            }
        }
        return c0124b0;
    }
}

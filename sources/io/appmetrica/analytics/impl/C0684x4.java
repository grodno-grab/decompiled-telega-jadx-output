package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0684x4 implements Ea, Ql, Ga {
    public final Context a;
    public final Q4 b;
    public final Am c;
    public final C0747zh d;
    public final E4 e;
    public final C0404ln f;
    public ArrayList g;
    public final R4 h;
    public final C0397lg i;
    public final T3 j;
    public final C0522qg k;
    public final Object l;

    public C0684x4(Context context, Hl hl, Q4 q4, C0485p4 c0485p4, C0397lg c0397lg) {
        this(context, hl, q4, c0485p4, new C0747zh(c0485p4.b), c0397lg, new R4(), new C0734z4(), new C0522qg());
    }

    public static void b(C0485p4 c0485p4) {
        C0441na.I.c().b(!Boolean.FALSE.equals(c0485p4.b.n));
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final void a(C0460o4 c0460o4) {
        C0747zh c0747zh = this.d;
        c0747zh.a = c0747zh.a.mergeFrom(c0460o4);
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.COMMUTATION;
    }

    public final C0460o4 d() {
        return this.d.a;
    }

    public final C0397lg e() {
        return this.i;
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final Context getContext() {
        return this.a;
    }

    public C0684x4(Context context, Hl hl, Q4 q4, C0485p4 c0485p4, C0747zh c0747zh, C0397lg c0397lg, R4 r4, C0734z4 c0734z4, C0522qg c0522qg) {
        this.g = new ArrayList();
        this.l = new Object();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = q4;
        this.d = c0747zh;
        this.h = r4;
        this.e = C0734z4.a(this);
        b(c0485p4);
        Am amA = hl.a(applicationContext, q4, c0485p4.a);
        this.c = amA;
        this.j = U3.a(amA, C0441na.k().c());
        this.f = c0734z4.a(this, amA);
        this.i = c0397lg;
        this.k = c0522qg;
        hl.a(q4, this);
    }

    public final synchronized void a(C0609u4 c0609u4) {
        this.h.a.add(c0609u4);
        B6.a(c0609u4.c, this.j.a(Fm.a(this.c.e().l)));
    }

    public final synchronized void b(C0609u4 c0609u4) {
        this.h.a.remove(c0609u4);
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final Q4 b() {
        return this.b;
    }

    public final void a(P5 p5, C0609u4 c0609u4) {
        E4 e4 = this.e;
        e4.getClass();
        e4.a(p5, new D4(c0609u4));
    }

    @Override // io.appmetrica.analytics.impl.Ql
    public final void a(Jl jl, C0249fm c0249fm) {
        synchronized (this.l) {
            try {
                for (Xa xa : this.g) {
                    B6.a(xa.a, jl, this.j.a(xa.c));
                }
                this.g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ql
    public final void a(C0249fm c0249fm) {
        synchronized (this.l) {
            try {
                for (C0609u4 c0609u4 : this.h.a) {
                    B6.a(c0609u4.c, this.j.a(Fm.a(c0249fm.l)));
                }
                ArrayList arrayList = new ArrayList();
                for (Xa xa : this.g) {
                    if (AbstractC0172cm.a(c0249fm, xa.b, xa.c, new Va())) {
                        B6.a(xa.a, this.j.a(xa.c));
                    } else {
                        arrayList.add(xa);
                    }
                }
                this.g = new ArrayList(arrayList);
                if (!arrayList.isEmpty()) {
                    this.f.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Xa xa) {
        ResultReceiver resultReceiver;
        HashMap map;
        List<String> list;
        HashMap map2 = new HashMap();
        if (xa != null) {
            list = xa.b;
            resultReceiver = xa.a;
            map = xa.c;
        } else {
            resultReceiver = null;
            map = map2;
            list = null;
        }
        boolean zA = this.c.a(list, map);
        if (!zA) {
            B6.a(resultReceiver, this.j.a(map));
        }
        if (!this.c.g()) {
            if (zA) {
                B6.a(resultReceiver, this.j.a(map));
                return;
            }
            return;
        }
        synchronized (this.l) {
            if (zA && xa != null) {
                try {
                    this.g.add(xa);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f.c();
    }

    public final void a(ResultReceiver resultReceiver) {
        this.k.a(new C0659w4(resultReceiver));
    }

    public final T3 a() {
        return this.j;
    }

    @Override // io.appmetrica.analytics.impl.Ga
    public final void a(C0485p4 c0485p4) {
        this.c.a(c0485p4.a);
        a(c0485p4.b);
    }
}

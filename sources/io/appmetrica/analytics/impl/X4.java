package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public class X4 implements Pa, Ea, InterfaceC0347jh {
    public final Context a;
    public final Q4 b;
    public final We c;
    public final Ze d;
    public final L6 e;
    public final C0598ti f;
    public final X8 g;
    public final C0330j0 h;
    public final C0356k0 i;
    public final Rk j;
    public final Qg k;
    public final M8 l;
    public final PublicLogger m;
    public final C0365k9 n;
    public final S4 o;
    public final InterfaceC0515q9 p;
    public final C0409m3 q;
    public final TimePassedChecker r;
    public final C0595tf s;
    public final xo t;
    public final Jk u;
    public final C0483p2 v;

    public X4(Context context, C0249fm c0249fm, Q4 q4, C0460o4 c0460o4, InterfaceC0296hh interfaceC0296hh, V4 v4) {
        this(context, q4, new C0356k0(), new TimePassedChecker(), new C0155c5(context, q4, c0460o4, v4, c0249fm, interfaceC0296hh, C0441na.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0441na.k().l(), new P4()), c0460o4);
    }

    public final boolean A() {
        C0373kh c0373kh = (C0373kh) this.k.a();
        return c0373kh.n && this.r.didTimePassSeconds(this.n.k, c0373kh.t, "should force send permissions");
    }

    public final boolean B() {
        C0249fm c0249fm;
        C0595tf c0595tf = this.s;
        c0595tf.h.a(c0595tf.a);
        boolean z = ((C0521qf) c0595tf.c()).d;
        Qg qg = this.k;
        synchronized (qg) {
            c0249fm = qg.c.a;
        }
        return !(z && c0249fm.q);
    }

    public void C() {
    }

    @Override // io.appmetrica.analytics.impl.Pa, io.appmetrica.analytics.impl.Ql
    public final void a(Jl jl, C0249fm c0249fm) {
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final Q4 b() {
        return this.b;
    }

    public CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.MANUAL;
    }

    public final void d() {
        C0330j0 c0330j0 = this.h;
        synchronized (c0330j0) {
            c0330j0.a = new Fc();
        }
        this.i.a(this.h.a(), this.c);
    }

    public final synchronized void e() {
        ((C0361k5) this.p).d();
    }

    public final C0483p2 f() {
        return this.v;
    }

    public final C0409m3 g() {
        return this.q;
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final Context getContext() {
        return this.a;
    }

    public final We h() {
        return this.c;
    }

    public final L6 i() {
        return this.e;
    }

    public final M8 j() {
        return this.l;
    }

    public final X8 k() {
        return this.g;
    }

    public final C0365k9 l() {
        return this.n;
    }

    public final InterfaceC0515q9 m() {
        return this.p;
    }

    public final C0373kh n() {
        return (C0373kh) this.k.a();
    }

    public final String o() {
        return this.c.j();
    }

    public final PublicLogger p() {
        return this.m;
    }

    public final Ze q() {
        return this.d;
    }

    public final Jk r() {
        return this.u;
    }

    public final Rk s() {
        return this.j;
    }

    public final C0249fm t() {
        C0249fm c0249fm;
        Qg qg = this.k;
        synchronized (qg) {
            c0249fm = qg.c.a;
        }
        return c0249fm;
    }

    public final xo u() {
        return this.t;
    }

    public final void v() {
        C0365k9 c0365k9 = this.n;
        int i = c0365k9.j;
        c0365k9.l = i;
        c0365k9.a.a(i).b();
    }

    public final void w() {
        int iOptInt;
        int libraryApiLevel = AppMetrica.getLibraryApiLevel();
        xo xoVar = this.t;
        synchronized (xoVar) {
            iOptInt = xoVar.a.a().optInt("last_migration_api_level", 0);
        }
        if (iOptInt < libraryApiLevel) {
            this.o.getClass();
            Iterator it = CollectionsKt.listOf(new U4(this)).iterator();
            while (it.hasNext()) {
                ((T4) it.next()).a(iOptInt);
            }
            this.t.b(libraryApiLevel);
        }
    }

    public final boolean x() {
        C0373kh c0373kh = (C0373kh) this.k.a();
        return c0373kh.n && c0373kh.isIdentifiersValid() && this.r.didTimePassSeconds(this.n.k, c0373kh.s, "need to check permissions");
    }

    public final boolean y() {
        C0365k9 c0365k9 = this.n;
        return c0365k9.l < c0365k9.j && ((C0373kh) this.k.a()).o && ((C0373kh) this.k.a()).isIdentifiersValid();
    }

    public final void z() {
        Qg qg = this.k;
        synchronized (qg) {
            qg.a = null;
        }
    }

    public final void b(P5 p5) {
        this.h.a(p5.f);
        C0305i0 c0305i0A = this.h.a();
        C0356k0 c0356k0 = this.i;
        We we = this.c;
        synchronized (c0356k0) {
            if (c0305i0A.b > we.d().b) {
                we.a(c0305i0A).b();
                this.m.info("Save new app environment for %s. Value: %s", this.b, c0305i0A.a);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Pa
    public final void a(P5 p5) {
        String strA = Qf.a("Event received on service", EnumC0135bb.a(p5.d), p5.getName(), p5.getValue());
        if (strA != null) {
            this.m.info(strA, new Object[0]);
        }
        String str = this.b.b;
        if (TextUtils.isEmpty(str) || "-1".equals(str)) {
            return;
        }
        this.f.a(p5, new C0573si());
    }

    @Override // io.appmetrica.analytics.impl.Pa, io.appmetrica.analytics.impl.Ea
    public synchronized void a(C0460o4 c0460o4) {
        long jLongValue;
        try {
            this.k.a(c0460o4);
            boolean z = false;
            if (Boolean.TRUE.equals(c0460o4.h)) {
                this.m.setEnabled(true);
            } else {
                if (Boolean.FALSE.equals(c0460o4.h)) {
                    this.m.setEnabled(false);
                }
            }
            C0483p2 c0483p2 = this.v;
            Set<String> set = c0460o4.o;
            long jCurrentTimeMillis = c0483p2.d.currentTimeMillis();
            boolean z2 = false;
            for (String str : set) {
                Long l = (Long) c0483p2.e.get(str);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                    z2 = true;
                }
                if (jCurrentTimeMillis - jLongValue > c0483p2.b) {
                    c0483p2.e.put(str, Long.valueOf(jCurrentTimeMillis));
                    z = true;
                }
            }
            if (z) {
                c0483p2.a(c0483p2.e);
                c0483p2.a.a(c0483p2.e);
            }
            if (z2) {
                this.k.e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public X4(Context context, Q4 q4, C0356k0 c0356k0, TimePassedChecker timePassedChecker, C0155c5 c0155c5, C0460o4 c0460o4) {
        this.a = context.getApplicationContext();
        this.b = q4;
        this.i = c0356k0;
        this.r = timePassedChecker;
        xo xoVarF = c0155c5.f();
        this.t = xoVarF;
        this.s = C0441na.k().t();
        We weA = c0155c5.e().a();
        this.c = weA;
        this.v = c0155c5.a(weA);
        Qg qgA = c0155c5.a(this);
        this.k = qgA;
        PublicLogger publicLoggerA = c0155c5.d().a();
        this.m = publicLoggerA;
        this.d = C0441na.k().y();
        C0330j0 c0330j0A = c0356k0.a(q4, publicLoggerA, weA);
        this.h = c0330j0A;
        this.l = c0155c5.a();
        L6 l6B = c0155c5.b(this);
        this.e = l6B;
        C0648vi c0648viD = c0155c5.d(this);
        this.o = C0155c5.b();
        w();
        Rk rkA = C0155c5.a(this, xoVarF, new W4(this));
        this.j = rkA;
        publicLoggerA.info("Read app environment for component %s. Value: %s", q4.toString(), c0330j0A.a().a);
        Jk jkC = c0155c5.c();
        this.u = jkC;
        this.n = c0155c5.a(weA, xoVarF, rkA, l6B, c0330j0A, jkC, c0648viD);
        X8 x8C = C0155c5.c(this);
        this.g = x8C;
        this.f = C0155c5.a(this, x8C);
        this.q = c0155c5.b(weA);
        this.p = c0155c5.a(c0648viD, l6B, qgA, c0460o4, q4, weA);
        l6B.d();
    }

    @Override // io.appmetrica.analytics.impl.Pa, io.appmetrica.analytics.impl.Ql
    public final synchronized void a(C0249fm c0249fm) {
        this.k.a(c0249fm);
        ((C0361k5) this.p).e();
    }

    public final void a(String str) {
        this.c.j(str).b();
    }
}

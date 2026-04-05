package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class Rk {
    public final X4 a;
    public final Qk b;
    public final W4 c;
    public final AbstractC0252g d;
    public final AbstractC0252g e;
    public Dk f;
    public int g = 0;

    public Rk(X4 x4, Qk qk, W4 w4, C0289ha c0289ha, C0732z2 c0732z2) {
        this.a = x4;
        this.c = w4;
        this.d = c0289ha;
        this.e = c0732z2;
        this.b = qk;
    }

    public final synchronized long a() {
        Dk dk;
        dk = this.f;
        return dk == null ? 10000000000L : dk.d - 1;
    }

    public final void b(Dk dk, P5 p5) {
        if (dk.g && dk.d > 0) {
            W4 w4 = this.c;
            P5 p5A = P5.a(p5, EnumC0135bb.EVENT_TYPE_ALIVE);
            Tk tk = new Tk();
            tk.a = dk.d;
            tk.d = dk.c.a;
            long andIncrement = dk.f.getAndIncrement();
            Uk uk = dk.b;
            uk.a(Uk.g, Long.valueOf(dk.f.get()));
            uk.b();
            tk.b = andIncrement;
            tk.c = TimeUnit.MILLISECONDS.toSeconds(Math.max(dk.i - dk.e, dk.j));
            w4.a.n.a(p5A, tk);
            if (dk.g) {
                dk.g = false;
                Uk uk2 = dk.b;
                uk2.a(Uk.i, Boolean.FALSE);
                uk2.b();
            }
        }
        PublicLogger publicLogger = this.a.m;
        int iOrdinal = dk.c.a.ordinal();
        if (iOrdinal == 0) {
            publicLogger.info("Finish foreground session", new Object[0]);
        } else if (iOrdinal == 1) {
            publicLogger.info("Finish background session", new Object[0]);
        }
        synchronized (dk) {
            Uk uk3 = dk.b;
            uk3.getClass();
            uk3.c = new C0238fb();
            uk3.b();
            dk.h = null;
        }
    }

    public final synchronized void c(P5 p5) {
        try {
            if (this.g == 0) {
                Dk dkB = this.d.b();
                if (a(dkB, p5)) {
                    this.f = dkB;
                    this.g = 3;
                } else {
                    Dk dkB2 = this.e.b();
                    if (a(dkB2, p5)) {
                        this.f = dkB2;
                        this.g = 2;
                    } else {
                        this.f = null;
                        this.g = 1;
                    }
                }
            }
            int iA = K7.a(this.g);
            if (iA == 0) {
                this.f = a(p5);
            } else if (iA == 1) {
                b(this.f, p5);
                this.f = a(p5);
            } else if (iA == 2) {
                if (a(this.f, p5)) {
                    Dk dk = this.f;
                    long j = p5.i;
                    dk.i = j;
                    Uk uk = dk.b;
                    uk.a(Uk.d, Long.valueOf(j));
                    uk.b();
                } else {
                    this.f = a(p5);
                }
            }
        } finally {
        }
    }

    public final Dk a(P5 p5) {
        this.a.m.info("Start foreground session", new Object[0]);
        long j = p5.i;
        AbstractC0252g abstractC0252g = this.d;
        Ek ek = new Ek(j, p5.j);
        abstractC0252g.getClass();
        Dk dkA = abstractC0252g.a(ek);
        this.g = 3;
        ((C0361k5) this.a.p).e();
        W4 w4 = this.c;
        w4.a.n.a(P5.a(p5, C0441na.I.i()), a(dkA, j));
        return dkA;
    }

    public static Tk a(Dk dk, long j) {
        Tk tk = new Tk();
        tk.a = dk.d;
        long andIncrement = dk.f.getAndIncrement();
        Uk uk = dk.b;
        uk.a(Uk.g, Long.valueOf(dk.f.get()));
        uk.b();
        tk.b = andIncrement;
        Uk uk2 = dk.b;
        long j2 = j - dk.e;
        dk.j = j2;
        uk2.a(Uk.e, Long.valueOf(j2));
        tk.c = TimeUnit.MILLISECONDS.toSeconds(dk.j);
        tk.d = dk.c.a;
        return tk;
    }

    public final synchronized Dk b(P5 p5) {
        try {
            if (this.g == 0) {
                Dk dkB = this.d.b();
                if (a(dkB, p5)) {
                    this.f = dkB;
                    this.g = 3;
                } else {
                    Dk dkB2 = this.e.b();
                    if (a(dkB2, p5)) {
                        this.f = dkB2;
                        this.g = 2;
                    } else {
                        this.f = null;
                        this.g = 1;
                    }
                }
            }
            if (this.g != 1 && !a(this.f, p5)) {
                this.g = 1;
                this.f = null;
            }
            int iA = K7.a(this.g);
            if (iA == 1) {
                Dk dk = this.f;
                long j = p5.i;
                dk.i = j;
                Uk uk = dk.b;
                uk.a(Uk.d, Long.valueOf(j));
                uk.b();
                return this.f;
            }
            if (iA != 2) {
                this.a.m.info("Start background session", new Object[0]);
                this.g = 2;
                long j2 = p5.i;
                AbstractC0252g abstractC0252g = this.e;
                Ek ek = new Ek(j2, p5.j);
                abstractC0252g.getClass();
                Dk dkA = abstractC0252g.a(ek);
                if (this.a.t.c()) {
                    W4 w4 = this.c;
                    w4.a.n.a(P5.a(p5, C0441na.I.i()), a(dkA, p5.i));
                } else {
                    int i = p5.d;
                    EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
                    if (i == 6145) {
                        W4 w42 = this.c;
                        w42.a.n.a(p5, a(dkA, j2));
                        W4 w43 = this.c;
                        w43.a.n.a(P5.a(p5, C0441na.I.i()), a(dkA, j2));
                    }
                }
                this.f = dkA;
                return dkA;
            }
            return this.f;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(io.appmetrica.analytics.impl.Dk r18, io.appmetrica.analytics.impl.P5 r19) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Rk.a(io.appmetrica.analytics.impl.Dk, io.appmetrica.analytics.impl.P5):boolean");
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.ReferenceHolder;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import java.io.File;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0441na {
    public static volatile C0441na I;
    public volatile M9 C;
    public C0725yk H;
    public final Context a;
    public volatile C0397lg b;
    public volatile E6 c;
    public volatile R2 e;
    public volatile C0425mj f;
    public volatile U g;
    public volatile C0100a2 h;
    public volatile PlatformIdentifiers i;
    public volatile C0595tf j;
    public volatile C0733z3 k;
    public volatile Ze l;
    public volatile Ao m;
    public volatile C0220ej n;
    public volatile Fb o;
    public Al p;
    public volatile C0700xk r;
    public volatile Kb w;
    public volatile C0479on x;
    public volatile C0601tl y;
    public volatile C0643vd z;
    public final C0416ma q = new C0416ma();
    public final Sc s = new Sc();
    public final Uc t = new Uc();
    public final C0301hm u = new C0301hm();
    public final C0221ek v = new C0221ek();
    public final Od A = new Od();
    public final UtilityServiceProvider B = new UtilityServiceProvider();
    public final C0426mk D = new C0426mk();
    public final ReferenceHolder E = new ReferenceHolder();
    public final C0675wk F = new C0675wk();
    public final C0329j G = new C0329j();
    public final C0376kk d = new C0376kk();

    public C0441na(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        if (I == null) {
            synchronized (C0441na.class) {
                try {
                    if (I == null) {
                        I = new C0441na(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
    }

    public static C0441na k() {
        return I;
    }

    public final C0301hm A() {
        return this.u;
    }

    public final C0725yk B() {
        File file;
        C0725yk c0725yk = this.H;
        if (c0725yk == null) {
            synchronized (this) {
                c0725yk = this.H;
                if (c0725yk == null) {
                    Context context = this.a;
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
                        c0725yk = new C0725yk(file);
                        this.H = c0725yk;
                    }
                    file = null;
                    c0725yk = new C0725yk(file);
                    this.H = c0725yk;
                }
            }
        }
        return c0725yk;
    }

    public final C0479on C() {
        C0479on c0479on = this.x;
        if (c0479on == null) {
            synchronized (this) {
                try {
                    c0479on = this.x;
                    if (c0479on == null) {
                        c0479on = new C0479on(this.a);
                        this.x = c0479on;
                    }
                } finally {
                }
            }
        }
        return c0479on;
    }

    public final synchronized Ao D() {
        try {
            if (this.m == null) {
                this.m = new Ao(this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.m;
    }

    public final void E() {
        if (this.j == null) {
            synchronized (this) {
                try {
                    if (this.j == null) {
                        Qm qmA = Pm.a(C0191df.class);
                        Context context = this.a;
                        Rm rm = (Rm) qmA;
                        ProtobufStateStorage<Object> protobufStateStorageA = rm.a(context, rm.a(context));
                        C0191df c0191df = (C0191df) protobufStateStorageA.read();
                        this.j = new C0595tf(this.a, protobufStateStorageA, new C0371kf(), new C0139bf(c0191df), new C0570sf(), new C0345jf(this.a), new C0471of(k().y()), new C0216ef(), c0191df, "[PreloadInfoStorage]");
                    }
                } finally {
                }
            }
        }
    }

    public final C0329j b() {
        return this.G;
    }

    public final U c() {
        U u = this.g;
        if (u == null) {
            synchronized (this) {
                try {
                    u = this.g;
                    if (u == null) {
                        u = new U(this.a, this.d.a(), this.u.b());
                        this.u.a(u);
                        this.g = u;
                    }
                } finally {
                }
            }
        }
        return u;
    }

    public final C0100a2 d() {
        C0100a2 c0100a2 = this.h;
        if (c0100a2 == null) {
            synchronized (this) {
                try {
                    c0100a2 = this.h;
                    if (c0100a2 == null) {
                        c0100a2 = new C0100a2(this.a, AbstractC0126b2.a());
                        this.h = c0100a2;
                    }
                } finally {
                }
            }
        }
        return c0100a2;
    }

    public final C0255g2 e() {
        return l().b;
    }

    public final C0733z3 f() {
        if (this.k == null) {
            synchronized (this) {
                try {
                    if (this.k == null) {
                        Qm qmA = Pm.a(C0558s3.class);
                        Context context = this.a;
                        Rm rm = (Rm) qmA;
                        ProtobufStateStorage<Object> protobufStateStorageA = rm.a(context, rm.a(context));
                        this.k = new C0733z3(this.a, protobufStateStorageA, new A3(), new C0434n3(), new D3(), new Ti(this.a), new B3(y()), new C0459o3(), (C0558s3) protobufStateStorageA.read(), "[ClidsInfoStorage]");
                    }
                } finally {
                }
            }
        }
        return this.k;
    }

    public final Context g() {
        return this.a;
    }

    public final E6 h() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.c = new E6(new D6(y()));
                    }
                } finally {
                }
            }
        }
        return this.c;
    }

    public final M9 i() {
        M9 m9 = this.C;
        if (m9 == null) {
            synchronized (this) {
                try {
                    m9 = this.C;
                    if (m9 == null) {
                        m9 = new M9(this.a);
                        this.C = m9;
                    }
                } finally {
                }
            }
        }
        return m9;
    }

    public final PermissionExtractor j() {
        C0601tl c0601tl = this.y;
        if (c0601tl != null) {
            return c0601tl;
        }
        synchronized (this) {
            try {
                C0601tl c0601tl2 = this.y;
                if (c0601tl2 != null) {
                    return c0601tl2;
                }
                C0601tl c0601tl3 = new C0601tl(p().c.getAskForPermissionStrategy());
                this.y = c0601tl3;
                return c0601tl3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Fb l() {
        Fb fb = this.o;
        if (fb == null) {
            synchronized (this) {
                try {
                    fb = this.o;
                    if (fb == null) {
                        fb = new Fb(new O2(this.a, this.d.a()), new C0255g2());
                        this.o = fb;
                    }
                } finally {
                }
            }
        }
        return fb;
    }

    public final Kb m() {
        Kb mb = this.w;
        if (mb == null) {
            synchronized (this) {
                try {
                    mb = this.w;
                    if (mb == null) {
                        Context context = this.a;
                        LocationClient locationClient = (LocationClient) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.location.internal.LocationClientImpl", LocationClient.class);
                        mb = locationClient == null ? new Mb() : new Lb(context, new Sb(), locationClient);
                        this.w = mb;
                    }
                } finally {
                }
            }
        }
        return mb;
    }

    public final Kb n() {
        return m();
    }

    public final Uc o() {
        return this.t;
    }

    public final C0700xk p() {
        C0700xk c0700xk = this.r;
        if (c0700xk == null) {
            synchronized (this) {
                try {
                    c0700xk = this.r;
                    if (c0700xk == null) {
                        c0700xk = new C0700xk();
                        this.r = c0700xk;
                    }
                } finally {
                }
            }
        }
        return c0700xk;
    }

    public final C0643vd q() {
        C0643vd c0643vd = this.z;
        if (c0643vd == null) {
            synchronized (this) {
                try {
                    c0643vd = this.z;
                    if (c0643vd == null) {
                        c0643vd = new C0643vd(this.a, new no());
                        this.z = c0643vd;
                    }
                } finally {
                }
            }
        }
        return c0643vd;
    }

    public final Od r() {
        return this.A;
    }

    public final PlatformIdentifiers s() {
        PlatformIdentifiers platformIdentifiers = this.i;
        if (platformIdentifiers == null) {
            synchronized (this) {
                try {
                    platformIdentifiers = this.i;
                    if (platformIdentifiers == null) {
                        platformIdentifiers = new PlatformIdentifiers(c(), d());
                        this.i = platformIdentifiers;
                    }
                } finally {
                }
            }
        }
        return platformIdentifiers;
    }

    public final C0595tf t() {
        E();
        return this.j;
    }

    public final C0397lg u() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.b = new C0397lg(this.a, I.D().c);
                    }
                } finally {
                }
            }
        }
        return this.b;
    }

    public final C0220ej v() {
        C0220ej c0220ej = this.n;
        if (c0220ej == null) {
            synchronized (this) {
                try {
                    c0220ej = this.n;
                    if (c0220ej == null) {
                        c0220ej = new C0220ej(this.a);
                        this.n = c0220ej;
                    }
                } finally {
                }
            }
        }
        return c0220ej;
    }

    public final C0376kk w() {
        return this.d;
    }

    public final C0675wk x() {
        return this.F;
    }

    public final Ze y() {
        if (this.l == null) {
            synchronized (this) {
                try {
                    if (this.l == null) {
                        this.l = new Ze(B().d(this.a));
                    }
                } finally {
                }
            }
        }
        return this.l;
    }

    public final synchronized K2 z() {
        try {
            if (this.p == null) {
                Al al = new Al(this.a);
                this.p = al;
                this.u.a(al);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.p;
    }

    public final WaitForActivationDelayBarrier a() {
        return this.B.getActivationBarrier();
    }
}

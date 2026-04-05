package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0155c5 {
    public final C0103a5 a;
    public final C0129b5 b;
    protected final Context c;
    public final Q4 d;
    public final C0460o4 e;
    public final V4 f;
    protected final C0249fm g;
    public final InterfaceC0296hh h;
    public final H8 i;
    public final ICommonExecutor j;
    public final Fb k;
    public final InterfaceC0564s9 l;
    public final int m;

    public C0155c5(Context context, Q4 q4, C0460o4 c0460o4, V4 v4, C0249fm c0249fm, InterfaceC0296hh interfaceC0296hh, ICommonExecutor iCommonExecutor, int i, Fb fb, InterfaceC0564s9 interfaceC0564s9) {
        this(context, q4, c0460o4, v4, c0249fm, interfaceC0296hh, iCommonExecutor, new H8(), i, new C0103a5(c0460o4.a), new C0129b5(context, q4), fb, interfaceC0564s9);
    }

    public static X8 c(X4 x4) {
        return new X8(x4);
    }

    public final M8 a() {
        Context context = this.c;
        Q4 q4 = this.d;
        return new M8(new R8(context, q4), this.m);
    }

    public final L6 b(X4 x4) {
        return new L6(x4, C0441na.I.B().c(this.c, this.d), new H6(x4.c()), new C0234f7());
    }

    public final C0103a5 d() {
        return this.a;
    }

    public final C0129b5 e() {
        return this.b;
    }

    public final xo f() {
        xo xoVar;
        Bo c0134ba;
        Ao aoD = C0441na.I.D();
        Q4 q4 = this.d;
        synchronized (aoD) {
            try {
                String strValueOf = String.valueOf(q4);
                LinkedHashMap linkedHashMap = aoD.b;
                Object xoVar2 = linkedHashMap.get(strValueOf);
                if (xoVar2 == null) {
                    We we = new We(C0441na.I.B().b(aoD.a, q4));
                    if (q4.d()) {
                        String str = "appmetrica_vital_" + q4.b + ".dat";
                        c0134ba = new C0258g5(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(str, new C0134ba(aoD.a, str)), TuplesKt.to("appmetrica_vital_main.dat", new C0134ba(aoD.a, "appmetrica_vital_main.dat"))}));
                    } else {
                        c0134ba = new C0134ba(aoD.a, "appmetrica_vital_" + q4.b + ".dat");
                    }
                    xoVar2 = new xo(we, c0134ba, strValueOf);
                    linkedHashMap.put(strValueOf, xoVar2);
                }
                xoVar = (xo) xoVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xoVar;
    }

    public C0155c5(Context context, Q4 q4, C0460o4 c0460o4, V4 v4, C0249fm c0249fm, InterfaceC0296hh interfaceC0296hh, ICommonExecutor iCommonExecutor, H8 h8, int i, C0103a5 c0103a5, C0129b5 c0129b5, Fb fb, InterfaceC0564s9 interfaceC0564s9) {
        this.c = context;
        this.d = q4;
        this.e = c0460o4;
        this.f = v4;
        this.g = c0249fm;
        this.h = interfaceC0296hh;
        this.j = iCommonExecutor;
        this.i = h8;
        this.m = i;
        this.a = c0103a5;
        this.b = c0129b5;
        this.k = fb;
        this.l = interfaceC0564s9;
    }

    public final Jk c() {
        return new Jk(this.c, this.d);
    }

    public final C0648vi d(X4 x4) {
        C0648vi c0648vi = new C0648vi(x4, this.f.a(), this.j);
        Fb fb = this.k;
        synchronized (fb) {
            fb.c.add(c0648vi);
        }
        return c0648vi;
    }

    public final Qg a(X4 x4) {
        return new Qg(new C0321ih(x4, this.h, new C3()), this.g, new C0244fh(this.e));
    }

    public static Rk a(X4 x4, xo xoVar, W4 w4) {
        Qk qk = new Qk(xoVar);
        return new Rk(x4, qk, w4, new C0289ha(x4, qk, new Uk(x4.h(), C0289ha.g), AbstractC0681x1.a(), new SystemTimeProvider()), new C0732z2(x4, qk, new Uk(x4.h(), C0732z2.g), AbstractC0681x1.a(), new SystemTimeProvider()));
    }

    public static S4 b() {
        return new S4();
    }

    public final C0409m3 b(We we) {
        Context context = this.c;
        return new C0409m3(context, we, context.getPackageName(), new SafePackageManager());
    }

    public final C0365k9 a(We we, xo xoVar, Rk rk, L6 l6, C0330j0 c0330j0, Jk jk, C0648vi c0648vi) {
        return new C0365k9(we, xoVar, rk, l6, c0330j0, this.i, jk, this.m, new Z4(c0648vi), new SystemTimeProvider());
    }

    public static C0598ti a(X4 x4, X8 x8) {
        return new C0598ti(x8, x4);
    }

    public InterfaceC0515q9 a(InterfaceC0639v9 interfaceC0639v9, L6 l6, Qg qg, C0460o4 c0460o4, Q4 q4, We we) {
        return this.l.a(interfaceC0639v9, l6, qg, c0460o4, q4, we).a();
    }

    public final C0483p2 a(We we) {
        return new C0483p2(this.d, we);
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.executors.SynchronizedBlockingExecutor;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.FinalConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class Am {
    public final Bm a;
    public volatile NetworkTask b;

    public Am(Bm bm) {
        this.a = bm;
    }

    public final Context b() {
        return this.a.a;
    }

    public final synchronized NetworkTask c() {
        NetworkTask networkTask;
        try {
            if (g()) {
                networkTask = this.b;
                if (networkTask == null || networkTask.isRemoved()) {
                    C0146bm c0146bmD = d();
                    Vd vd = Vd.a;
                    Xl xl = new Xl(new C0267ge(), C0441na.I.p());
                    FinalConfigProvider finalConfigProvider = new FinalConfigProvider(c0146bmD);
                    networkTask = new NetworkTask(new SynchronizedBlockingExecutor(), new C0486p5(this.a.a), new AllHostsExponentialBackoffPolicy(Vd.a.a(Td.STARTUP)), new C0727ym(this, new Rl(), new FullUrlFormer(xl, finalConfigProvider), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), finalConfigProvider), CollectionsKt.emptyList(), Vd.c);
                    this.b = networkTask;
                }
            } else {
                networkTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return networkTask;
    }

    public final C0146bm d() {
        return (C0146bm) this.a.l.a();
    }

    public final C0249fm e() {
        C0249fm c0249fm;
        Il il = this.a.l;
        synchronized (il) {
            c0249fm = il.c.a;
        }
        return c0249fm;
    }

    public final void f() {
        C0249fm c0249fm;
        Il il = this.a.l;
        synchronized (il) {
            c0249fm = il.c.a;
        }
        C0352jm c0352jm = c0249fm.c;
        C0326im c0326imA = c0352jm.a(c0352jm.m);
        String strA = c0249fm.a;
        String str = c0249fm.b;
        po poVar = this.a.n;
        String str2 = c0249fm.d;
        poVar.getClass();
        if (!po.a(str2)) {
            c0326imA.a = this.a.m.a().id;
        }
        String str3 = c0249fm.a;
        if (str3 == null || str3.length() == 0) {
            strA = this.a.h.a();
            str = "";
        }
        List<String> list = this.a.c.e;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        c0326imA.g = list;
        C0249fm c0249fm2 = new C0249fm(strA, str, new C0352jm(c0326imA));
        b(c0249fm2);
        a(c0249fm2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[PHI: r3
      0x006a: PHI (r3v4 boolean) = (r3v3 boolean), (r3v7 boolean), (r3v7 boolean) binds: [B:18:0x0033, B:27:0x0065, B:28:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean g() {
        /*
            r7 = this;
            r0 = 1
            monitor-enter(r7)
            io.appmetrica.analytics.impl.na r1 = io.appmetrica.analytics.impl.C0441na.I     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.E6 r1 = r1.h()     // Catch: java.lang.Throwable -> L30
            boolean r1 = r1.isRestrictedForSdk()     // Catch: java.lang.Throwable -> L30
            r2 = 0
            if (r1 == 0) goto L11
            monitor-exit(r7)
            return r2
        L11:
            io.appmetrica.analytics.impl.fm r1 = r7.e()     // Catch: java.lang.Throwable -> L30
            java.util.Set r3 = io.appmetrica.analytics.impl.AbstractC0172cm.a     // Catch: java.lang.Throwable -> L30
            boolean r3 = r1.w     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L32
            long r3 = r1.o     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.Cm r5 = r1.z     // Catch: java.lang.Throwable -> L30
            int r5 = r5.a     // Catch: java.lang.Throwable -> L30
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L30
            long r3 = r3 + r5
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r5 = io.appmetrica.analytics.impl.AbstractC0172cm.b     // Catch: java.lang.Throwable -> L30
            long r5 = r5.currentTimeSeconds()     // Catch: java.lang.Throwable -> L30
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L32
        L2e:
            r3 = r2
            goto L33
        L30:
            r0 = move-exception
            goto L6d
        L32:
            r3 = r0
        L33:
            if (r3 != 0) goto L6a
            java.lang.String r3 = r1.d     // Catch: java.lang.Throwable -> L30
            boolean r3 = io.appmetrica.analytics.impl.AbstractC0172cm.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L4e
            java.lang.String r3 = r1.a     // Catch: java.lang.Throwable -> L30
            boolean r3 = io.appmetrica.analytics.impl.AbstractC0172cm.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L4e
            java.lang.String r3 = r1.b     // Catch: java.lang.Throwable -> L30
            boolean r3 = io.appmetrica.analytics.impl.AbstractC0172cm.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L4e
            r2 = r0
        L4e:
            r3 = r2 ^ 1
            io.appmetrica.analytics.impl.Bm r4 = r7.a     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.C3 r4 = r4.k     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.bm r5 = r7.d()     // Catch: java.lang.Throwable -> L30
            java.util.Map r5 = r5.h     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.Bm r6 = r7.a     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.z3 r6 = r6.j     // Catch: java.lang.Throwable -> L30
            r4.getClass()     // Catch: java.lang.Throwable -> L30
            boolean r1 = io.appmetrica.analytics.impl.C3.a(r5, r1, r6)     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L6a
            if (r1 != 0) goto L6a
            goto L6b
        L6a:
            r0 = r3
        L6b:
            monitor-exit(r7)
            return r0
        L6d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L30
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Am.g():boolean");
    }

    public final synchronized void h() {
        this.b = null;
    }

    public final Q4 a() {
        return this.a.f;
    }

    public final synchronized void b(C0249fm c0249fm) {
        this.a.l.a(c0249fm);
        C0223em c0223em = this.a.g;
        c0223em.b.a(c0249fm.a);
        c0223em.b.b(c0249fm.b);
        c0223em.a.save(c0249fm.c);
        this.a.e.a(c0249fm);
    }

    public final synchronized boolean a(List<String> list, Map<String, String> map) {
        return !AbstractC0172cm.a(e(), list, map, new C0752zm(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0249fm a(io.appmetrica.analytics.impl.C0198dm r9, io.appmetrica.analytics.impl.C0146bm r10, long r11) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Am.a(io.appmetrica.analytics.impl.dm, io.appmetrica.analytics.impl.bm, long):io.appmetrica.analytics.impl.fm");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: all -> 0x0032, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:14:0x0037, B:16:0x003e), top: B:23:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.C0198dm r4, io.appmetrica.analytics.impl.C0146bm r5, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r6) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = io.appmetrica.analytics.impl.lo.a(r6)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L34
            java.lang.String r0 = "Date"
            java.lang.Object r6 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.getFromMapIgnoreCase(r6, r0)     // Catch: java.lang.Throwable -> L32
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L32
            boolean r0 = io.appmetrica.analytics.impl.lo.a(r6)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L34
            r0 = 0
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L34
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L34
            java.lang.String r1 = "E, d MMM yyyy HH:mm:ss z"
            java.util.Locale r2 = java.util.Locale.US     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L34
            java.util.Date r6 = r0.parse(r6)     // Catch: java.lang.Throwable -> L34
            long r0 = r6.getTime()     // Catch: java.lang.Throwable -> L34
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L34
            goto L35
        L32:
            r4 = move-exception
            goto L56
        L34:
            r6 = 0
        L35:
            if (r6 == 0) goto L3c
            long r0 = r6.longValue()     // Catch: java.lang.Throwable -> L32
            goto L3e
        L3c:
            r0 = 0
        L3e:
            java.lang.Long r6 = r4.l     // Catch: java.lang.Throwable -> L32
            io.appmetrica.analytics.impl.Xj r2 = io.appmetrica.analytics.impl.Wj.a     // Catch: java.lang.Throwable -> L32
            r2.a(r0, r6)     // Catch: java.lang.Throwable -> L32
            io.appmetrica.analytics.impl.fm r4 = r3.a(r4, r5, r0)     // Catch: java.lang.Throwable -> L32
            r3.h()     // Catch: java.lang.Throwable -> L32
            r3.b(r4)     // Catch: java.lang.Throwable -> L32
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L32
            monitor-exit(r3)
            r3.a(r4)
            return
        L56:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Am.a(io.appmetrica.analytics.impl.dm, io.appmetrica.analytics.impl.bm, java.util.Map):void");
    }

    public final void a(C0249fm c0249fm) {
        ArrayList arrayList;
        Bm bm = this.a;
        Fl fl = bm.d;
        String str = bm.b;
        synchronized (fl.a.b) {
            try {
                Hl hl = fl.a;
                hl.c = c0249fm;
                Collection collection = (Collection) hl.a.a.get(str);
                if (collection == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(collection);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Ql) it.next()).a(c0249fm);
        }
    }

    public final void a(Jl jl) {
        synchronized (this) {
            this.b = null;
        }
        Bm bm = this.a;
        bm.d.a(bm.f.a, jl, e());
    }

    public final synchronized void a(Zl zl) {
        try {
            this.a.l.a(zl);
            C0146bm c0146bmD = d();
            if (c0146bmD.k) {
                List list = c0146bmD.j;
                if (list != null && !list.isEmpty()) {
                    if (!lo.a(list, c0146bmD.e)) {
                        C0249fm c0249fmE = e();
                        C0352jm c0352jm = c0249fmE.c;
                        C0326im c0326imA = c0352jm.a(c0352jm.m);
                        String str = c0249fmE.a;
                        String str2 = c0249fmE.b;
                        c0326imA.g = list;
                        C0249fm c0249fm = new C0249fm(str, str2, new C0352jm(c0326imA));
                        b(c0249fm);
                        a(c0249fm);
                    }
                } else {
                    if (c0146bmD.e != null && (!r5.isEmpty())) {
                        C0249fm c0249fmE2 = e();
                        C0352jm c0352jm2 = c0249fmE2.c;
                        C0326im c0326imA2 = c0352jm2.a(c0352jm2.m);
                        String str3 = c0249fmE2.a;
                        String str4 = c0249fmE2.b;
                        c0326imA2.g = null;
                        C0249fm c0249fm2 = new C0249fm(str3, str4, new C0352jm(c0326imA2));
                        b(c0249fm2);
                        a(c0249fm2);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0361k5 implements InterfaceC0515q9 {
    public final InterfaceC0639v9 a;
    public final List b;
    public final List c;
    public final AtomicBoolean d;

    public C0361k5(InterfaceC0639v9 interfaceC0639v9, List<? extends F8> list, List<? extends F8> list2, Q4 q4) {
        this.a = interfaceC0639v9;
        this.b = list;
        this.c = list2;
        Objects.toString(q4);
        this.d = new AtomicBoolean(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            r2 = this;
            java.util.List r0 = r2.c
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L26
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lf
            goto L26
        Lf:
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            io.appmetrica.analytics.impl.F8 r1 = (io.appmetrica.analytics.impl.F8) r1
            boolean r1 = r1.b()
            if (r1 != 0) goto L13
            goto L4d
        L26:
            java.util.List r0 = r2.b
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L4d
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L35
            goto L4d
        L35:
            java.util.Iterator r0 = r0.iterator()
        L39:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4d
            java.lang.Object r1 = r0.next()
            io.appmetrica.analytics.impl.F8 r1 = (io.appmetrica.analytics.impl.F8) r1
            boolean r1 = r1.b()
            if (r1 == 0) goto L39
            r0 = 1
            goto L4e
        L4d:
            r0 = 0
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0361k5.a():boolean");
    }

    public final void b() {
        this.d.set(false);
    }

    public final void c() {
        this.d.set(true);
    }

    public final void d() {
        if (this.d.get()) {
            List list = this.c;
            if (!list.isEmpty() && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((F8) it.next()).b()) {
                        return;
                    }
                }
            }
            ((C0404ln) this.a).c();
        }
    }

    public final void e() {
        if (this.d.get() && a()) {
            ((C0404ln) this.a).c();
        }
    }

    public final void f() {
        if (this.d.get() && a()) {
            ((C0404ln) this.a).b();
        }
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0154c4 {
    public final C0105a7 a;
    public C0566sb b;
    public C0591tb c;
    public Zb d;

    public C0154c4(File file) {
        this.a = new C0105a7(file);
    }

    public final synchronized Ha a(Context context) {
        C0591tb c0591tb;
        c0591tb = this.c;
        if (c0591tb == null) {
            c0591tb = new C0591tb(c(context));
            this.c = c0591tb;
        }
        return c0591tb;
    }

    public final synchronized Ha b(Context context) {
        return c(context);
    }

    public final Ha c(Context context) {
        Zb zb;
        C0566sb c0566sb = this.b;
        if (c0566sb == null) {
            synchronized (this) {
                zb = this.d;
                if (zb == null) {
                    C0105a7 c0105a7 = this.a;
                    String strA = new Z6(c0105a7.a, c0105a7.b, true).a(context, new N3());
                    M6 m6 = AbstractC0660w5.c;
                    m6.getClass();
                    HashMap map = new HashMap();
                    map.put("preferences", InterfaceC0585t5.a);
                    C0302hn c0302hn = m6.c;
                    W6 w6 = m6.a;
                    S6 s6 = w6.c;
                    T6 t6 = w6.d;
                    C0491pa c0491pa = new C0491pa(false);
                    c0491pa.a(112, new O3());
                    C0379kn c0379kn = new C0379kn("service database", map);
                    c0302hn.getClass();
                    zb = new Zb(context, strA, new Y9(strA), new C0327in(s6, t6, c0491pa, c0379kn));
                    this.d = zb;
                }
            }
            c0566sb = new C0566sb(zb);
            this.b = c0566sb;
        }
        return c0566sb;
    }
}

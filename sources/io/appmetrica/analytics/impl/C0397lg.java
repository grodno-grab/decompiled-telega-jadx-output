package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0397lg {
    public final HashSet a = new HashSet();
    public C0447ng b;
    public boolean c;
    public final wo d;
    public final Context e;

    public C0397lg(Context context, wo woVar) {
        this.e = context;
        this.d = woVar;
        this.b = woVar.b();
        this.c = woVar.c();
    }

    public final void a() {
        if (this.c) {
            return;
        }
        Context context = this.e;
        Oa oaA = C0646vg.a(context, C0441na.I.d.a());
        InterfaceC0571sg interfaceC0571sg = (InterfaceC0571sg) new C0217eg(this, new C0646vg(oaA), new C0740za(context), new C0671wg(context)).f.getValue();
        try {
            oaA.a(interfaceC0571sg);
        } catch (Throwable th) {
            interfaceC0571sg.a(th);
        }
    }

    public final synchronized void a(C0497pg c0497pg) {
        this.a.add(c0497pg);
        if (this.c) {
            c0497pg.a(this.b);
        }
    }

    public final synchronized void a(C0447ng c0447ng) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((C0497pg) it.next()).a(c0447ng);
        }
    }
}

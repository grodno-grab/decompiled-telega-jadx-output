package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class Hl {
    public final C0491pa a = new C0491pa();
    public final HashMap b = new HashMap();
    public C0249fm c = null;
    public final Fl d = new Fl(this);

    public static final Hl a() {
        return Gl.a;
    }

    public final Am a(Context context, Q4 q4, Zl zl) {
        Am am = (Am) this.b.get(q4.a);
        boolean z = true;
        if (am == null) {
            synchronized (this.b) {
                try {
                    am = (Am) this.b.get(q4.a);
                    if (am == null) {
                        am = new Am(new Bm(context, q4.a, zl, this.d));
                        am.f();
                        this.b.put(q4.a, am);
                        z = false;
                    }
                } finally {
                }
            }
        }
        if (z) {
            am.a(zl);
        }
        return am;
    }

    public final void a(Q4 q4, Ql ql) {
        synchronized (this.b) {
            try {
                this.a.a(q4.a, ql);
                C0249fm c0249fm = this.c;
                if (c0249fm != null) {
                    ql.a(c0249fm);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

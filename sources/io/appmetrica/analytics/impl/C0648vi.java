package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0648vi extends C0404ln {
    public final RunnableC0623ui d;
    public final ICommonExecutor e;

    public C0648vi(X4 x4, Kl kl, ICommonExecutor iCommonExecutor) {
        super(x4, kl);
        this.d = new RunnableC0623ui(this);
        this.e = iCommonExecutor;
    }

    @Override // io.appmetrica.analytics.impl.C0404ln
    public final void a() {
        this.e.remove(this.d);
    }

    @Override // io.appmetrica.analytics.impl.C0404ln
    public final void f() {
        this.b.a();
        C0373kh c0373kh = (C0373kh) ((X4) this.a).k.a();
        if (c0373kh.k.a(c0373kh.j)) {
            String str = c0373kh.m;
            if (TextUtils.isEmpty(str) || "-1".equals(str)) {
                return;
            }
            try {
                a(Vd.a((X4) this.a));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.C0404ln
    public final void g() {
        this.e.executeDelayed(this.d, TimeUnit.SECONDS.toMillis(1L));
    }

    public final void h() {
        if (this.c.get()) {
            return;
        }
        this.e.remove(this.d);
        if (((C0373kh) ((X4) this.a).k.a()).g > 0) {
            this.e.executeDelayed(this.d, TimeUnit.SECONDS.toMillis(((C0373kh) ((X4) this.a).k.a()).g));
        }
    }
}

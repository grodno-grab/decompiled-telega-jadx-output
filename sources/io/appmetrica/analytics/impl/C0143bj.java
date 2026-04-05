package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0143bj implements InterfaceC0380l {
    public Ve a;
    public ScreenInfo b;
    public boolean c;
    public boolean d;
    public final C0117aj e = new C0117aj();
    public WeakReference f = new WeakReference(null);

    public final synchronized void a(Activity activity) {
        this.f = new WeakReference(activity);
        if (!this.d) {
            this.b = a((Context) activity).p();
            this.c = a((Context) activity).t();
            this.d = true;
        }
        if (this.b == null) {
            c(activity);
        }
    }

    public final synchronized ScreenInfo b(Context context) {
        try {
            if (!this.d) {
                this.b = a(context).p();
                this.c = a(context).t();
                this.d = true;
            }
            c((Context) this.f.get());
            if (this.b == null) {
                if (!AndroidUtils.isApiAchieved(30)) {
                    c(context);
                } else if (!this.c) {
                    c(context);
                    this.c = true;
                    a(context).v();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public final void c(Context context) {
        if (context != null) {
            this.e.getClass();
            ScreenInfo screenInfoA = C0117aj.a(context);
            if (screenInfoA == null || Intrinsics.areEqual(screenInfoA, this.b)) {
                return;
            }
            this.b = screenInfoA;
            a(context).a(this.b);
        }
    }

    public final Ve a(Context context) {
        if (this.a == null) {
            this.a = new Ve(C0128b4.l().c(context).a(context));
        }
        Ve ve = this.a;
        Intrinsics.checkNotNull(ve);
        return ve;
    }

    public final void a(Ve ve) {
        this.a = ve;
    }
}

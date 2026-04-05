package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0723yi implements InterfaceC0196dk {
    public static final C0698xi e = new C0698xi();
    public static final long f;
    public static final long g;
    public final C0481p0 a;
    public final Yj b;
    public final TimeProvider c;
    public final ICommonExecutor d;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f = timeUnit.toMillis(1L);
        g = timeUnit.toMillis(4L);
    }

    public C0723yi(C0481p0 c0481p0, Yj yj, TimeProvider timeProvider) {
        this.a = c0481p0;
        this.b = yj;
        this.c = timeProvider;
        this.d = C0128b4.l().g().b();
    }

    public final void a(C0647vh c0647vh) {
        Callable pg;
        ICommonExecutor iCommonExecutor = this.d;
        if (c0647vh.b) {
            Yj yj = this.b;
            pg = new C0156c6(yj.a, yj.b, yj.c, c0647vh);
        } else {
            Yj yj2 = this.b;
            pg = new Pg(yj2.b, yj2.c, c0647vh);
        }
        iCommonExecutor.submit(pg);
    }

    public final void b(C0647vh c0647vh) {
        long jUptimeMillis = this.c.uptimeMillis();
        Yj yj = this.b;
        C0156c6 c0156c6 = new C0156c6(yj.a, yj.b, yj.c, c0647vh);
        long j = Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper()) ? f : g;
        if (this.a.a()) {
            try {
                this.d.submit(c0156c6).get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
        }
        if (c0156c6.c) {
            return;
        }
        try {
            c0156c6.a();
            Thread.sleep(Math.max(0L, j - (this.c.uptimeMillis() - jUptimeMillis)));
        } catch (Throwable unused2) {
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0196dk
    public final void reportData(int i, Bundle bundle) {
        ICommonExecutor iCommonExecutor = this.d;
        Yj yj = this.b;
        iCommonExecutor.submit(new Nn(yj.b, yj.c, i, bundle));
    }

    public C0723yi(C0481p0 c0481p0, Yj yj) {
        this(c0481p0, yj, new SystemTimeProvider());
    }

    public final void a(Bf bf) {
        ICommonExecutor iCommonExecutor = this.d;
        Yj yj = this.b;
        iCommonExecutor.submit(new C0544re(yj.b, yj.c, bf));
    }

    public final void b(Bf bf) {
        ICommonExecutor iCommonExecutor = this.d;
        Yj yj = this.b;
        iCommonExecutor.submit(new Ei(yj.b, yj.c, bf));
    }
}

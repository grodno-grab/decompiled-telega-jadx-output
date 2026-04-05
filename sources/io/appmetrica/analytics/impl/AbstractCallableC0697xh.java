package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractCallableC0697xh implements Callable {
    public static final C0672wh d = new C0672wh();
    public final C0481p0 a;
    public final Zk b;
    public boolean c;

    public AbstractCallableC0697xh(C0481p0 c0481p0, Zk zk) {
        this.a = c0481p0;
        this.b = zk;
    }

    public abstract void a(IAppMetricaService iAppMetricaService);

    public void a(Throwable th) {
    }

    public final C0481p0 b() {
        return this.a;
    }

    public boolean c() {
        C0481p0 c0481p0 = this.a;
        synchronized (c0481p0) {
            try {
                if (c0481p0.d == null) {
                    c0481p0.e = new CountDownLatch(1);
                    Intent intentA = c0481p0.h.a(c0481p0.a);
                    try {
                        c0481p0.g.b(c0481p0.a);
                        c0481p0.a.bindService(intentA, c0481p0.j, 1);
                    } catch (Throwable unused) {
                    }
                }
            } finally {
            }
        }
        this.a.a(5000L);
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        a();
        return Unit.INSTANCE;
    }

    public final boolean d() {
        return this.c;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public void a() {
        IAppMetricaService iAppMetricaService;
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            int i = 0;
            do {
                C0481p0 c0481p0 = this.a;
                synchronized (c0481p0) {
                    iAppMetricaService = c0481p0.d;
                }
                if (iAppMetricaService != null) {
                    try {
                        a(iAppMetricaService);
                        Zk zk = this.b;
                        if (zk != null && !((C0322ii) zk).a()) {
                            return;
                        }
                        this.a.c();
                        return;
                    } catch (RemoteException unused) {
                    }
                }
                i++;
                if (!c() || O1.e.get()) {
                    return;
                }
            } while (i < 3);
        } catch (Throwable th) {
            a(th);
        }
    }
}

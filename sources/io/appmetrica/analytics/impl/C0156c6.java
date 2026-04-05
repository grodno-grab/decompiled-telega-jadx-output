package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ServiceInfo;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.internal.AppMetricaService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0156c6 extends Pg {
    public final Context f;
    public final C0647vh g;
    public final C0536r6 h;
    public final K1 i;
    public final C0437n6 j;

    public C0156c6(Context context, C0481p0 c0481p0, Zk zk, C0647vh c0647vh) {
        super(c0481p0, zk, c0647vh);
        this.f = context;
        this.g = c0647vh;
        this.h = C0128b4.l().i();
        this.i = C0128b4.l().f();
        this.j = new C0437n6(context);
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh
    public final synchronized void a() {
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            String strA = this.h.a.a();
            K1 k1 = this.i;
            Context context = this.f;
            k1.getClass();
            ServiceInfo serviceInfo = PackageManagerUtils.getServiceInfo(context, AppMetricaService.class);
            if (Intrinsics.areEqual(strA, serviceInfo != null ? serviceInfo.processName : null)) {
                this.j.a(this.g);
            } else {
                this.a.c();
                this.c = false;
                super.a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh
    public final boolean c() {
        this.j.a(this.g);
        return false;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        a();
        return Unit.INSTANCE;
    }
}

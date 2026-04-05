package io.appmetrica.analytics.impl;

import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: loaded from: classes4.dex */
public class Pg extends AbstractCallableC0697xh {
    public final C0647vh e;

    public Pg(C0481p0 c0481p0, Zk zk, C0647vh c0647vh) {
        super(c0481p0, zk);
        this.e = c0647vh;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh
    public final void a(Throwable th) {
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh
    public final void a(IAppMetricaService iAppMetricaService) throws RemoteException {
        C0647vh c0647vh = this.e;
        iAppMetricaService.reportData(c0647vh.c, c0647vh.a.d(c0647vh.e.c()));
    }
}

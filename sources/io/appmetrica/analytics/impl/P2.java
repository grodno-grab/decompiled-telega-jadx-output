package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeChangeListener;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class P2 extends SafeRunnable {
    public final /* synthetic */ BatteryInfo a;
    public final /* synthetic */ Q2 b;

    public P2(Q2 q2, BatteryInfo batteryInfo) {
        this.b = q2;
        this.a = batteryInfo;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        R2 r2 = this.b.a;
        ChargeType chargeType = this.a.chargeType;
        ChargeType chargeType2 = R2.d;
        synchronized (r2) {
            Iterator it = r2.c.iterator();
            while (it.hasNext()) {
                ((ChargeTypeChangeListener) it.next()).onChargeTypeChanged(chargeType);
            }
        }
    }
}

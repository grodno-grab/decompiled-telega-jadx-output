package io.appmetrica.analytics.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0582t2 extends BroadcastReceiver {
    public final BiConsumer a;
    public final ICommonExecutor b;

    public C0582t2(N2 n2, ICommonExecutor iCommonExecutor) {
        this.a = n2;
        this.b = iCommonExecutor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.b.execute(new RunnableC0557s2(this, context, intent));
    }
}

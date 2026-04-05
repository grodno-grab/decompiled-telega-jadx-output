package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0382l1 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0382l1(C0581t1 c0581t1, List list) {
        this.b = c0581t1;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportAnr(CollectionUtils.getMapFromList(this.a));
    }
}

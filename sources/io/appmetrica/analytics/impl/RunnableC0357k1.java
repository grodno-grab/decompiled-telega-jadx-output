package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0357k1 implements Runnable {
    public final /* synthetic */ ExternalAttribution a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0357k1(C0581t1 c0581t1, ExternalAttribution externalAttribution) {
        this.b = c0581t1;
        this.a = externalAttribution;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).a(this.a);
    }
}

package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class In {
    public static long a() {
        long j;
        Xj xj = Wj.a;
        synchronized (xj) {
            j = xj.a;
        }
        return j;
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0205e4 {
    public final SystemTimeProvider a;

    public C0205e4() {
        this(new SystemTimeProvider());
    }

    public final void a() {
        this.a.elapsedRealtime();
    }

    public C0205e4(SystemTimeProvider systemTimeProvider) {
        this.a = systemTimeProvider;
    }
}

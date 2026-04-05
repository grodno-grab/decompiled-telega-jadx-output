package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0191df implements Q7 {
    public final C0521qf a;
    public final List<C0165cf> b;

    public C0191df(C0521qf c0521qf, List<C0165cf> list) {
        this.a = c0521qf;
        this.b = list;
    }

    @Override // io.appmetrica.analytics.impl.Q7
    public final List<C0165cf> a() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.impl.Q7
    public final Object b() {
        return this.a;
    }

    public final C0521qf c() {
        return this.a;
    }

    public final String toString() {
        return "PreloadInfoData{chosenPreloadInfo=" + this.a + ", candidates=" + this.b + '}';
    }
}

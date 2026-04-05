package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Ij implements Qa {
    public final /* synthetic */ Map a;

    public Ij(Map map) {
        this.a = map;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportAnr(this.a);
    }
}

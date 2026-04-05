package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Pj implements Qa {
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;

    public Pj(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportEvent(this.a, this.b);
    }
}

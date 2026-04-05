package io.appmetrica.analytics.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class H4 implements X6 {
    public final String a;
    public final String b;

    public H4(Q4 q4) {
        this.a = String.format("component_%s.db", Arrays.copyOf(new Object[]{q4.d() ? "main" : q4.b()}, 1));
        this.b = "db_metrica_" + q4;
    }

    @Override // io.appmetrica.analytics.impl.X6
    public final String a() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.impl.X6
    public final String b() {
        return this.a;
    }
}

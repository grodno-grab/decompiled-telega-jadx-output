package io.appmetrica.analytics.impl;

import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class Yd implements so {
    public final String a;

    public Yd(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Collection<Object> collection) {
        if (!lo.a((Collection) collection)) {
            return new qo(this, true, "");
        }
        return new qo(this, false, this.a + " is null or empty.");
    }
}

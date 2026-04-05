package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0138be implements so {
    public final String a;

    public C0138be(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Object obj) {
        if (obj != null) {
            return new qo(this, true, "");
        }
        return new qo(this, false, this.a + " is null.");
    }

    public final String a() {
        return this.a;
    }
}

package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0300hl implements so {
    public final C0730z0 a;

    public C0300hl(C0730z0 c0730z0) {
        this.a = c0730z0;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Void r3) {
        this.a.getClass();
        return C0730z0.a() ? new qo(this, true, "") : new qo(this, false, "AppMetrica isn't initialized. Use AppMetrica#activate(android.content.Context, String) method to activate.");
    }

    public final qo a() {
        return a((Void) null);
    }
}

package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class A3 extends R7 {
    @Override // io.appmetrica.analytics.impl.R7
    public final boolean a(C0533r3 c0533r3, C0533r3 c0533r32) {
        if (!lo.a(c0533r32.a)) {
            if (lo.a(c0533r3.a)) {
                return false;
            }
            S7 s7 = c0533r3.b;
            if (s7 == S7.c) {
                if (((Number) this.a.a(s7)).intValue() < ((Number) this.a.a(c0533r32.b)).intValue()) {
                    return false;
                }
            } else if (((Number) this.a.a(s7)).intValue() <= ((Number) this.a.a(c0533r32.b)).intValue()) {
                return false;
            }
        }
        return true;
    }
}

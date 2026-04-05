package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0309i4 {
    public static InterfaceC0257g4 a(P3 p3) {
        switch (AbstractC0283h4.a[p3.e.ordinal()]) {
            case 1:
                return new C0110ac();
            case 2:
                return new C0323ij();
            case 3:
                return new C0400lj();
            case 4:
                return new Ch(new Eh());
            case 5:
                return new Ch(new Uj());
            case 6:
                return new C0393lc();
            case 7:
                return new C0393lc();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

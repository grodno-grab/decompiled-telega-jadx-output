package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class U4 extends T4 {
    public U4(X4 x4) {
        super(x4);
    }

    @Override // io.appmetrica.analytics.impl.T4
    public final boolean b(int i) {
        return i < 113;
    }

    @Override // io.appmetrica.analytics.impl.T4
    public final void c() {
        We we = this.a.c;
        try {
            Uk uk = new Uk(we, C0732z2.g);
            Long lA = uk.c.a(Uk.d);
            if (lA != null) {
                uk.a(Uk.d, Long.valueOf(TimeUnit.SECONDS.toMillis(lA.longValue())));
            }
            Long lA2 = uk.c.a(Uk.e);
            if (lA2 != null) {
                uk.a(Uk.e, Long.valueOf(TimeUnit.SECONDS.toMillis(lA2.longValue())));
            }
        } catch (Throwable unused) {
        }
        try {
            Uk uk2 = new Uk(we, C0289ha.g);
            Long lA3 = uk2.c.a(Uk.d);
            if (lA3 != null) {
                uk2.a(Uk.d, Long.valueOf(TimeUnit.SECONDS.toMillis(lA3.longValue())));
            }
            Long lA4 = uk2.c.a(Uk.e);
            if (lA4 != null) {
                uk2.a(Uk.e, Long.valueOf(TimeUnit.SECONDS.toMillis(lA4.longValue())));
            }
        } catch (Throwable unused2) {
        }
    }
}

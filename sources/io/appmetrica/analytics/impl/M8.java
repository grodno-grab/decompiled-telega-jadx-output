package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class M8 {
    public final int a;
    public final R8 b;
    public O8 c;

    public M8(R8 r8, int i) {
        this.a = i;
        this.b = r8;
    }

    public final void a() {
        O8 o8;
        R8 r8 = this.b;
        r8.getClass();
        try {
            byte[] bArr = r8.c.get("event_hashes");
            if (bArr == null || bArr.length == 0) {
                P8 p8 = r8.a;
                r8.b.getClass();
                C0614u9 c0614u9 = new C0614u9();
                p8.getClass();
                o8 = new O8(c0614u9.a, c0614u9.b, c0614u9.c, CollectionUtils.hashSetFromIntArray(c0614u9.d));
            } else {
                P8 p82 = r8.a;
                C0614u9 state = r8.b.toState(bArr);
                p82.getClass();
                o8 = new O8(state.a, state.b, state.c, CollectionUtils.hashSetFromIntArray(state.d));
            }
        } catch (Throwable unused) {
            P8 p83 = r8.a;
            r8.b.getClass();
            C0614u9 c0614u92 = new C0614u9();
            p83.getClass();
            o8 = new O8(c0614u92.a, c0614u92.b, c0614u92.c, CollectionUtils.hashSetFromIntArray(c0614u92.d));
        }
        this.c = o8;
        int i = o8.c;
        int i2 = this.a;
        if (i != i2) {
            o8.c = i2;
            o8.d = 0;
            R8 r82 = this.b;
            IBinaryDataHelper iBinaryDataHelper = r82.c;
            Q8 q8 = r82.b;
            r82.a.getClass();
            iBinaryDataHelper.insert("event_hashes", q8.toByteArray(P8.a(o8)));
        }
    }
}

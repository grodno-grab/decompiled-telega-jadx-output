package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: loaded from: classes4.dex */
public final class R8 {
    public final P8 a;
    public final Q8 b;
    public final IBinaryDataHelper c;

    public R8(Context context, Q4 q4) {
        this(new Q8(), new P8(), C0441na.k().B().a(context, q4));
    }

    public R8(Q8 q8, P8 p8, IBinaryDataHelper iBinaryDataHelper) {
        this.b = q8;
        this.a = p8;
        this.c = iBinaryDataHelper;
    }
}

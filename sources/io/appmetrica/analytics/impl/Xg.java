package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: loaded from: classes4.dex */
public final class Xg extends Rg {
    public final M8 b;

    public Xg(X4 x4) {
        this(x4, x4.j());
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        EnumC0186da enumC0186da;
        if (!TextUtils.isEmpty(p5.getName())) {
            M8 m8 = this.b;
            String name = p5.getName();
            if (m8.c == null) {
                m8.a();
            }
            int iHashCode = name.hashCode();
            if (m8.c.b.contains(Integer.valueOf(iHashCode))) {
                enumC0186da = EnumC0186da.NON_FIRST_OCCURENCE;
            } else {
                O8 o8 = m8.c;
                EnumC0186da enumC0186da2 = o8.a ? EnumC0186da.FIRST_OCCURRENCE : EnumC0186da.UNKNOWN;
                if (o8.d < 1000) {
                    o8.b.add(Integer.valueOf(iHashCode));
                    o8.d++;
                } else {
                    o8.a = false;
                }
                R8 r8 = m8.b;
                O8 o82 = m8.c;
                IBinaryDataHelper iBinaryDataHelper = r8.c;
                Q8 q8 = r8.b;
                r8.a.getClass();
                iBinaryDataHelper.insert("event_hashes", q8.toByteArray(P8.a(o82)));
                enumC0186da = enumC0186da2;
            }
            p5.k = enumC0186da;
        }
        return false;
    }

    public Xg(X4 x4, M8 m8) {
        super(x4);
        this.b = m8;
    }
}

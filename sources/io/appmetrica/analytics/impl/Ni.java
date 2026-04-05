package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Ni implements so {
    public final ro a = new ro();

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Revenue revenue) {
        qo qoVar;
        ro roVar = this.a;
        Sf sf = new Sf();
        Integer num = revenue.quantity;
        if (num == null || num.intValue() > 0) {
            qoVar = new qo(sf, true, "");
        } else {
            qoVar = new qo(sf, false, "Invalid quantity value " + num);
        }
        List<qo> listAsList = Arrays.asList(qoVar);
        roVar.getClass();
        return roVar.a(listAsList);
    }
}

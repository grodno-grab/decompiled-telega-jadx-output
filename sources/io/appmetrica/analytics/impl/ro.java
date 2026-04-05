package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ro implements so {
    @Override // io.appmetrica.analytics.impl.so
    public final qo a(List<qo> list) {
        LinkedList linkedList = new LinkedList();
        boolean z = true;
        for (qo qoVar : list) {
            if (!qoVar.a) {
                linkedList.add(qoVar.b);
                z = false;
            }
        }
        return z ? new qo(this, true, "") : new qo(this, false, TextUtils.join(", ", linkedList));
    }
}

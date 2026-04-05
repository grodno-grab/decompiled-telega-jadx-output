package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Sf implements so {
    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Object obj) {
        Integer num = (Integer) obj;
        if (num == null || num.intValue() > 0) {
            return new qo(this, true, "");
        }
        return new qo(this, false, "Invalid quantity value " + num);
    }
}

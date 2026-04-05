package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class G2 implements so {
    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Object obj) {
        C0251fo[] c0251foArr = ((C0328io) obj).a;
        return (c0251foArr == null || c0251foArr.length == 0) ? new qo(this, false, "attributes list is empty") : new qo(this, true, "");
    }
}

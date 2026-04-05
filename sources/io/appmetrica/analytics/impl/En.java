package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ValidationException;

/* JADX INFO: loaded from: classes4.dex */
public class En implements so {
    public final so a;

    public En(so soVar) {
        this.a = soVar;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(Object obj) {
        qo qoVarA = this.a.a(obj);
        if (qoVarA.a) {
            return qoVarA;
        }
        throw new ValidationException(qoVarA.b);
    }

    public final so a() {
        return this.a;
    }
}

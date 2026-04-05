package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0399li implements so {
    public final Map a;

    public C0399li(Map<String, ?> map) {
        this.a = map;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(String str) {
        return this.a.containsKey(str) ? new qo(this, false, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str)) : new qo(this, true, "");
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0540ra extends C0516qa {
    public C0540ra(int i, int i2) {
        this(i, new C0565sa(i2));
    }

    public final int a(String str) {
        return StringUtils.getUTF8Bytes(str).length;
    }

    @Override // io.appmetrica.analytics.impl.C0516qa
    public final int b(Object obj) {
        return StringUtils.getUTF8Bytes((String) obj).length;
    }

    public C0540ra(int i, C0565sa c0565sa) {
        super(i, c0565sa);
    }
}

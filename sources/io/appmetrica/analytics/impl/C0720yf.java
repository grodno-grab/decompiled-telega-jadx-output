package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0720yf extends C0516qa {
    public C0720yf(int i) {
        super(i);
    }

    @Override // io.appmetrica.analytics.impl.C0516qa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int b(Z z) {
        if (z == null) {
            return 0;
        }
        return StringUtils.getUtf8BytesLength(z.b) + 12;
    }
}

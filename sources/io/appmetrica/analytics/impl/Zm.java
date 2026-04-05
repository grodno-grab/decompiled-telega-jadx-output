package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class Zm implements to {
    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        return !TextUtils.isEmpty(n8.b) ? StringUtils.getUTF8Bytes(n8.b) : new byte[0];
    }
}

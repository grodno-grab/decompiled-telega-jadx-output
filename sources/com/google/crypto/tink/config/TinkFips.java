package com.google.crypto.tink.config;

import com.google.crypto.tink.config.internal.TinkFipsUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TinkFips {
    public static boolean useOnlyFips() {
        return TinkFipsUtil.useOnlyFips();
    }
}

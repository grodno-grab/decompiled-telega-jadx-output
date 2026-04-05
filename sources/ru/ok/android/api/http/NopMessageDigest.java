package ru.ok.android.api.http;

import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NopMessageDigest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NopMessageDigest extends MessageDigest {
    public static final NopMessageDigest INSTANCE = new NopMessageDigest();

    @Override // java.security.MessageDigestSpi
    protected void engineReset() {
    }

    @Override // java.security.MessageDigestSpi
    protected void engineUpdate(byte b) {
    }

    @Override // java.security.MessageDigestSpi
    protected void engineUpdate(byte[] input, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "input");
    }

    private NopMessageDigest() {
        super("NOP");
    }

    @Override // java.security.MessageDigestSpi
    protected byte[] engineDigest() {
        return new byte[0];
    }
}

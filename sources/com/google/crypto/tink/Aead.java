package com.google.crypto.tink;

/* JADX INFO: loaded from: classes4.dex */
public interface Aead {
    byte[] decrypt(byte[] bArr, byte[] bArr2);

    byte[] encrypt(byte[] bArr, byte[] bArr2);
}

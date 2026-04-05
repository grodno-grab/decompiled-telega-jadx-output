package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Random {
    private static final ThreadLocal localRandom = new ThreadLocal() { // from class: com.google.crypto.tink.internal.Random.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SecureRandom initialValue() {
            return Random.newDefaultSecureRandom();
        }
    };

    private static SecureRandom create() {
        Provider providerProviderOrNull = ConscryptUtil.providerOrNull();
        if (providerProviderOrNull != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerProviderOrNull);
            } catch (GeneralSecurityException unused) {
            }
        }
        Provider providerProviderWithReflectionOrNull = ConscryptUtil.providerWithReflectionOrNull();
        if (providerProviderWithReflectionOrNull != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerProviderWithReflectionOrNull);
            } catch (GeneralSecurityException unused2) {
            }
        }
        return new SecureRandom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureRandom newDefaultSecureRandom() {
        SecureRandom secureRandomCreate = create();
        secureRandomCreate.nextLong();
        return secureRandomCreate;
    }

    public static byte[] randBytes(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) localRandom.get()).nextBytes(bArr);
        return bArr;
    }
}

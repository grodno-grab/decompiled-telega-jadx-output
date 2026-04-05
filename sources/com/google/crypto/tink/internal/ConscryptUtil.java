package com.google.crypto.tink.internal;

import java.lang.reflect.InvocationTargetException;
import java.security.Provider;
import java.security.Security;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConscryptUtil {
    private static final String[] CONSCRYPT_PROVIDER_NAMES = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    public static Provider providerOrNull() {
        for (String str : CONSCRYPT_PROVIDER_NAMES) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    public static Provider providerWithReflectionOrNull() {
        try {
            return (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}

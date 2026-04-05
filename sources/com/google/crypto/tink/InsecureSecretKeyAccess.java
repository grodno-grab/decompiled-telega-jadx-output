package com.google.crypto.tink;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InsecureSecretKeyAccess {
    public static SecretKeyAccess get() {
        return SecretKeyAccess.instance();
    }
}

package com.google.crypto.tink;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class KmsClients {
    private static final CopyOnWriteArrayList clients = new CopyOnWriteArrayList();

    public static KmsClient get(String str) throws GeneralSecurityException {
        for (KmsClient kmsClient : clients) {
            if (kmsClient.doesSupport(str)) {
                return kmsClient;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}

package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableKeyDerivationRegistry {
    private static final MutableKeyDerivationRegistry globalInstance = new MutableKeyDerivationRegistry();
    private final Map creators = new HashMap();

    public interface InsecureKeyCreator {
    }

    public static MutableKeyDerivationRegistry globalInstance() {
        return globalInstance;
    }

    public synchronized void add(InsecureKeyCreator insecureKeyCreator, Class cls) {
        try {
            InsecureKeyCreator insecureKeyCreator2 = (InsecureKeyCreator) this.creators.get(cls);
            if (insecureKeyCreator2 != null && !insecureKeyCreator2.equals(insecureKeyCreator)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.creators.put(cls, insecureKeyCreator);
        } catch (Throwable th) {
            throw th;
        }
    }
}

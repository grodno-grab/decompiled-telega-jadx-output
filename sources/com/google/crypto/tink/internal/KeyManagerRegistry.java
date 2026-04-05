package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyManagerRegistry {
    private ConcurrentMap keyManagerMap = new ConcurrentHashMap();
    private ConcurrentMap newKeyAllowedMap = new ConcurrentHashMap();
    private static final Logger logger = Logger.getLogger(KeyManagerRegistry.class.getName());
    private static final KeyManagerRegistry GLOBAL_INSTANCE = new KeyManagerRegistry();

    public static KeyManagerRegistry globalInstance() {
        return GLOBAL_INSTANCE;
    }

    private synchronized KeyManager getKeyManagerOrThrow(String str) {
        if (!this.keyManagerMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (KeyManager) this.keyManagerMap.get(str);
    }

    private synchronized void insertKeyManager(KeyManager keyManager, boolean z, boolean z2) {
        try {
            String keyType = keyManager.getKeyType();
            if (z2 && this.newKeyAllowedMap.containsKey(keyType) && !((Boolean) this.newKeyAllowedMap.get(keyType)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + keyType);
            }
            KeyManager keyManager2 = (KeyManager) this.keyManagerMap.get(keyType);
            if (keyManager2 != null && !keyManager2.getClass().equals(keyManager.getClass())) {
                logger.warning("Attempted overwrite of a registered key manager for key type " + keyType);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", keyType, keyManager2.getClass().getName(), keyManager.getClass().getName()));
            }
            if (!z) {
                this.keyManagerMap.putIfAbsent(keyType, keyManager);
            } else {
                this.keyManagerMap.put(keyType, keyManager);
            }
            this.newKeyAllowedMap.put(keyType, Boolean.valueOf(z2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void registerKeyManager(KeyManager keyManager, boolean z) {
        registerKeyManagerWithFipsCompatibility(keyManager, TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS, z);
    }

    public synchronized void registerKeyManagerWithFipsCompatibility(KeyManager keyManager, TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility, boolean z) {
        if (!algorithmFipsCompatibility.isCompatible()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        insertKeyManager(keyManager, false, z);
    }

    public KeyManager getKeyManager(String str, Class cls) throws GeneralSecurityException {
        KeyManager keyManagerOrThrow = getKeyManagerOrThrow(str);
        if (keyManagerOrThrow.getPrimitiveClass().equals(cls)) {
            return keyManagerOrThrow;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + keyManagerOrThrow.getClass() + ", which only supports: " + keyManagerOrThrow.getPrimitiveClass());
    }

    public KeyManager getUntypedKeyManager(String str) {
        return getKeyManagerOrThrow(str);
    }

    public boolean isNewKeyAllowed(String str) {
        return ((Boolean) this.newKeyAllowedMap.get(str)).booleanValue();
    }
}

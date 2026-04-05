package com.google.crypto.tink.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableKeyCreationRegistry {
    private static final KeyCreator LEGACY_PROTO_KEY_CREATOR = new KeyCreator() { // from class: com.google.crypto.tink.internal.MutableKeyCreationRegistry$$ExternalSyntheticLambda0
        @Override // com.google.crypto.tink.internal.MutableKeyCreationRegistry.KeyCreator
        public final Key createKey(Parameters parameters, Integer num) {
            return MutableKeyCreationRegistry.createProtoKeyFromProtoParameters((LegacyProtoParameters) parameters, num);
        }
    };
    private static final MutableKeyCreationRegistry globalInstance = newRegistryWithLegacyFallback();
    private final Map creators = new HashMap();

    public interface KeyCreator {
        Key createKey(Parameters parameters, Integer num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LegacyProtoKey createProtoKeyFromProtoParameters(LegacyProtoParameters legacyProtoParameters, Integer num) throws GeneralSecurityException {
        KeyTemplate keyTemplate = legacyProtoParameters.getSerialization().getKeyTemplate();
        KeyManager untypedKeyManager = KeyManagerRegistry.globalInstance().getUntypedKeyManager(keyTemplate.getTypeUrl());
        if (!KeyManagerRegistry.globalInstance().isNewKeyAllowed(keyTemplate.getTypeUrl())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        KeyData keyDataNewKeyData = untypedKeyManager.newKeyData(keyTemplate.getValue());
        return new LegacyProtoKey(ProtoKeySerialization.create(keyDataNewKeyData.getTypeUrl(), keyDataNewKeyData.getValue(), keyDataNewKeyData.getKeyMaterialType(), keyTemplate.getOutputPrefixType(), num), InsecureSecretKeyAccess.get());
    }

    private static MutableKeyCreationRegistry newRegistryWithLegacyFallback() {
        MutableKeyCreationRegistry mutableKeyCreationRegistry = new MutableKeyCreationRegistry();
        try {
            mutableKeyCreationRegistry.add(LEGACY_PROTO_KEY_CREATOR, LegacyProtoParameters.class);
            return mutableKeyCreationRegistry;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public static MutableKeyCreationRegistry globalInstance() {
        return globalInstance;
    }

    public synchronized void add(KeyCreator keyCreator, Class cls) {
        try {
            KeyCreator keyCreator2 = (KeyCreator) this.creators.get(cls);
            if (keyCreator2 != null && !keyCreator2.equals(keyCreator)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls + " already inserted");
            }
            this.creators.put(cls, keyCreator);
        } catch (Throwable th) {
            throw th;
        }
    }

    public Key createKey(Parameters parameters, Integer num) {
        return createKeyTyped(parameters, num);
    }

    private synchronized Key createKeyTyped(Parameters parameters, Integer num) {
        KeyCreator keyCreator;
        keyCreator = (KeyCreator) this.creators.get(parameters.getClass());
        if (keyCreator == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + parameters + ": no key creator for this class was registered.");
        }
        return keyCreator.createKey(parameters, num);
    }
}

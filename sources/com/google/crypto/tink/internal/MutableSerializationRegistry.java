package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.SerializationRegistry;
import com.google.crypto.tink.internal.TinkBugException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableSerializationRegistry {
    private static final MutableSerializationRegistry GLOBAL_INSTANCE = (MutableSerializationRegistry) TinkBugException.exceptionIsBug(new TinkBugException.ThrowingSupplier() { // from class: com.google.crypto.tink.internal.MutableSerializationRegistry$$ExternalSyntheticLambda0
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return MutableSerializationRegistry.createGlobalInstance();
        }
    });
    private final AtomicReference registry = new AtomicReference(new SerializationRegistry.Builder().build());

    /* JADX INFO: Access modifiers changed from: private */
    public static MutableSerializationRegistry createGlobalInstance() {
        MutableSerializationRegistry mutableSerializationRegistry = new MutableSerializationRegistry();
        mutableSerializationRegistry.registerKeySerializer(KeySerializer.create(new KeySerializer.KeySerializationFunction() { // from class: com.google.crypto.tink.internal.MutableSerializationRegistry$$ExternalSyntheticLambda1
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) {
                return ((LegacyProtoKey) key).getSerialization(secretKeyAccess);
            }
        }, LegacyProtoKey.class, ProtoKeySerialization.class));
        return mutableSerializationRegistry;
    }

    public static MutableSerializationRegistry globalInstance() {
        return GLOBAL_INSTANCE;
    }

    public synchronized void registerKeySerializer(KeySerializer keySerializer) {
        this.registry.set(new SerializationRegistry.Builder((SerializationRegistry) this.registry.get()).registerKeySerializer(keySerializer).build());
    }

    public synchronized void registerKeyParser(KeyParser keyParser) {
        this.registry.set(new SerializationRegistry.Builder((SerializationRegistry) this.registry.get()).registerKeyParser(keyParser).build());
    }

    public synchronized void registerParametersSerializer(ParametersSerializer parametersSerializer) {
        this.registry.set(new SerializationRegistry.Builder((SerializationRegistry) this.registry.get()).registerParametersSerializer(parametersSerializer).build());
    }

    public synchronized void registerParametersParser(ParametersParser parametersParser) {
        this.registry.set(new SerializationRegistry.Builder((SerializationRegistry) this.registry.get()).registerParametersParser(parametersParser).build());
    }

    public boolean hasParserForKey(Serialization serialization) {
        return ((SerializationRegistry) this.registry.get()).hasParserForKey(serialization);
    }

    public Key parseKey(Serialization serialization, SecretKeyAccess secretKeyAccess) {
        return ((SerializationRegistry) this.registry.get()).parseKey(serialization, secretKeyAccess);
    }

    public Key parseKeyWithLegacyFallback(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) {
        if (!hasParserForKey(protoKeySerialization)) {
            return new LegacyProtoKey(protoKeySerialization, secretKeyAccess);
        }
        return parseKey(protoKeySerialization, secretKeyAccess);
    }

    public Serialization serializeKey(Key key, Class cls, SecretKeyAccess secretKeyAccess) {
        return ((SerializationRegistry) this.registry.get()).serializeKey(key, cls, secretKeyAccess);
    }

    public boolean hasParserForParameters(Serialization serialization) {
        return ((SerializationRegistry) this.registry.get()).hasParserForParameters(serialization);
    }

    public Parameters parseParameters(Serialization serialization) {
        return ((SerializationRegistry) this.registry.get()).parseParameters(serialization);
    }

    public Parameters parseParametersWithLegacyFallback(ProtoParametersSerialization protoParametersSerialization) {
        if (!hasParserForParameters(protoParametersSerialization)) {
            return new LegacyProtoParameters(protoParametersSerialization);
        }
        return parseParameters(protoParametersSerialization);
    }

    public Serialization serializeParameters(Parameters parameters, Class cls) {
        return ((SerializationRegistry) this.registry.get()).serializeParameters(parameters, cls);
    }
}

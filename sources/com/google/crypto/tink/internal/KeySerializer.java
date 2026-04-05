package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;

/* JADX INFO: loaded from: classes4.dex */
public abstract class KeySerializer {
    private final Class keyClass;
    private final Class serializationClass;

    public interface KeySerializationFunction {
        Serialization serializeKey(Key key, SecretKeyAccess secretKeyAccess);
    }

    public abstract Serialization serializeKey(Key key, SecretKeyAccess secretKeyAccess);

    private KeySerializer(Class cls, Class cls2) {
        this.keyClass = cls;
        this.serializationClass = cls2;
    }

    public Class getKeyClass() {
        return this.keyClass;
    }

    public Class getSerializationClass() {
        return this.serializationClass;
    }

    public static KeySerializer create(final KeySerializationFunction keySerializationFunction, Class cls, Class cls2) {
        return new KeySerializer(cls, cls2) { // from class: com.google.crypto.tink.internal.KeySerializer.1
            @Override // com.google.crypto.tink.internal.KeySerializer
            public Serialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) {
                return keySerializationFunction.serializeKey(key, secretKeyAccess);
            }
        };
    }
}

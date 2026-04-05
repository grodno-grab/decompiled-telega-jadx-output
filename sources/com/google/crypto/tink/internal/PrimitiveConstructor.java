package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PrimitiveConstructor {
    private final Class keyClass;
    private final Class primitiveClass;

    public interface PrimitiveConstructionFunction {
        Object constructPrimitive(Key key);
    }

    public abstract Object constructPrimitive(Key key);

    private PrimitiveConstructor(Class cls, Class cls2) {
        this.keyClass = cls;
        this.primitiveClass = cls2;
    }

    public Class getKeyClass() {
        return this.keyClass;
    }

    public Class getPrimitiveClass() {
        return this.primitiveClass;
    }

    public static PrimitiveConstructor create(final PrimitiveConstructionFunction primitiveConstructionFunction, Class cls, Class cls2) {
        return new PrimitiveConstructor(cls, cls2) { // from class: com.google.crypto.tink.internal.PrimitiveConstructor.1
            @Override // com.google.crypto.tink.internal.PrimitiveConstructor
            public Object constructPrimitive(Key key) {
                return primitiveConstructionFunction.constructPrimitive(key);
            }
        };
    }
}

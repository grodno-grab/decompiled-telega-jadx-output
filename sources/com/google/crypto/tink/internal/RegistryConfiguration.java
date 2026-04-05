package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Registry;

/* JADX INFO: loaded from: classes4.dex */
public final class RegistryConfiguration extends InternalConfiguration {
    private static final RegistryConfiguration CONFIG = new RegistryConfiguration();

    public static RegistryConfiguration get() {
        return CONFIG;
    }

    private RegistryConfiguration() {
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public Object getPrimitive(Key key, Class cls) {
        return MutablePrimitiveRegistry.globalInstance().getPrimitive(key, cls);
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public Object wrap(PrimitiveSet primitiveSet, Class cls) {
        return Registry.wrap(primitiveSet, cls);
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public Class getInputPrimitiveClass(Class cls) {
        return Registry.getInputPrimitive(cls);
    }
}

package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.Bytes;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ParametersParser {
    private final Bytes objectIdentifier;
    private final Class serializationClass;

    public interface ParametersParsingFunction {
        Parameters parseParameters(Serialization serialization);
    }

    public abstract Parameters parseParameters(Serialization serialization);

    private ParametersParser(Bytes bytes, Class cls) {
        this.objectIdentifier = bytes;
        this.serializationClass = cls;
    }

    public final Bytes getObjectIdentifier() {
        return this.objectIdentifier;
    }

    public final Class getSerializationClass() {
        return this.serializationClass;
    }

    public static ParametersParser create(final ParametersParsingFunction parametersParsingFunction, Bytes bytes, Class cls) {
        return new ParametersParser(bytes, cls) { // from class: com.google.crypto.tink.internal.ParametersParser.1
            @Override // com.google.crypto.tink.internal.ParametersParser
            public Parameters parseParameters(Serialization serialization) {
                return parametersParsingFunction.parseParameters(serialization);
            }
        };
    }
}

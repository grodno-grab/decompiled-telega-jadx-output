package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class EnumTypeProtoConverter {
    private final Map fromProtoEnumMap;
    private final Map toProtoEnumMap;

    private EnumTypeProtoConverter(Map map, Map map2) {
        this.fromProtoEnumMap = map;
        this.toProtoEnumMap = map2;
    }

    public static final class Builder {
        Map fromProtoEnumMap;
        Map toProtoEnumMap;

        private Builder() {
            this.fromProtoEnumMap = new HashMap();
            this.toProtoEnumMap = new HashMap();
        }

        public Builder add(Enum r2, Object obj) {
            this.fromProtoEnumMap.put(r2, obj);
            this.toProtoEnumMap.put(obj, r2);
            return this;
        }

        public EnumTypeProtoConverter build() {
            return new EnumTypeProtoConverter(Collections.unmodifiableMap(this.fromProtoEnumMap), Collections.unmodifiableMap(this.toProtoEnumMap));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Enum toProtoEnum(Object obj) throws GeneralSecurityException {
        Enum r0 = (Enum) this.toProtoEnumMap.get(obj);
        if (r0 != null) {
            return r0;
        }
        throw new GeneralSecurityException("Unable to convert object enum: " + obj);
    }

    public Object fromProtoEnum(Enum r4) throws GeneralSecurityException {
        Object obj = this.fromProtoEnumMap.get(r4);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: " + r4);
    }
}

package com.google.crypto.tink.internal;

import com.google.crypto.tink.CryptoFormat;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveSet;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class PrimitiveSet {
    private final MonitoringAnnotations annotations;
    private final Map entries;
    private final List entriesInKeysetOrder;
    private final Entry primary;
    private final Class primitiveClass;
    private final PrimitiveConstructor.PrimitiveConstructionFunction primitiveConstructionFunction;

    public static final class Entry implements KeysetHandleInterface.Entry {
        private final boolean isPrimary;
        private final Key key;
        private final int keyId;
        private final Bytes outputPrefix;
        private final KeyStatus status;

        private Entry(Bytes bytes, KeyStatus keyStatus, int i, Key key, boolean z) {
            this.outputPrefix = bytes;
            this.status = keyStatus;
            this.keyId = i;
            this.key = key;
            this.isPrimary = z;
        }

        final Bytes getOutputPrefix() {
            return this.outputPrefix;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface.Entry
        public int getId() {
            return this.keyId;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface.Entry
        public Key getKey() {
            return this.key;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void storeEntryInPrimitiveSet(Entry entry, Map map, List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(entry);
        List list2 = (List) map.put(entry.getOutputPrefix(), Collections.unmodifiableList(arrayList));
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list2);
            arrayList2.add(entry);
            map.put(entry.getOutputPrefix(), Collections.unmodifiableList(arrayList2));
        }
        list.add(entry);
    }

    public MonitoringAnnotations getAnnotations() {
        return this.annotations;
    }

    private class KeysetHandleImpl implements KeysetHandleInterface {
        private KeysetHandleImpl() {
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface
        public KeysetHandleInterface.Entry getPrimary() {
            return PrimitiveSet.this.primary;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface
        public int size() {
            return PrimitiveSet.this.entriesInKeysetOrder.size();
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface
        public KeysetHandleInterface.Entry getAt(int i) {
            return (KeysetHandleInterface.Entry) PrimitiveSet.this.entriesInKeysetOrder.get(i);
        }
    }

    public KeysetHandleInterface getKeysetHandle() {
        return new KeysetHandleImpl();
    }

    public Object getPrimitiveForEntry(KeysetHandleInterface.Entry entry) {
        return this.primitiveConstructionFunction.constructPrimitive(entry.getKey());
    }

    private PrimitiveSet(Map map, List list, Entry entry, MonitoringAnnotations monitoringAnnotations, PrimitiveConstructor.PrimitiveConstructionFunction primitiveConstructionFunction, Class cls) {
        this.entries = map;
        this.entriesInKeysetOrder = list;
        this.primary = entry;
        this.primitiveConstructionFunction = primitiveConstructionFunction;
        this.primitiveClass = cls;
        this.annotations = monitoringAnnotations;
    }

    public Class getPrimitiveClass() {
        return this.primitiveClass;
    }

    public static class Builder {
        private MonitoringAnnotations annotations;
        private Map entries;
        private final List entriesInKeysetOrder;
        private Entry primary;
        private final Class primitiveClass;
        private PrimitiveConstructor.PrimitiveConstructionFunction primitiveConstructionFunction;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object lambda$new$0(Key key) throws GeneralSecurityException {
            throw new GeneralSecurityException("No PrimitiveConstructionFunction specified");
        }

        private Builder addEntry(Key key, Keyset.Key key2, boolean z) throws GeneralSecurityException {
            if (this.entries == null) {
                throw new IllegalStateException("addEntry cannot be called after build");
            }
            if (key2.getStatus() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            Entry entry = new Entry(Bytes.copyFrom(CryptoFormat.getOutputPrefix(key2)), KeyStatus.ENABLED, key2.getKeyId(), key, z);
            PrimitiveSet.storeEntryInPrimitiveSet(entry, this.entries, this.entriesInKeysetOrder);
            if (z) {
                if (this.primary != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.primary = entry;
            }
            return this;
        }

        public Builder add(Key key, Keyset.Key key2) {
            return addEntry(key, key2, false);
        }

        public Builder addPrimary(Key key, Keyset.Key key2) {
            return addEntry(key, key2, true);
        }

        public Builder setAnnotations(MonitoringAnnotations monitoringAnnotations) {
            if (this.entries == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.annotations = monitoringAnnotations;
            return this;
        }

        public Builder addPrimitiveConstructor(PrimitiveConstructor.PrimitiveConstructionFunction primitiveConstructionFunction) {
            this.primitiveConstructionFunction = primitiveConstructionFunction;
            return this;
        }

        public PrimitiveSet build() {
            Map map = this.entries;
            if (map == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            PrimitiveSet primitiveSet = new PrimitiveSet(map, this.entriesInKeysetOrder, this.primary, this.annotations, this.primitiveConstructionFunction, this.primitiveClass);
            this.entries = null;
            return primitiveSet;
        }

        private Builder(Class cls) {
            this.entries = new HashMap();
            this.entriesInKeysetOrder = new ArrayList();
            this.primitiveConstructionFunction = new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.internal.PrimitiveSet$Builder$$ExternalSyntheticLambda0
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object constructPrimitive(Key key) {
                    return PrimitiveSet.Builder.lambda$new$0(key);
                }
            };
            this.primitiveClass = cls;
            this.annotations = MonitoringAnnotations.EMPTY;
        }
    }

    public static Builder newBuilder(Class cls) {
        return new Builder(cls);
    }
}

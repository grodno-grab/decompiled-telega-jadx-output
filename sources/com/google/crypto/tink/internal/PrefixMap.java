package com.google.crypto.tink.internal;

import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class PrefixMap {
    private static final Bytes EMPTY_BYTES = Bytes.copyFrom(new byte[0]);
    private final Map entries;

    public static class Builder {
        private final Map entries = new HashMap();

        public Builder put(Bytes bytes, Object obj) throws GeneralSecurityException {
            List list;
            if (bytes.size() != 0 && bytes.size() != 5) {
                throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
            }
            if (this.entries.containsKey(bytes)) {
                list = (List) this.entries.get(bytes);
            } else {
                ArrayList arrayList = new ArrayList();
                this.entries.put(bytes, arrayList);
                list = arrayList;
            }
            list.add(obj);
            return this;
        }

        public PrefixMap build() {
            return new PrefixMap(this.entries);
        }
    }

    private static class ConcatenatedIterator implements Iterator {
        private final Iterator it0;
        private final Iterator it1;

        private ConcatenatedIterator(Iterator it, Iterator it2) {
            this.it0 = it;
            this.it1 = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.it0.hasNext() || this.it1.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.it0.hasNext()) {
                return this.it0.next();
            }
            return this.it1.next();
        }
    }

    public Iterable getAllWithMatchingPrefix(byte[] bArr) {
        final List list = (List) this.entries.get(EMPTY_BYTES);
        final List list2 = bArr.length >= 5 ? (List) this.entries.get(Bytes.copyFrom(bArr, 0, 5)) : null;
        if (list == null && list2 == null) {
            return new ArrayList();
        }
        return list == null ? list2 : list2 == null ? list : new Iterable() { // from class: com.google.crypto.tink.internal.PrefixMap.1
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return new ConcatenatedIterator(list2.iterator(), list.iterator());
            }
        };
    }

    private PrefixMap(Map map) {
        this.entries = map;
    }
}

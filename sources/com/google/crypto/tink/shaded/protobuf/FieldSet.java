package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
abstract class FieldSet {
    abstract Iterator descendingIterator();

    public abstract boolean equals(Object obj);

    public abstract int getMessageSetSerializedSize();

    public abstract int getSerializedSize();

    public abstract int hashCode();

    abstract boolean isEmpty();

    public abstract boolean isInitialized();

    public abstract Iterator iterator();

    public abstract void makeImmutable();

    public abstract void mergeFrom(FieldSet fieldSet);
}

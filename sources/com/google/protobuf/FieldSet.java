package com.google.protobuf;

import com.google.protobuf.WireFormat;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
abstract class FieldSet {

    public interface FieldDescriptorLite extends Comparable {
        WireFormat.JavaType getLiteJavaType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    public abstract void addRepeatedField(FieldDescriptorLite fieldDescriptorLite, Object obj);

    abstract Iterator descendingIterator();

    public abstract boolean equals(Object obj);

    public abstract Object getField(FieldDescriptorLite fieldDescriptorLite);

    public abstract int getMessageSetSerializedSize();

    public abstract int getSerializedSize();

    public abstract int hashCode();

    abstract boolean isEmpty();

    public abstract boolean isInitialized();

    public abstract Iterator iterator();

    public abstract void makeImmutable();

    public abstract void mergeFrom(FieldSet fieldSet);

    public abstract void setField(FieldDescriptorLite fieldDescriptorLite, Object obj);
}

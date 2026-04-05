package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Internal;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
abstract class DoubleArrayList extends AbstractProtobufList implements Internal.ProtobufList, RandomAccess {
    public abstract void addDouble(double d);

    public abstract double getDouble(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public abstract int size();
}

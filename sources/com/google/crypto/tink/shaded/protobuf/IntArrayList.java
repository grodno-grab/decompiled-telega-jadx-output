package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Internal;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
abstract class IntArrayList extends AbstractProtobufList implements Internal.ProtobufList, RandomAccess {
    public abstract void addInt(int i);

    public abstract int getInt(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public abstract int size();
}

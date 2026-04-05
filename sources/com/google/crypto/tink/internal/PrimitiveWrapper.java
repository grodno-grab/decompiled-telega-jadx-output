package com.google.crypto.tink.internal;

/* JADX INFO: loaded from: classes4.dex */
public interface PrimitiveWrapper {
    Class getInputPrimitiveClass();

    Class getPrimitiveClass();

    Object wrap(PrimitiveSet primitiveSet);
}

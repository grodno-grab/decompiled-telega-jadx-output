package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface ListFieldSchema {
    void makeImmutableListAt(Object obj, long j);

    void mergeListsAt(Object obj, Object obj2, long j);

    List mutableListAt(Object obj, long j);
}

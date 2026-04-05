package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;

/* JADX INFO: loaded from: classes4.dex */
public interface KeysetHandleInterface {

    public interface Entry {
        int getId();

        Key getKey();
    }

    Entry getAt(int i);

    Entry getPrimary();

    int size();
}

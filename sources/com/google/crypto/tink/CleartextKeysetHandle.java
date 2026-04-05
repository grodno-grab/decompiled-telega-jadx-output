package com.google.crypto.tink;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CleartextKeysetHandle {
    public static KeysetHandle read(KeysetReader keysetReader) {
        return KeysetHandle.fromKeyset(keysetReader.read());
    }

    public static void write(KeysetHandle keysetHandle, KeysetWriter keysetWriter) {
        keysetWriter.write(keysetHandle.getKeyset());
    }
}

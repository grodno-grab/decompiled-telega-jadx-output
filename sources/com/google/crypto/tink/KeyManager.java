package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public interface KeyManager {
    String getKeyType();

    Object getPrimitive(ByteString byteString);

    Class getPrimitiveClass();

    KeyData newKeyData(ByteString byteString);
}

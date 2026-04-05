package ru.dahl.messenger.dc.entity;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface DcAddressOrBuilder extends MessageLiteOrBuilder {
    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    String getHost();

    ByteString getHostBytes();

    boolean getIpv6();

    int getPort();

    /* synthetic */ boolean isInitialized();
}

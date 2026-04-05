package ru.dahl.messenger.dc.entity;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DcOptionsOrBuilder extends MessageLiteOrBuilder {
    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    String getTransports(int i);

    ByteString getTransportsBytes(int i);

    int getTransportsCount();

    List<String> getTransportsList();

    boolean getUsePfs();

    /* synthetic */ boolean isInitialized();
}

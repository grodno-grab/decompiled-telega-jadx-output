package ru.dahl.messenger.dc.entity;

import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DcConfigurationOrBuilder extends MessageLiteOrBuilder {
    Datacenter getDcs(int i);

    int getDcsCount();

    List<Datacenter> getDcsList();

    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    DcOptions getOptions();

    int getVersion();

    boolean hasOptions();

    /* synthetic */ boolean isInitialized();
}

package ru.dahl.messenger.dc.entity;

import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DatacenterOrBuilder extends MessageLiteOrBuilder {
    DcAddress getAddresses(int i);

    int getAddressesCount();

    List<DcAddress> getAddressesList();

    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    int getId();

    /* synthetic */ boolean isInitialized();
}

package ru.dahl.messenger.data.entity;

import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface BlockedPeersOrBuilder extends MessageLiteOrBuilder {
    long getDate();

    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    long getId(int i);

    int getIdCount();

    List<Long> getIdList();

    /* synthetic */ boolean isInitialized();
}

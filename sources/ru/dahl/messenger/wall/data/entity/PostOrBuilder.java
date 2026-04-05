package ru.dahl.messenger.wall.data.entity;

import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface PostOrBuilder extends MessageLiteOrBuilder {
    long getChannelId();

    int getDate();

    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    int getPostId();

    /* synthetic */ boolean isInitialized();
}

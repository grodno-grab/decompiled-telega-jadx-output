package ru.dahl.messenger.wall.data.entity;

import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface PostsListOrBuilder extends MessageLiteOrBuilder {
    @Override // com.google.protobuf.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Post getPost(int i);

    int getPostCount();

    List<Post> getPostList();

    /* synthetic */ boolean isInitialized();
}

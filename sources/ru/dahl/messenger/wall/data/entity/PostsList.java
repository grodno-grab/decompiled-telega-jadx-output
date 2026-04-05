package ru.dahl.messenger.wall.data.entity;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import ru.dahl.messenger.wall.data.entity.Post;

/* JADX INFO: loaded from: classes5.dex */
public final class PostsList extends GeneratedMessageLite implements PostsListOrBuilder {
    private static final PostsList DEFAULT_INSTANCE;
    private static volatile Parser PARSER = null;
    public static final int POST_FIELD_NUMBER = 1;
    private Internal.ProtobufList post_ = GeneratedMessageLite.emptyProtobufList();

    private PostsList() {
    }

    @Override // ru.dahl.messenger.wall.data.entity.PostsListOrBuilder
    public List<Post> getPostList() {
        return this.post_;
    }

    public List<? extends PostOrBuilder> getPostOrBuilderList() {
        return this.post_;
    }

    @Override // ru.dahl.messenger.wall.data.entity.PostsListOrBuilder
    public int getPostCount() {
        return this.post_.size();
    }

    @Override // ru.dahl.messenger.wall.data.entity.PostsListOrBuilder
    public Post getPost(int i) {
        return (Post) this.post_.get(i);
    }

    public PostOrBuilder getPostOrBuilder(int i) {
        return (PostOrBuilder) this.post_.get(i);
    }

    private void ensurePostIsMutable() {
        Internal.ProtobufList protobufList = this.post_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.post_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPost(int i, Post post) {
        post.getClass();
        ensurePostIsMutable();
        this.post_.set(i, post);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPost(Post post) {
        post.getClass();
        ensurePostIsMutable();
        this.post_.add(post);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPost(int i, Post post) {
        post.getClass();
        ensurePostIsMutable();
        this.post_.add(i, post);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPost(Iterable<? extends Post> iterable) {
        ensurePostIsMutable();
        AbstractMessageLite.addAll(iterable, this.post_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPost() {
        this.post_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePost(int i) {
        ensurePostIsMutable();
        this.post_.remove(i);
    }

    public static PostsList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PostsList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PostsList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PostsList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PostsList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PostsList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PostsList parseFrom(InputStream inputStream) throws IOException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PostsList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PostsList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PostsList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PostsList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PostsList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PostsList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PostsList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PostsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(PostsList postsList) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(postsList);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements PostsListOrBuilder {
        private Builder() {
            super(PostsList.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.wall.data.entity.PostsListOrBuilder
        public List<Post> getPostList() {
            return Collections.unmodifiableList(((PostsList) this.instance).getPostList());
        }

        @Override // ru.dahl.messenger.wall.data.entity.PostsListOrBuilder
        public int getPostCount() {
            return ((PostsList) this.instance).getPostCount();
        }

        @Override // ru.dahl.messenger.wall.data.entity.PostsListOrBuilder
        public Post getPost(int i) {
            return ((PostsList) this.instance).getPost(i);
        }

        public Builder setPost(int i, Post post) {
            copyOnWrite();
            ((PostsList) this.instance).setPost(i, post);
            return this;
        }

        public Builder setPost(int i, Post.Builder builder) {
            copyOnWrite();
            ((PostsList) this.instance).setPost(i, (Post) builder.m806build());
            return this;
        }

        public Builder addPost(Post post) {
            copyOnWrite();
            ((PostsList) this.instance).addPost(post);
            return this;
        }

        public Builder addPost(int i, Post post) {
            copyOnWrite();
            ((PostsList) this.instance).addPost(i, post);
            return this;
        }

        public Builder addPost(Post.Builder builder) {
            copyOnWrite();
            ((PostsList) this.instance).addPost((Post) builder.m806build());
            return this;
        }

        public Builder addPost(int i, Post.Builder builder) {
            copyOnWrite();
            ((PostsList) this.instance).addPost(i, (Post) builder.m806build());
            return this;
        }

        public Builder addAllPost(Iterable<? extends Post> iterable) {
            copyOnWrite();
            ((PostsList) this.instance).addAllPost(iterable);
            return this;
        }

        public Builder clearPost() {
            copyOnWrite();
            ((PostsList) this.instance).clearPost();
            return this;
        }

        public Builder removePost(int i) {
            copyOnWrite();
            ((PostsList) this.instance).removePost(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.data.entity.PostsList$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new PostsList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"post_", Post.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (PostsList.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        PostsList postsList = new PostsList();
        DEFAULT_INSTANCE = postsList;
        GeneratedMessageLite.registerDefaultInstance(PostsList.class, postsList);
    }

    public static PostsList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

package ru.dahl.messenger.wall.data.entity;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class Post extends GeneratedMessageLite implements PostOrBuilder {
    public static final int CHANNEL_ID_FIELD_NUMBER = 1;
    public static final int DATE_FIELD_NUMBER = 3;
    private static final Post DEFAULT_INSTANCE;
    private static volatile Parser PARSER = null;
    public static final int POST_ID_FIELD_NUMBER = 2;
    private long channelId_;
    private int date_;
    private int postId_;

    private Post() {
    }

    @Override // ru.dahl.messenger.wall.data.entity.PostOrBuilder
    public long getChannelId() {
        return this.channelId_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChannelId(long j) {
        this.channelId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChannelId() {
        this.channelId_ = 0L;
    }

    @Override // ru.dahl.messenger.wall.data.entity.PostOrBuilder
    public int getPostId() {
        return this.postId_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPostId(int i) {
        this.postId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPostId() {
        this.postId_ = 0;
    }

    @Override // ru.dahl.messenger.wall.data.entity.PostOrBuilder
    public int getDate() {
        return this.date_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDate(int i) {
        this.date_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDate() {
        this.date_ = 0;
    }

    public static Post parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Post parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Post parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Post parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Post parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Post parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Post parseFrom(InputStream inputStream) throws IOException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Post parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Post parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Post) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Post parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Post) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Post parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Post parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Post) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Post post) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(post);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements PostOrBuilder {
        private Builder() {
            super(Post.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.wall.data.entity.PostOrBuilder
        public long getChannelId() {
            return ((Post) this.instance).getChannelId();
        }

        public Builder setChannelId(long j) {
            copyOnWrite();
            ((Post) this.instance).setChannelId(j);
            return this;
        }

        public Builder clearChannelId() {
            copyOnWrite();
            ((Post) this.instance).clearChannelId();
            return this;
        }

        @Override // ru.dahl.messenger.wall.data.entity.PostOrBuilder
        public int getPostId() {
            return ((Post) this.instance).getPostId();
        }

        public Builder setPostId(int i) {
            copyOnWrite();
            ((Post) this.instance).setPostId(i);
            return this;
        }

        public Builder clearPostId() {
            copyOnWrite();
            ((Post) this.instance).clearPostId();
            return this;
        }

        @Override // ru.dahl.messenger.wall.data.entity.PostOrBuilder
        public int getDate() {
            return ((Post) this.instance).getDate();
        }

        public Builder setDate(int i) {
            copyOnWrite();
            ((Post) this.instance).setDate(i);
            return this;
        }

        public Builder clearDate() {
            copyOnWrite();
            ((Post) this.instance).clearDate();
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.data.entity.Post$1, reason: invalid class name */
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
                return new Post();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0002\u0002\u0004\u0003\u0004", new Object[]{"channelId_", "postId_", "date_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (Post.class) {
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
        Post post = new Post();
        DEFAULT_INSTANCE = post;
        GeneratedMessageLite.registerDefaultInstance(Post.class, post);
    }

    public static Post getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

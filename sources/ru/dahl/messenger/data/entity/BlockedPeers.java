package ru.dahl.messenger.data.entity;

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

/* JADX INFO: loaded from: classes5.dex */
public final class BlockedPeers extends GeneratedMessageLite implements BlockedPeersOrBuilder {
    public static final int DATE_FIELD_NUMBER = 2;
    private static final BlockedPeers DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile Parser PARSER;
    private long date_;
    private int idMemoizedSerializedSize = -1;
    private Internal.LongList id_ = GeneratedMessageLite.emptyLongList();

    private BlockedPeers() {
    }

    @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
    public List<Long> getIdList() {
        return this.id_;
    }

    @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
    public int getIdCount() {
        return this.id_.size();
    }

    @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
    public long getId(int i) {
        return this.id_.getLong(i);
    }

    private void ensureIdIsMutable() {
        Internal.LongList longList = this.id_;
        if (longList.isModifiable()) {
            return;
        }
        this.id_ = GeneratedMessageLite.mutableCopy(longList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(int i, long j) {
        ensureIdIsMutable();
        this.id_.setLong(i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addId(long j) {
        ensureIdIsMutable();
        this.id_.addLong(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllId(Iterable<? extends Long> iterable) {
        ensureIdIsMutable();
        AbstractMessageLite.addAll(iterable, this.id_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = GeneratedMessageLite.emptyLongList();
    }

    @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
    public long getDate() {
        return this.date_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDate(long j) {
        this.date_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDate() {
        this.date_ = 0L;
    }

    public static BlockedPeers parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static BlockedPeers parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BlockedPeers parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BlockedPeers parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BlockedPeers parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BlockedPeers parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BlockedPeers parseFrom(InputStream inputStream) throws IOException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BlockedPeers parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BlockedPeers parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BlockedPeers) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BlockedPeers parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BlockedPeers) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BlockedPeers parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BlockedPeers parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BlockedPeers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(BlockedPeers blockedPeers) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(blockedPeers);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements BlockedPeersOrBuilder {
        private Builder() {
            super(BlockedPeers.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
        public List<Long> getIdList() {
            return Collections.unmodifiableList(((BlockedPeers) this.instance).getIdList());
        }

        @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
        public int getIdCount() {
            return ((BlockedPeers) this.instance).getIdCount();
        }

        @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
        public long getId(int i) {
            return ((BlockedPeers) this.instance).getId(i);
        }

        public Builder setId(int i, long j) {
            copyOnWrite();
            ((BlockedPeers) this.instance).setId(i, j);
            return this;
        }

        public Builder addId(long j) {
            copyOnWrite();
            ((BlockedPeers) this.instance).addId(j);
            return this;
        }

        public Builder addAllId(Iterable<? extends Long> iterable) {
            copyOnWrite();
            ((BlockedPeers) this.instance).addAllId(iterable);
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((BlockedPeers) this.instance).clearId();
            return this;
        }

        @Override // ru.dahl.messenger.data.entity.BlockedPeersOrBuilder
        public long getDate() {
            return ((BlockedPeers) this.instance).getDate();
        }

        public Builder setDate(long j) {
            copyOnWrite();
            ((BlockedPeers) this.instance).setDate(j);
            return this;
        }

        public Builder clearDate() {
            copyOnWrite();
            ((BlockedPeers) this.instance).clearDate();
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.data.entity.BlockedPeers$1, reason: invalid class name */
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
                return new BlockedPeers();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001%\u0002\u0002", new Object[]{"id_", "date_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (BlockedPeers.class) {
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
        BlockedPeers blockedPeers = new BlockedPeers();
        DEFAULT_INSTANCE = blockedPeers;
        GeneratedMessageLite.registerDefaultInstance(BlockedPeers.class, blockedPeers);
    }

    public static BlockedPeers getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

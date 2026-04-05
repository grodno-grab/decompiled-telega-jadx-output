package ru.dahl.messenger.dc.entity;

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
public final class DcOptions extends GeneratedMessageLite implements DcOptionsOrBuilder {
    private static final DcOptions DEFAULT_INSTANCE;
    private static volatile Parser PARSER = null;
    public static final int TRANSPORTS_FIELD_NUMBER = 2;
    public static final int USE_PFS_FIELD_NUMBER = 1;
    private Internal.ProtobufList transports_ = GeneratedMessageLite.emptyProtobufList();
    private boolean usePfs_;

    private DcOptions() {
    }

    @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
    public boolean getUsePfs() {
        return this.usePfs_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUsePfs(boolean z) {
        this.usePfs_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUsePfs() {
        this.usePfs_ = false;
    }

    @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
    public List<String> getTransportsList() {
        return this.transports_;
    }

    @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
    public int getTransportsCount() {
        return this.transports_.size();
    }

    @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
    public String getTransports(int i) {
        return (String) this.transports_.get(i);
    }

    @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
    public ByteString getTransportsBytes(int i) {
        return ByteString.copyFromUtf8((String) this.transports_.get(i));
    }

    private void ensureTransportsIsMutable() {
        Internal.ProtobufList protobufList = this.transports_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.transports_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransports(int i, String str) {
        str.getClass();
        ensureTransportsIsMutable();
        this.transports_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTransports(String str) {
        str.getClass();
        ensureTransportsIsMutable();
        this.transports_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTransports(Iterable<String> iterable) {
        ensureTransportsIsMutable();
        AbstractMessageLite.addAll(iterable, this.transports_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransports() {
        this.transports_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTransportsBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureTransportsIsMutable();
        this.transports_.add(byteString.toStringUtf8());
    }

    public static DcOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DcOptions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DcOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DcOptions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DcOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DcOptions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DcOptions parseFrom(InputStream inputStream) throws IOException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DcOptions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DcOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DcOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DcOptions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DcOptions parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DcOptions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(DcOptions dcOptions) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(dcOptions);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements DcOptionsOrBuilder {
        private Builder() {
            super(DcOptions.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
        public boolean getUsePfs() {
            return ((DcOptions) this.instance).getUsePfs();
        }

        public Builder setUsePfs(boolean z) {
            copyOnWrite();
            ((DcOptions) this.instance).setUsePfs(z);
            return this;
        }

        public Builder clearUsePfs() {
            copyOnWrite();
            ((DcOptions) this.instance).clearUsePfs();
            return this;
        }

        @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
        public List<String> getTransportsList() {
            return Collections.unmodifiableList(((DcOptions) this.instance).getTransportsList());
        }

        @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
        public int getTransportsCount() {
            return ((DcOptions) this.instance).getTransportsCount();
        }

        @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
        public String getTransports(int i) {
            return ((DcOptions) this.instance).getTransports(i);
        }

        @Override // ru.dahl.messenger.dc.entity.DcOptionsOrBuilder
        public ByteString getTransportsBytes(int i) {
            return ((DcOptions) this.instance).getTransportsBytes(i);
        }

        public Builder setTransports(int i, String str) {
            copyOnWrite();
            ((DcOptions) this.instance).setTransports(i, str);
            return this;
        }

        public Builder addTransports(String str) {
            copyOnWrite();
            ((DcOptions) this.instance).addTransports(str);
            return this;
        }

        public Builder addAllTransports(Iterable<String> iterable) {
            copyOnWrite();
            ((DcOptions) this.instance).addAllTransports(iterable);
            return this;
        }

        public Builder clearTransports() {
            copyOnWrite();
            ((DcOptions) this.instance).clearTransports();
            return this;
        }

        public Builder addTransportsBytes(ByteString byteString) {
            copyOnWrite();
            ((DcOptions) this.instance).addTransportsBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.entity.DcOptions$1, reason: invalid class name */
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
                return new DcOptions();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0007\u0002Ț", new Object[]{"usePfs_", "transports_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (DcOptions.class) {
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
        DcOptions dcOptions = new DcOptions();
        DEFAULT_INSTANCE = dcOptions;
        GeneratedMessageLite.registerDefaultInstance(DcOptions.class, dcOptions);
    }

    public static DcOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

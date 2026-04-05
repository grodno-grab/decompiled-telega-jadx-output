package ru.dahl.messenger.dc.entity;

import com.google.protobuf.AbstractMessageLite;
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
public final class DcAddress extends GeneratedMessageLite implements DcAddressOrBuilder {
    private static final DcAddress DEFAULT_INSTANCE;
    public static final int HOST_FIELD_NUMBER = 1;
    public static final int IPV6_FIELD_NUMBER = 3;
    private static volatile Parser PARSER = null;
    public static final int PORT_FIELD_NUMBER = 2;
    private String host_ = "";
    private boolean ipv6_;
    private int port_;

    private DcAddress() {
    }

    @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
    public String getHost() {
        return this.host_;
    }

    @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
    public ByteString getHostBytes() {
        return ByteString.copyFromUtf8(this.host_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHost(String str) {
        str.getClass();
        this.host_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHost() {
        this.host_ = getDefaultInstance().getHost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHostBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.host_ = byteString.toStringUtf8();
    }

    @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
    public int getPort() {
        return this.port_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPort(int i) {
        this.port_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPort() {
        this.port_ = 0;
    }

    @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
    public boolean getIpv6() {
        return this.ipv6_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIpv6(boolean z) {
        this.ipv6_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIpv6() {
        this.ipv6_ = false;
    }

    public static DcAddress parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DcAddress parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DcAddress parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DcAddress parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DcAddress parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DcAddress parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DcAddress parseFrom(InputStream inputStream) throws IOException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DcAddress parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DcAddress parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DcAddress) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DcAddress parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcAddress) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DcAddress parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DcAddress parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcAddress) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(DcAddress dcAddress) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(dcAddress);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements DcAddressOrBuilder {
        private Builder() {
            super(DcAddress.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
        public String getHost() {
            return ((DcAddress) this.instance).getHost();
        }

        @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
        public ByteString getHostBytes() {
            return ((DcAddress) this.instance).getHostBytes();
        }

        public Builder setHost(String str) {
            copyOnWrite();
            ((DcAddress) this.instance).setHost(str);
            return this;
        }

        public Builder clearHost() {
            copyOnWrite();
            ((DcAddress) this.instance).clearHost();
            return this;
        }

        public Builder setHostBytes(ByteString byteString) {
            copyOnWrite();
            ((DcAddress) this.instance).setHostBytes(byteString);
            return this;
        }

        @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
        public int getPort() {
            return ((DcAddress) this.instance).getPort();
        }

        public Builder setPort(int i) {
            copyOnWrite();
            ((DcAddress) this.instance).setPort(i);
            return this;
        }

        public Builder clearPort() {
            copyOnWrite();
            ((DcAddress) this.instance).clearPort();
            return this;
        }

        @Override // ru.dahl.messenger.dc.entity.DcAddressOrBuilder
        public boolean getIpv6() {
            return ((DcAddress) this.instance).getIpv6();
        }

        public Builder setIpv6(boolean z) {
            copyOnWrite();
            ((DcAddress) this.instance).setIpv6(z);
            return this;
        }

        public Builder clearIpv6() {
            copyOnWrite();
            ((DcAddress) this.instance).clearIpv6();
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.entity.DcAddress$1, reason: invalid class name */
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
                return new DcAddress();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0007", new Object[]{"host_", "port_", "ipv6_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (DcAddress.class) {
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
        DcAddress dcAddress = new DcAddress();
        DEFAULT_INSTANCE = dcAddress;
        GeneratedMessageLite.registerDefaultInstance(DcAddress.class, dcAddress);
    }

    public static DcAddress getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

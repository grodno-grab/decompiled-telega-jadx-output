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
import ru.dahl.messenger.dc.entity.DcAddress;

/* JADX INFO: loaded from: classes5.dex */
public final class Datacenter extends GeneratedMessageLite implements DatacenterOrBuilder {
    public static final int ADDRESSES_FIELD_NUMBER = 2;
    private static final Datacenter DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile Parser PARSER;
    private Internal.ProtobufList addresses_ = GeneratedMessageLite.emptyProtobufList();
    private int id_;

    private Datacenter() {
    }

    @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
    public int getId() {
        return this.id_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(int i) {
        this.id_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = 0;
    }

    @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
    public List<DcAddress> getAddressesList() {
        return this.addresses_;
    }

    public List<? extends DcAddressOrBuilder> getAddressesOrBuilderList() {
        return this.addresses_;
    }

    @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
    public int getAddressesCount() {
        return this.addresses_.size();
    }

    @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
    public DcAddress getAddresses(int i) {
        return (DcAddress) this.addresses_.get(i);
    }

    public DcAddressOrBuilder getAddressesOrBuilder(int i) {
        return (DcAddressOrBuilder) this.addresses_.get(i);
    }

    private void ensureAddressesIsMutable() {
        Internal.ProtobufList protobufList = this.addresses_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.addresses_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddresses(int i, DcAddress dcAddress) {
        dcAddress.getClass();
        ensureAddressesIsMutable();
        this.addresses_.set(i, dcAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAddresses(DcAddress dcAddress) {
        dcAddress.getClass();
        ensureAddressesIsMutable();
        this.addresses_.add(dcAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAddresses(int i, DcAddress dcAddress) {
        dcAddress.getClass();
        ensureAddressesIsMutable();
        this.addresses_.add(i, dcAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAddresses(Iterable<? extends DcAddress> iterable) {
        ensureAddressesIsMutable();
        AbstractMessageLite.addAll(iterable, this.addresses_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddresses() {
        this.addresses_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAddresses(int i) {
        ensureAddressesIsMutable();
        this.addresses_.remove(i);
    }

    public static Datacenter parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Datacenter parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Datacenter parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Datacenter parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Datacenter parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Datacenter parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Datacenter parseFrom(InputStream inputStream) throws IOException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Datacenter parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Datacenter parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Datacenter) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Datacenter parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Datacenter) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Datacenter parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Datacenter parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Datacenter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Datacenter datacenter) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(datacenter);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements DatacenterOrBuilder {
        private Builder() {
            super(Datacenter.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
        public int getId() {
            return ((Datacenter) this.instance).getId();
        }

        public Builder setId(int i) {
            copyOnWrite();
            ((Datacenter) this.instance).setId(i);
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((Datacenter) this.instance).clearId();
            return this;
        }

        @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
        public List<DcAddress> getAddressesList() {
            return Collections.unmodifiableList(((Datacenter) this.instance).getAddressesList());
        }

        @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
        public int getAddressesCount() {
            return ((Datacenter) this.instance).getAddressesCount();
        }

        @Override // ru.dahl.messenger.dc.entity.DatacenterOrBuilder
        public DcAddress getAddresses(int i) {
            return ((Datacenter) this.instance).getAddresses(i);
        }

        public Builder setAddresses(int i, DcAddress dcAddress) {
            copyOnWrite();
            ((Datacenter) this.instance).setAddresses(i, dcAddress);
            return this;
        }

        public Builder setAddresses(int i, DcAddress.Builder builder) {
            copyOnWrite();
            ((Datacenter) this.instance).setAddresses(i, (DcAddress) builder.m806build());
            return this;
        }

        public Builder addAddresses(DcAddress dcAddress) {
            copyOnWrite();
            ((Datacenter) this.instance).addAddresses(dcAddress);
            return this;
        }

        public Builder addAddresses(int i, DcAddress dcAddress) {
            copyOnWrite();
            ((Datacenter) this.instance).addAddresses(i, dcAddress);
            return this;
        }

        public Builder addAddresses(DcAddress.Builder builder) {
            copyOnWrite();
            ((Datacenter) this.instance).addAddresses((DcAddress) builder.m806build());
            return this;
        }

        public Builder addAddresses(int i, DcAddress.Builder builder) {
            copyOnWrite();
            ((Datacenter) this.instance).addAddresses(i, (DcAddress) builder.m806build());
            return this;
        }

        public Builder addAllAddresses(Iterable<? extends DcAddress> iterable) {
            copyOnWrite();
            ((Datacenter) this.instance).addAllAddresses(iterable);
            return this;
        }

        public Builder clearAddresses() {
            copyOnWrite();
            ((Datacenter) this.instance).clearAddresses();
            return this;
        }

        public Builder removeAddresses(int i) {
            copyOnWrite();
            ((Datacenter) this.instance).removeAddresses(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.entity.Datacenter$1, reason: invalid class name */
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
                return new Datacenter();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b", new Object[]{"id_", "addresses_", DcAddress.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (Datacenter.class) {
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
        Datacenter datacenter = new Datacenter();
        DEFAULT_INSTANCE = datacenter;
        GeneratedMessageLite.registerDefaultInstance(Datacenter.class, datacenter);
    }

    public static Datacenter getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

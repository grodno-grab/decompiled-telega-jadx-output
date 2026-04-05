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
import ru.dahl.messenger.dc.entity.Datacenter;
import ru.dahl.messenger.dc.entity.DcOptions;

/* JADX INFO: loaded from: classes5.dex */
public final class DcConfiguration extends GeneratedMessageLite implements DcConfigurationOrBuilder {
    public static final int DCS_FIELD_NUMBER = 2;
    private static final DcConfiguration DEFAULT_INSTANCE;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile Parser PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private Internal.ProtobufList dcs_ = GeneratedMessageLite.emptyProtobufList();
    private DcOptions options_;
    private int version_;

    private DcConfiguration() {
    }

    @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
    public int getVersion() {
        return this.version_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(int i) {
        this.version_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = 0;
    }

    @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
    public List<Datacenter> getDcsList() {
        return this.dcs_;
    }

    public List<? extends DatacenterOrBuilder> getDcsOrBuilderList() {
        return this.dcs_;
    }

    @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
    public int getDcsCount() {
        return this.dcs_.size();
    }

    @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
    public Datacenter getDcs(int i) {
        return (Datacenter) this.dcs_.get(i);
    }

    public DatacenterOrBuilder getDcsOrBuilder(int i) {
        return (DatacenterOrBuilder) this.dcs_.get(i);
    }

    private void ensureDcsIsMutable() {
        Internal.ProtobufList protobufList = this.dcs_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.dcs_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDcs(int i, Datacenter datacenter) {
        datacenter.getClass();
        ensureDcsIsMutable();
        this.dcs_.set(i, datacenter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDcs(Datacenter datacenter) {
        datacenter.getClass();
        ensureDcsIsMutable();
        this.dcs_.add(datacenter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDcs(int i, Datacenter datacenter) {
        datacenter.getClass();
        ensureDcsIsMutable();
        this.dcs_.add(i, datacenter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDcs(Iterable<? extends Datacenter> iterable) {
        ensureDcsIsMutable();
        AbstractMessageLite.addAll(iterable, this.dcs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDcs() {
        this.dcs_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDcs(int i) {
        ensureDcsIsMutable();
        this.dcs_.remove(i);
    }

    @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
    public boolean hasOptions() {
        return this.options_ != null;
    }

    @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
    public DcOptions getOptions() {
        DcOptions dcOptions = this.options_;
        return dcOptions == null ? DcOptions.getDefaultInstance() : dcOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(DcOptions dcOptions) {
        dcOptions.getClass();
        this.options_ = dcOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DcOptions dcOptions) {
        dcOptions.getClass();
        DcOptions dcOptions2 = this.options_;
        if (dcOptions2 != null && dcOptions2 != DcOptions.getDefaultInstance()) {
            this.options_ = (DcOptions) ((DcOptions.Builder) DcOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) dcOptions)).buildPartial();
        } else {
            this.options_ = dcOptions;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
    }

    public static DcConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DcConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DcConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DcConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DcConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DcConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DcConfiguration parseFrom(InputStream inputStream) throws IOException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DcConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DcConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DcConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DcConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DcConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DcConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DcConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(DcConfiguration dcConfiguration) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(dcConfiguration);
    }

    public static final class Builder extends GeneratedMessageLite.Builder implements DcConfigurationOrBuilder {
        private Builder() {
            super(DcConfiguration.DEFAULT_INSTANCE);
        }

        @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
        public int getVersion() {
            return ((DcConfiguration) this.instance).getVersion();
        }

        public Builder setVersion(int i) {
            copyOnWrite();
            ((DcConfiguration) this.instance).setVersion(i);
            return this;
        }

        public Builder clearVersion() {
            copyOnWrite();
            ((DcConfiguration) this.instance).clearVersion();
            return this;
        }

        @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
        public List<Datacenter> getDcsList() {
            return Collections.unmodifiableList(((DcConfiguration) this.instance).getDcsList());
        }

        @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
        public int getDcsCount() {
            return ((DcConfiguration) this.instance).getDcsCount();
        }

        @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
        public Datacenter getDcs(int i) {
            return ((DcConfiguration) this.instance).getDcs(i);
        }

        public Builder setDcs(int i, Datacenter datacenter) {
            copyOnWrite();
            ((DcConfiguration) this.instance).setDcs(i, datacenter);
            return this;
        }

        public Builder setDcs(int i, Datacenter.Builder builder) {
            copyOnWrite();
            ((DcConfiguration) this.instance).setDcs(i, (Datacenter) builder.m806build());
            return this;
        }

        public Builder addDcs(Datacenter datacenter) {
            copyOnWrite();
            ((DcConfiguration) this.instance).addDcs(datacenter);
            return this;
        }

        public Builder addDcs(int i, Datacenter datacenter) {
            copyOnWrite();
            ((DcConfiguration) this.instance).addDcs(i, datacenter);
            return this;
        }

        public Builder addDcs(Datacenter.Builder builder) {
            copyOnWrite();
            ((DcConfiguration) this.instance).addDcs((Datacenter) builder.m806build());
            return this;
        }

        public Builder addDcs(int i, Datacenter.Builder builder) {
            copyOnWrite();
            ((DcConfiguration) this.instance).addDcs(i, (Datacenter) builder.m806build());
            return this;
        }

        public Builder addAllDcs(Iterable<? extends Datacenter> iterable) {
            copyOnWrite();
            ((DcConfiguration) this.instance).addAllDcs(iterable);
            return this;
        }

        public Builder clearDcs() {
            copyOnWrite();
            ((DcConfiguration) this.instance).clearDcs();
            return this;
        }

        public Builder removeDcs(int i) {
            copyOnWrite();
            ((DcConfiguration) this.instance).removeDcs(i);
            return this;
        }

        @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
        public boolean hasOptions() {
            return ((DcConfiguration) this.instance).hasOptions();
        }

        @Override // ru.dahl.messenger.dc.entity.DcConfigurationOrBuilder
        public DcOptions getOptions() {
            return ((DcConfiguration) this.instance).getOptions();
        }

        public Builder setOptions(DcOptions dcOptions) {
            copyOnWrite();
            ((DcConfiguration) this.instance).setOptions(dcOptions);
            return this;
        }

        public Builder setOptions(DcOptions.Builder builder) {
            copyOnWrite();
            ((DcConfiguration) this.instance).setOptions((DcOptions) builder.m806build());
            return this;
        }

        public Builder mergeOptions(DcOptions dcOptions) {
            copyOnWrite();
            ((DcConfiguration) this.instance).mergeOptions(dcOptions);
            return this;
        }

        public Builder clearOptions() {
            copyOnWrite();
            ((DcConfiguration) this.instance).clearOptions();
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.entity.DcConfiguration$1, reason: invalid class name */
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
                return new DcConfiguration();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002\u001b\u0003\t", new Object[]{"version_", "dcs_", Datacenter.class, "options_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (DcConfiguration.class) {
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
        DcConfiguration dcConfiguration = new DcConfiguration();
        DEFAULT_INSTANCE = dcConfiguration;
        GeneratedMessageLite.registerDefaultInstance(DcConfiguration.class, dcConfiguration);
    }

    public static DcConfiguration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}

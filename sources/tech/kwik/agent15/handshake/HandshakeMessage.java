package tech.kwik.agent15.handshake;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.alert.IllegalParameterAlert;
import tech.kwik.agent15.extension.ApplicationLayerProtocolNegotiationExtension;
import tech.kwik.agent15.extension.CertificateAuthoritiesExtension;
import tech.kwik.agent15.extension.ClientHelloPreSharedKeyExtension;
import tech.kwik.agent15.extension.EarlyDataExtension;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.ExtensionParser;
import tech.kwik.agent15.extension.KeyShareExtension;
import tech.kwik.agent15.extension.PskKeyExchangeModesExtension;
import tech.kwik.agent15.extension.ServerNameExtension;
import tech.kwik.agent15.extension.ServerPreSharedKeyExtension;
import tech.kwik.agent15.extension.SignatureAlgorithmsExtension;
import tech.kwik.agent15.extension.SupportedGroupsExtension;
import tech.kwik.agent15.extension.SupportedVersionsExtension;
import tech.kwik.agent15.extension.UnknownExtension;
import tech.kwik.agent15.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HandshakeMessage {
    public abstract byte[] getBytes();

    public abstract TlsConstants.HandshakeType getType();

    protected int parseHandshakeHeader(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType, int i) {
        if (byteBuffer.remaining() < 4) {
            throw new DecodeErrorException("handshake message underflow");
        }
        if ((byteBuffer.get() & 255) != handshakeType.value) {
            throw new IllegalStateException();
        }
        int i2 = ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
        if (i2 + 4 < i) {
            throw new DecodeErrorException(getClass().getSimpleName() + " can't be less than " + i + " bytes");
        }
        if (byteBuffer.remaining() >= i2) {
            return i2;
        }
        throw new DecodeErrorException("handshake message underflow");
    }

    static List parseExtensions(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType) {
        return parseExtensions(byteBuffer, handshakeType, null);
    }

    static List parseExtensions(ByteBuffer byteBuffer, final TlsConstants.HandshakeType handshakeType, ExtensionParser extensionParser) {
        if (byteBuffer.remaining() < 2) {
            throw new DecodeErrorException("Extension field must be at least 2 bytes long");
        }
        ArrayList arrayList = new ArrayList();
        int i = byteBuffer.getShort() & 65535;
        if (byteBuffer.remaining() < i) {
            throw new DecodeErrorException("Extensions too short");
        }
        while (i >= 4) {
            int i2 = byteBuffer.getShort() & 65535;
            int i3 = byteBuffer.getShort() & 65535;
            int i4 = i - 4;
            if (i3 > i4) {
                throw new DecodeErrorException("Extension length exceeds extensions length");
            }
            int iPosition = byteBuffer.position();
            if (i2 == TlsConstants.ExtensionType.server_name.value) {
                arrayList.add(new ServerNameExtension(byteBuffer));
            } else if (i2 == TlsConstants.ExtensionType.supported_groups.value) {
                arrayList.add(new SupportedGroupsExtension(byteBuffer));
            } else if (i2 == TlsConstants.ExtensionType.signature_algorithms.value) {
                arrayList.add(new SignatureAlgorithmsExtension(byteBuffer));
            } else if (i2 == TlsConstants.ExtensionType.application_layer_protocol_negotiation.value) {
                arrayList.add(new ApplicationLayerProtocolNegotiationExtension(byteBuffer));
            } else if (i2 == TlsConstants.ExtensionType.pre_shared_key.value) {
                if (handshakeType == TlsConstants.HandshakeType.server_hello) {
                    arrayList.add(new ServerPreSharedKeyExtension().parse(byteBuffer));
                } else if (handshakeType == TlsConstants.HandshakeType.client_hello) {
                    arrayList.add(new ClientHelloPreSharedKeyExtension().parse(byteBuffer));
                } else {
                    throw new IllegalParameterAlert("Extension not allowed in " + Arrays.stream(TlsConstants.HandshakeType.values()).filter(new Predicate() { // from class: tech.kwik.agent15.handshake.HandshakeMessage$$ExternalSyntheticLambda0
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return HandshakeMessage.lambda$parseExtensions$0(handshakeType, (TlsConstants.HandshakeType) obj);
                        }
                    }).findFirst().get());
                }
            } else if (i2 == TlsConstants.ExtensionType.early_data.value) {
                arrayList.add(new EarlyDataExtension(byteBuffer, handshakeType));
            } else if (i2 == TlsConstants.ExtensionType.supported_versions.value) {
                arrayList.add(new SupportedVersionsExtension(byteBuffer, handshakeType));
            } else if (i2 == TlsConstants.ExtensionType.psk_key_exchange_modes.value) {
                arrayList.add(new PskKeyExchangeModesExtension(byteBuffer));
            } else if (i2 == TlsConstants.ExtensionType.certificate_authorities.value) {
                arrayList.add(new CertificateAuthoritiesExtension(byteBuffer));
            } else if (i2 == TlsConstants.ExtensionType.key_share.value) {
                arrayList.add(new KeyShareExtension(byteBuffer, handshakeType));
            } else {
                Extension extensionApply = extensionParser != null ? extensionParser.apply(byteBuffer, handshakeType) : null;
                if (extensionApply != null) {
                    arrayList.add(extensionApply);
                } else {
                    Logger.debug("Unsupported extension, type is: " + i2);
                    arrayList.add(new UnknownExtension().parse(byteBuffer));
                }
            }
            if (byteBuffer.position() - iPosition != i3 + 4) {
                throw new DecodeErrorException("Incorrect extension length");
            }
            i = i4 - i3;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$parseExtensions$0(TlsConstants.HandshakeType handshakeType, TlsConstants.HandshakeType handshakeType2) {
        return handshakeType2.value == handshakeType.value;
    }

    public static int findPositionLastExtension(ByteBuffer byteBuffer) {
        int i = byteBuffer.getShort() & 65535;
        int iPosition = 0;
        while (i > 4) {
            iPosition = byteBuffer.position();
            byteBuffer.getShort();
            int i2 = byteBuffer.getShort() & 65535;
            byteBuffer.get(new byte[i2]);
            i -= i2 + 4;
        }
        return iPosition;
    }
}

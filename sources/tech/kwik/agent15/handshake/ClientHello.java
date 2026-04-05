package tech.kwik.agent15.handshake;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import tech.kwik.agent15.BinderCalculator;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.alert.IllegalParameterAlert;
import tech.kwik.agent15.extension.ClientHelloPreSharedKeyExtension;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.ExtensionParser;
import tech.kwik.agent15.extension.KeyShareExtension;
import tech.kwik.agent15.extension.PreSharedKeyExtension;
import tech.kwik.agent15.extension.PskKeyExchangeModesExtension;
import tech.kwik.agent15.extension.ServerNameExtension;
import tech.kwik.agent15.extension.SignatureAlgorithmsExtension;
import tech.kwik.agent15.extension.SupportedGroupsExtension;
import tech.kwik.agent15.extension.SupportedVersionsExtension;

/* JADX INFO: loaded from: classes5.dex */
public class ClientHello extends HandshakeMessage {
    public static final List SUPPORTED_CIPHERS = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{TlsConstants.CipherSuite.TLS_AES_128_GCM_SHA256});
    private static final List SUPPORTED_SIGNATURES = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{TlsConstants.SignatureScheme.rsa_pss_rsae_sha256});
    private static Random random = new Random();
    private static SecureRandom secureRandom = new SecureRandom();
    private List cipherSuites;
    private byte[] clientRandom;
    private final byte[] data;
    private List extensions;
    private final int pskExtensionStartPosition;

    public enum PskKeyEstablishmentMode {
        none,
        PSKonly,
        PSKwithDHE,
        both
    }

    public ClientHello(ByteBuffer byteBuffer, ExtensionParser extensionParser) throws IllegalParameterAlert, DecodeErrorException {
        this.cipherSuites = new ArrayList();
        int iPosition = byteBuffer.position();
        if (byteBuffer.remaining() < 4) {
            throw new DecodeErrorException("message underflow");
        }
        if (byteBuffer.remaining() < 47) {
            throw new DecodeErrorException("message underflow");
        }
        if (byteBuffer.get() != TlsConstants.HandshakeType.client_hello.value) {
            throw new RuntimeException();
        }
        if (byteBuffer.remaining() < (((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255))) {
            throw new DecodeErrorException("message underflow");
        }
        if (byteBuffer.getShort() != 771) {
            throw new DecodeErrorException("legacy version must be 0303");
        }
        byte[] bArr = new byte[32];
        this.clientRandom = bArr;
        byteBuffer.get(bArr);
        int i = byteBuffer.get();
        if (i > 0) {
            byteBuffer.get(new byte[i]);
        }
        short s = byteBuffer.getShort();
        for (int i2 = 0; i2 < s; i2 += 2) {
            final short s2 = byteBuffer.getShort();
            Arrays.stream(TlsConstants.CipherSuite.values()).filter(new Predicate() { // from class: tech.kwik.agent15.handshake.ClientHello$$ExternalSyntheticLambda5
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ClientHello.lambda$new$0(s2, (TlsConstants.CipherSuite) obj);
                }
            }).findFirst().ifPresent(new Consumer() { // from class: tech.kwik.agent15.handshake.ClientHello$$ExternalSyntheticLambda6
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$new$1((TlsConstants.CipherSuite) obj);
                }
            });
        }
        byte b = byteBuffer.get();
        byte b2 = byteBuffer.get();
        if (b != 1 || b2 != 0) {
            throw new IllegalParameterAlert("Invalid legacy compression method");
        }
        int iPosition2 = byteBuffer.position();
        List extensions = HandshakeMessage.parseExtensions(byteBuffer, TlsConstants.HandshakeType.client_hello, extensionParser);
        this.extensions = extensions;
        if (extensions.stream().anyMatch(new Predicate() { // from class: tech.kwik.agent15.handshake.ClientHello$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ClientHello.lambda$new$2((Extension) obj);
            }
        })) {
            this.pskExtensionStartPosition = HandshakeMessage.findPositionLastExtension(byteBuffer);
            List list = this.extensions;
            if (!(list.get(list.size() - 1) instanceof PreSharedKeyExtension)) {
                throw new IllegalParameterAlert("pre_shared_key extension MUST be the last extension in the ClientHello");
            }
        } else {
            this.pskExtensionStartPosition = -1;
        }
        byte[] bArr2 = new byte[byteBuffer.position() - iPosition];
        this.data = bArr2;
        byteBuffer.get(bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(int i, TlsConstants.CipherSuite cipherSuite) {
        return cipherSuite.value == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(TlsConstants.CipherSuite cipherSuite) {
        this.cipherSuites.add(cipherSuite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$2(Extension extension) {
        return extension instanceof PreSharedKeyExtension;
    }

    public ClientHello(String str, PublicKey publicKey, boolean z, List list, List list2, TlsConstants.NamedGroup namedGroup, List list3, BinderCalculator binderCalculator, PskKeyEstablishmentMode pskKeyEstablishmentMode) {
        byte[] bArr;
        new ArrayList();
        this.cipherSuites = list;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3000);
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.put(new byte[3]);
        byteBufferAllocate.put((byte) 3);
        byteBufferAllocate.put((byte) 3);
        byte[] bArr2 = new byte[32];
        this.clientRandom = bArr2;
        secureRandom.nextBytes(bArr2);
        byteBufferAllocate.put(this.clientRandom);
        if (z) {
            bArr = new byte[32];
            random.nextBytes(bArr);
        } else {
            bArr = new byte[0];
        }
        byteBufferAllocate.put((byte) bArr.length);
        if (bArr.length > 0) {
            byteBufferAllocate.put(bArr);
        }
        byteBufferAllocate.putShort((short) (list.size() * 2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byteBufferAllocate.putShort(((TlsConstants.CipherSuite) it.next()).value);
        }
        byteBufferAllocate.put(new byte[]{1, 0});
        ServerNameExtension serverNameExtension = new ServerNameExtension(str);
        TlsConstants.HandshakeType handshakeType = TlsConstants.HandshakeType.client_hello;
        Extension[] extensionArr = {serverNameExtension, new SupportedVersionsExtension(handshakeType), new SupportedGroupsExtension(namedGroup), new SignatureAlgorithmsExtension(list2), new KeyShareExtension(publicKey, namedGroup, handshakeType)};
        ArrayList arrayList = new ArrayList();
        this.extensions = arrayList;
        arrayList.addAll(TypefaceCompat$$ExternalSyntheticBackport2.m(extensionArr));
        if (pskKeyEstablishmentMode != PskKeyEstablishmentMode.none) {
            this.extensions.add(createPskKeyExchangeModesExtension(pskKeyEstablishmentMode));
        }
        this.extensions.addAll(list3);
        byteBufferAllocate.putShort((short) this.extensions.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.handshake.ClientHello$$ExternalSyntheticLambda4
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ClientHello.lambda$new$3((Extension) obj);
            }
        }).sum());
        ClientHelloPreSharedKeyExtension clientHelloPreSharedKeyExtension = null;
        int iPosition = -1;
        for (Extension extension : this.extensions) {
            if (extension instanceof ClientHelloPreSharedKeyExtension) {
                clientHelloPreSharedKeyExtension = (ClientHelloPreSharedKeyExtension) extension;
                iPosition = byteBufferAllocate.position();
            }
            byteBufferAllocate.put(extension.getBytes());
        }
        this.pskExtensionStartPosition = iPosition;
        int iPosition2 = byteBufferAllocate.position();
        byteBufferAllocate.putShort(2, (short) (iPosition2 - 4));
        byte[] bArr3 = new byte[iPosition2];
        this.data = bArr3;
        byteBufferAllocate.get(bArr3);
        if (clientHelloPreSharedKeyExtension != null) {
            if (binderCalculator == null) {
                throw new IllegalArgumentException("BinderCalculator cannot be null when ClientHelloPreSharedKeyExtension is present");
            }
            clientHelloPreSharedKeyExtension.calculateBinder(bArr3, iPosition, binderCalculator);
            byteBufferAllocate.put(clientHelloPreSharedKeyExtension.getBytes());
            byteBufferAllocate.get(bArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$3(Extension extension) {
        return extension.getBytes().length;
    }

    /* JADX INFO: renamed from: tech.kwik.agent15.handshake.ClientHello$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$agent15$handshake$ClientHello$PskKeyEstablishmentMode;

        static {
            int[] iArr = new int[PskKeyEstablishmentMode.values().length];
            $SwitchMap$tech$kwik$agent15$handshake$ClientHello$PskKeyEstablishmentMode = iArr;
            try {
                iArr[PskKeyEstablishmentMode.PSKonly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$agent15$handshake$ClientHello$PskKeyEstablishmentMode[PskKeyEstablishmentMode.PSKwithDHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$agent15$handshake$ClientHello$PskKeyEstablishmentMode[PskKeyEstablishmentMode.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private PskKeyExchangeModesExtension createPskKeyExchangeModesExtension(PskKeyEstablishmentMode pskKeyEstablishmentMode) {
        int i = AnonymousClass1.$SwitchMap$tech$kwik$agent15$handshake$ClientHello$PskKeyEstablishmentMode[pskKeyEstablishmentMode.ordinal()];
        if (i == 1) {
            return new PskKeyExchangeModesExtension(TlsConstants.PskKeyExchangeMode.psk_ke);
        }
        if (i == 2) {
            return new PskKeyExchangeModesExtension(TlsConstants.PskKeyExchangeMode.psk_dhe_ke);
        }
        if (i == 3) {
            return new PskKeyExchangeModesExtension(TlsConstants.PskKeyExchangeMode.psk_ke, TlsConstants.PskKeyExchangeMode.psk_dhe_ke);
        }
        throw new IllegalArgumentException();
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.client_hello;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.data;
    }

    public byte[] getClientRandom() {
        return this.clientRandom;
    }

    public List getExtensions() {
        return this.extensions;
    }

    public String toString() {
        return "ClientHello[" + ((String) this.cipherSuites.stream().map(new Function() { // from class: tech.kwik.agent15.handshake.ClientHello$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((TlsConstants.CipherSuite) obj).toString();
            }
        }).collect(Collectors.joining(StringUtils.COMMA))) + "|" + ((String) this.extensions.stream().map(new Function() { // from class: tech.kwik.agent15.handshake.ClientHello$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Extension) obj).toString();
            }
        }).collect(Collectors.joining(StringUtils.COMMA))) + "]";
    }
}

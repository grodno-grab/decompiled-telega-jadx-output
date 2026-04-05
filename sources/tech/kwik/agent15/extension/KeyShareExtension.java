package tech.kwik.agent15.extension;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.NamedParameterSpec;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.engine.impl.TlsEngineImpl$$ExternalSyntheticApiModelOutline0;
import tech.kwik.agent15.engine.impl.TlsEngineImpl$$ExternalSyntheticApiModelOutline1;
import tech.kwik.agent15.extension.KeyShareExtension;
import tech.kwik.agent15.util.ByteUtils;

/* JADX INFO: loaded from: classes5.dex */
public class KeyShareExtension extends Extension {
    public static final Map CURVE_KEY_LENGTHS;
    public static final List supportedCurves;
    private TlsConstants.HandshakeType handshakeType;
    private List keyShareEntries;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getBytes$3(int i) {
        return i + 4;
    }

    static {
        TlsConstants.NamedGroup namedGroup = TlsConstants.NamedGroup.secp256r1;
        TlsConstants.NamedGroup namedGroup2 = TlsConstants.NamedGroup.x25519;
        CURVE_KEY_LENGTHS = KeyShareExtension$$ExternalSyntheticBackport6.m(new Map.Entry[]{new AbstractMap.SimpleEntry(namedGroup, 65), new AbstractMap.SimpleEntry(namedGroup2, 32), new AbstractMap.SimpleEntry(TlsConstants.NamedGroup.x448, 56)});
        supportedCurves = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{namedGroup, namedGroup2});
    }

    public KeyShareExtension(PublicKey publicKey, TlsConstants.NamedGroup namedGroup, TlsConstants.HandshakeType handshakeType) {
        this.keyShareEntries = new ArrayList();
        this.handshakeType = handshakeType;
        if (!supportedCurves.contains(namedGroup)) {
            throw new IllegalArgumentException("Named group " + namedGroup + "not supported");
        }
        this.keyShareEntries.add(new KeyShareEntry(namedGroup, publicKey));
    }

    public KeyShareExtension(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType) {
        this(byteBuffer, handshakeType, false);
    }

    public KeyShareExtension(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType, boolean z) throws DecodeErrorException {
        this.keyShareEntries = new ArrayList();
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.key_share, 1);
        if (extensionHeader < 2) {
            throw new DecodeErrorException("extension underflow");
        }
        if (handshakeType == TlsConstants.HandshakeType.client_hello) {
            int keyShareEntry = byteBuffer.getShort();
            if (extensionHeader != keyShareEntry + 2) {
                throw new DecodeErrorException("inconsistent length");
            }
            while (keyShareEntry > 0) {
                keyShareEntry -= parseKeyShareEntry(byteBuffer, z);
            }
            if (keyShareEntry != 0) {
                throw new DecodeErrorException("inconsistent length");
            }
            return;
        }
        if (handshakeType == TlsConstants.HandshakeType.server_hello) {
            if (extensionHeader - parseKeyShareEntry(byteBuffer, z) != 0) {
                throw new DecodeErrorException("inconsistent length");
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    protected int parseKeyShareEntry(ByteBuffer byteBuffer, boolean z) throws DecodeErrorException {
        int iPosition = byteBuffer.position();
        if ((z && byteBuffer.remaining() < 2) || (!z && byteBuffer.remaining() < 4)) {
            throw new DecodeErrorException("extension underflow");
        }
        Optional optionalDecodeNamedGroup = TlsConstants.decodeNamedGroup(byteBuffer.getShort());
        if (z) {
            optionalDecodeNamedGroup.ifPresent(new Consumer() { // from class: tech.kwik.agent15.extension.KeyShareExtension$$ExternalSyntheticLambda10
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$parseKeyShareEntry$0((TlsConstants.NamedGroup) obj);
                }
            });
        } else {
            int i = byteBuffer.getShort();
            if (byteBuffer.remaining() < i) {
                throw new DecodeErrorException("extension underflow");
            }
            if (optionalDecodeNamedGroup.isPresent() && supportedCurves.contains(optionalDecodeNamedGroup.get())) {
                TlsConstants.NamedGroup namedGroup = (TlsConstants.NamedGroup) optionalDecodeNamedGroup.get();
                if (i != ((Integer) CURVE_KEY_LENGTHS.get(namedGroup)).intValue()) {
                    throw new DecodeErrorException("Invalid " + namedGroup.name() + " key length: " + i);
                }
                if (namedGroup == TlsConstants.NamedGroup.secp256r1) {
                    if (byteBuffer.get() == 4) {
                        byte[] bArr = new byte[i - 1];
                        byteBuffer.get(bArr);
                        this.keyShareEntries.add(new ECKeyShareEntry(namedGroup, rawToEncodedECPublicKey(namedGroup, bArr)));
                    } else {
                        throw new DecodeErrorException("EC keys must be in legacy form");
                    }
                } else if (namedGroup == TlsConstants.NamedGroup.x25519 || namedGroup == TlsConstants.NamedGroup.x448) {
                    byte[] bArr2 = new byte[i];
                    byteBuffer.get(bArr2);
                    this.keyShareEntries.add(new KeyShareEntry(namedGroup, rawToEncodedXDHPublicKey(namedGroup, bArr2)));
                }
            } else {
                byteBuffer.get(new byte[i]);
            }
        }
        return byteBuffer.position() - iPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseKeyShareEntry$0(TlsConstants.NamedGroup namedGroup) {
        this.keyShareEntries.add(new ECKeyShareEntry(namedGroup, null));
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        short sSum = (short) this.keyShareEntries.stream().map(new Function() { // from class: tech.kwik.agent15.extension.KeyShareExtension$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((KeyShareExtension.KeyShareEntry) obj).getNamedGroup();
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.agent15.extension.KeyShareExtension$$ExternalSyntheticLambda8
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return KeyShareExtension.lambda$getBytes$2((TlsConstants.NamedGroup) obj);
            }
        }).map(new IntUnaryOperator() { // from class: tech.kwik.agent15.extension.KeyShareExtension$$ExternalSyntheticLambda9
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return KeyShareExtension.lambda$getBytes$3(i);
            }
        }).sum();
        TlsConstants.HandshakeType handshakeType = this.handshakeType;
        TlsConstants.HandshakeType handshakeType2 = TlsConstants.HandshakeType.client_hello;
        short s = handshakeType == handshakeType2 ? (short) (sSum + 2) : sSum;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(s + 4);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.key_share.value);
        byteBufferAllocate.putShort(s);
        if (this.handshakeType == handshakeType2) {
            byteBufferAllocate.putShort(sSum);
        }
        for (KeyShareEntry keyShareEntry : this.keyShareEntries) {
            byteBufferAllocate.putShort(keyShareEntry.getNamedGroup().value);
            Map map = CURVE_KEY_LENGTHS;
            byteBufferAllocate.putShort(((Integer) map.get(keyShareEntry.getNamedGroup())).shortValue());
            if (keyShareEntry.getNamedGroup() == TlsConstants.NamedGroup.secp256r1) {
                byteBufferAllocate.put((byte) 4);
                writeAffine(byteBufferAllocate, ((ECPublicKey) keyShareEntry.getKey()).getW().getAffineX().toByteArray());
                writeAffine(byteBufferAllocate, ((ECPublicKey) keyShareEntry.getKey()).getW().getAffineY().toByteArray());
            } else if (keyShareEntry.getNamedGroup() == TlsConstants.NamedGroup.x25519 || keyShareEntry.getNamedGroup() == TlsConstants.NamedGroup.x448) {
                byte[] byteArray = KeyShareExtension$$ExternalSyntheticApiModelOutline0.m(keyShareEntry.getKey()).getU().toByteArray();
                if (byteArray.length > ((Integer) map.get(keyShareEntry.getNamedGroup())).intValue()) {
                    throw new RuntimeException("Invalid " + keyShareEntry.getNamedGroup() + " key length: " + byteArray.length);
                }
                if (byteArray.length < ((Integer) map.get(keyShareEntry.getNamedGroup())).intValue()) {
                    reverse(byteArray);
                    byteArray = Arrays.copyOf(byteArray, ((Integer) map.get(keyShareEntry.getNamedGroup())).intValue());
                } else {
                    reverse(byteArray);
                }
                byteBufferAllocate.put(byteArray);
            } else {
                throw new RuntimeException();
            }
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getBytes$2(TlsConstants.NamedGroup namedGroup) {
        return ((Integer) CURVE_KEY_LENGTHS.get(namedGroup)).intValue();
    }

    public List getKeyShareEntries() {
        return this.keyShareEntries;
    }

    private void writeAffine(ByteBuffer byteBuffer, byte[] bArr) {
        if (bArr.length == 32) {
            byteBuffer.put(bArr);
            return;
        }
        if (bArr.length < 32) {
            for (int i = 0; i < 32 - bArr.length; i++) {
                byteBuffer.put((byte) 0);
            }
            byteBuffer.put(bArr, 0, bArr.length);
            return;
        }
        if (bArr.length > 32) {
            for (int i2 = 0; i2 < bArr.length - 32; i2++) {
                if (bArr[i2] != 0) {
                    throw new RuntimeException("W Affine more then 32 bytes, leading bytes not 0 " + ByteUtils.bytesToHex(bArr));
                }
            }
            byteBuffer.put(bArr, bArr.length - 32, 32);
        }
    }

    public static class KeyShareEntry {
        protected final PublicKey key;
        protected TlsConstants.NamedGroup namedGroup;

        public KeyShareEntry(TlsConstants.NamedGroup namedGroup, PublicKey publicKey) {
            this.namedGroup = namedGroup;
            this.key = publicKey;
        }

        public TlsConstants.NamedGroup getNamedGroup() {
            return this.namedGroup;
        }

        public PublicKey getKey() {
            return this.key;
        }
    }

    public static class ECKeyShareEntry extends KeyShareEntry {
        private final ECPublicKey key;

        public ECKeyShareEntry(TlsConstants.NamedGroup namedGroup, ECPublicKey eCPublicKey) {
            super(namedGroup, eCPublicKey);
            this.namedGroup = namedGroup;
            this.key = eCPublicKey;
        }

        @Override // tech.kwik.agent15.extension.KeyShareExtension.KeyShareEntry
        public ECPublicKey getKey() {
            return this.key;
        }
    }

    static ECPublicKey rawToEncodedECPublicKey(TlsConstants.NamedGroup namedGroup, byte[] bArr) {
        try {
            return (ECPublicKey) KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 0, bArr.length / 2)), new BigInteger(1, Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length))), ecParameterSpecForCurve(namedGroup.name())));
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("Missing support for EC algorithm");
        } catch (InvalidKeySpecException unused2) {
            throw new RuntimeException("Inappropriate parameter specification");
        }
    }

    static ECParameterSpec ecParameterSpecForCurve(String str) {
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("EC");
            algorithmParameters.init(new ECGenParameterSpec(str));
            return (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("Missing support for EC algorithm");
        } catch (InvalidParameterSpecException unused2) {
            throw new RuntimeException("Inappropriate parameter specification");
        }
    }

    static PublicKey rawToEncodedXDHPublicKey(TlsConstants.NamedGroup namedGroup, byte[] bArr) {
        try {
            reverse(bArr);
            BigInteger bigInteger = new BigInteger(bArr);
            KeyFactory keyFactory = KeyFactory.getInstance("XDH");
            TlsEngineImpl$$ExternalSyntheticApiModelOutline1.m();
            NamedParameterSpec namedParameterSpecM = TlsEngineImpl$$ExternalSyntheticApiModelOutline0.m(namedGroup.name().toUpperCase());
            KeyShareExtension$$ExternalSyntheticApiModelOutline3.m();
            return keyFactory.generatePublic(KeyShareExtension$$ExternalSyntheticApiModelOutline2.m(namedParameterSpecM, bigInteger));
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("Missing support for EC algorithm");
        } catch (InvalidKeySpecException unused2) {
            throw new RuntimeException("Inappropriate parameter specification");
        }
    }

    public static void reverse(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int length = bArr.length - 1;
        for (int i = 0; length > i; i++) {
            byte b = bArr[length];
            bArr[length] = bArr[i];
            bArr[i] = b;
            length--;
        }
    }
}

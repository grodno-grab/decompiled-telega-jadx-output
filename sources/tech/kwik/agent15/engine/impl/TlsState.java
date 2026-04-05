package tech.kwik.agent15.engine.impl;

import at.favre.lib.hkdf.HKDF;
import at.favre.lib.hkdf.HkdfMacFactory;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import tech.kwik.agent15.BinderCalculator;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.log.Logger;
import tech.kwik.agent15.util.ByteUtils;

/* JADX INFO: loaded from: classes5.dex */
public class TlsState implements BinderCalculator {
    private static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    private static String labelPrefix = "tls13 ";
    private byte[] binderKey;
    private byte[] clientApplicationTrafficSecret;
    private byte[] clientEarlyTrafficSecret;
    private byte[] clientHandshakeTrafficSecret;
    private PrivateKey clientPrivateKey;
    private byte[] earlySecret;
    private final byte[] emptyHash;
    private byte[] handshakeSecret;
    private final MessageDigest hashFunction;
    private final short hashLength;
    private final HKDF hkdf;
    private final short iv_length;
    private final short keyLength;
    private byte[] masterSecret;
    private final byte[] psk;
    private boolean pskSelected;
    private byte[] resumptionMasterSecret;
    private byte[] serverApplicationTrafficSecret;
    private byte[] serverHandshakeTrafficSecret;
    private PublicKey serverSharedKey;
    private byte[] sharedSecret;
    private final TranscriptHash transcriptHash;

    /* JADX WARN: Multi-variable type inference failed */
    public TlsState(TranscriptHash transcriptHash, byte[] bArr, int i, int i2) {
        this.iv_length = (short) 12;
        this.psk = bArr;
        this.transcriptHash = transcriptHash;
        this.keyLength = (short) i;
        int i3 = (short) i2;
        this.hashLength = i3;
        String str = "SHA-" + (i3 * 8);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            this.hashFunction = messageDigest;
            this.hkdf = HKDF.from(new HkdfMacFactory.Default("HmacSHA" + (i3 * 8), null));
            byte[] bArrDigest = messageDigest.digest(new byte[0]);
            this.emptyHash = bArrDigest;
            Logger.debug("Empty hash: " + ByteUtils.bytesToHex(bArrDigest));
            computeEarlySecret(bArr == null ? new byte[i3] : bArr);
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("Missing " + str + " support");
        }
    }

    public TlsState(TranscriptHash transcriptHash, int i, int i2) {
        this(transcriptHash, null, i, i2);
    }

    private byte[] computeEarlySecret(byte[] bArr) {
        byte[] bArrExtract = this.hkdf.extract(new byte[this.hashLength], bArr);
        this.earlySecret = bArrExtract;
        Logger.debug("Early secret: " + ByteUtils.bytesToHex(bArrExtract));
        byte[] bArrHkdfExpandLabel = hkdfExpandLabel(this.earlySecret, "res binder", this.emptyHash, this.hashLength);
        this.binderKey = bArrHkdfExpandLabel;
        Logger.debug("Binder key: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel));
        return this.earlySecret;
    }

    @Override // tech.kwik.agent15.BinderCalculator
    public byte[] computePskBinder(byte[] bArr) {
        String str = "HmacSHA" + (this.hashLength * 8);
        try {
            this.hashFunction.reset();
            this.hashFunction.update(bArr);
            byte[] bArrDigest = this.hashFunction.digest();
            SecretKeySpec secretKeySpec = new SecretKeySpec(hkdfExpandLabel(this.binderKey, "finished", "", this.hashLength), str);
            Mac mac = Mac.getInstance(str);
            mac.init(secretKeySpec);
            mac.update(bArrDigest);
            return mac.doFinal();
        } catch (InvalidKeyException unused) {
            throw new RuntimeException();
        } catch (NoSuchAlgorithmException unused2) {
            throw new RuntimeException("Missing " + str + " support");
        }
    }

    public void computeSharedSecret() {
        KeyAgreement keyAgreement;
        try {
            PublicKey publicKey = this.serverSharedKey;
            if (publicKey instanceof ECPublicKey) {
                keyAgreement = KeyAgreement.getInstance("ECDH");
            } else if (TlsState$$ExternalSyntheticApiModelOutline0.m(publicKey)) {
                keyAgreement = KeyAgreement.getInstance("XDH");
            } else {
                throw new RuntimeException("Unsupported key type");
            }
            keyAgreement.init(this.clientPrivateKey);
            keyAgreement.doPhase(this.serverSharedKey, true);
            byte[] bArrGenerateSecret = keyAgreement.generateSecret();
            this.sharedSecret = bArrGenerateSecret;
            Logger.debug("Shared key: " + ByteUtils.bytesToHex(bArrGenerateSecret));
        } catch (InvalidKeyException e) {
            e = e;
            throw new RuntimeException("Unsupported crypto: " + e);
        } catch (NoSuchAlgorithmException e2) {
            e = e2;
            throw new RuntimeException("Unsupported crypto: " + e);
        }
    }

    public void computeEarlyTrafficSecret() {
        this.clientEarlyTrafficSecret = hkdfExpandLabel(this.earlySecret, "c e traffic", this.transcriptHash.getHash(TlsConstants.HandshakeType.client_hello), this.hashLength);
    }

    public void computeHandshakeSecrets() {
        byte[] bArrHkdfExpandLabel = hkdfExpandLabel(this.earlySecret, "derived", this.emptyHash, this.hashLength);
        Logger.debug("Derived secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel));
        byte[] bArrExtract = this.hkdf.extract(bArrHkdfExpandLabel, this.sharedSecret);
        this.handshakeSecret = bArrExtract;
        Logger.debug("Handshake secret: " + ByteUtils.bytesToHex(bArrExtract));
        byte[] hash = this.transcriptHash.getHash(TlsConstants.HandshakeType.server_hello);
        byte[] bArrHkdfExpandLabel2 = hkdfExpandLabel(this.handshakeSecret, "c hs traffic", hash, this.hashLength);
        this.clientHandshakeTrafficSecret = bArrHkdfExpandLabel2;
        Logger.debug("Client handshake traffic secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel2));
        byte[] bArrHkdfExpandLabel3 = hkdfExpandLabel(this.handshakeSecret, "s hs traffic", hash, this.hashLength);
        this.serverHandshakeTrafficSecret = bArrHkdfExpandLabel3;
        Logger.debug("Server handshake traffic secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel3));
        Logger.debug("Client handshake key: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.clientHandshakeTrafficSecret, "key", "", this.keyLength)));
        Logger.debug("Server handshake key: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.serverHandshakeTrafficSecret, "key", "", this.keyLength)));
        Logger.debug("Client handshake iv: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.clientHandshakeTrafficSecret, "iv", "", (short) 12)));
        Logger.debug("Server handshake iv: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.serverHandshakeTrafficSecret, "iv", "", (short) 12)));
    }

    public void computeApplicationSecrets() {
        computeApplicationSecrets(this.handshakeSecret);
    }

    void computeApplicationSecrets(byte[] bArr) {
        byte[] serverHash = this.transcriptHash.getServerHash(TlsConstants.HandshakeType.finished);
        byte[] bArrHkdfExpandLabel = hkdfExpandLabel(bArr, "derived", this.emptyHash, this.hashLength);
        Logger.debug("Derived secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel));
        byte[] bArrExtract = this.hkdf.extract(bArrHkdfExpandLabel, new byte[this.hashLength]);
        this.masterSecret = bArrExtract;
        Logger.debug("Master secret: " + ByteUtils.bytesToHex(bArrExtract));
        byte[] bArrHkdfExpandLabel2 = hkdfExpandLabel(this.masterSecret, "c ap traffic", serverHash, this.hashLength);
        this.clientApplicationTrafficSecret = bArrHkdfExpandLabel2;
        Logger.debug("Client application traffic secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel2));
        byte[] bArrHkdfExpandLabel3 = hkdfExpandLabel(this.masterSecret, "s ap traffic", serverHash, this.hashLength);
        this.serverApplicationTrafficSecret = bArrHkdfExpandLabel3;
        Logger.debug("Server application traffic secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel3));
        Logger.debug("Client application key: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.clientApplicationTrafficSecret, "key", "", this.keyLength)));
        Logger.debug("Server application key: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.serverApplicationTrafficSecret, "key", "", this.keyLength)));
        Logger.debug("Client application iv: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.clientApplicationTrafficSecret, "iv", "", (short) 12)));
        Logger.debug("Server application iv: " + ByteUtils.bytesToHex(hkdfExpandLabel(this.serverApplicationTrafficSecret, "iv", "", (short) 12)));
    }

    public void computeResumptionMasterSecret() {
        byte[] bArrHkdfExpandLabel = hkdfExpandLabel(this.masterSecret, "res master", this.transcriptHash.getClientHash(TlsConstants.HandshakeType.finished), this.hashLength);
        this.resumptionMasterSecret = bArrHkdfExpandLabel;
        Logger.debug("Resumption master secret: " + ByteUtils.bytesToHex(bArrHkdfExpandLabel));
    }

    public byte[] computePSK(byte[] bArr) {
        return hkdfExpandLabel(this.resumptionMasterSecret, "resumption", bArr, this.hashLength);
    }

    public byte[] hkdfExpandLabel(byte[] bArr, String str, String str2, short s) {
        return hkdfExpandLabel(bArr, str, str2.getBytes(ISO_8859_1), s);
    }

    byte[] hkdfExpandLabel(byte[] bArr, String str, byte[] bArr2, short s) {
        int length = labelPrefix.length() + 3;
        Charset charset = ISO_8859_1;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + str.getBytes(charset).length + 1 + bArr2.length);
        byteBufferAllocate.putShort(s);
        byteBufferAllocate.put((byte) (labelPrefix.length() + str.getBytes().length));
        byteBufferAllocate.put(labelPrefix.getBytes(charset));
        byteBufferAllocate.put(str.getBytes(charset));
        byteBufferAllocate.put((byte) bArr2.length);
        byteBufferAllocate.put(bArr2);
        return this.hkdf.expand(bArr, byteBufferAllocate.array(), s);
    }

    public short getHashLength() {
        return this.hashLength;
    }

    public byte[] getClientEarlyTrafficSecret() {
        return this.clientEarlyTrafficSecret;
    }

    public byte[] getClientHandshakeTrafficSecret() {
        return this.clientHandshakeTrafficSecret;
    }

    public byte[] getServerHandshakeTrafficSecret() {
        return this.serverHandshakeTrafficSecret;
    }

    public byte[] getClientApplicationTrafficSecret() {
        return this.clientApplicationTrafficSecret;
    }

    public byte[] getServerApplicationTrafficSecret() {
        return this.serverApplicationTrafficSecret;
    }

    public void setOwnKey(PrivateKey privateKey) {
        this.clientPrivateKey = privateKey;
    }

    public void setPskSelected(int i) {
        this.pskSelected = true;
    }

    public void setNoPskSelected() {
        if (this.psk == null || this.pskSelected) {
            return;
        }
        computeEarlySecret(new byte[this.hashLength]);
    }

    public void setPeerKey(PublicKey publicKey) {
        this.serverSharedKey = publicKey;
    }
}

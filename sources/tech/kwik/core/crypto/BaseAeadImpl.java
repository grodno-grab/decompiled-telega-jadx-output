package tech.kwik.core.crypto;

import at.favre.lib.hkdf.HKDF;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseAeadImpl implements Aead {
    public static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    protected byte[] hp;
    protected Cipher hpCipher;
    private final Logger log;
    private byte[] newApplicationTrafficSecret;
    protected byte[] newIV;
    protected byte[] newKey;
    protected SecretKeySpec newWriteKeySpec;
    private final Role nodeRole;
    private volatile Aead peerAead;
    private final Version quicVersion;
    private byte[] trafficSecret;
    protected Cipher writeCipher;
    protected byte[] writeIV;
    protected byte[] writeKey;
    protected SecretKeySpec writeKeySpec;
    private int keyUpdateCounter = 0;
    protected boolean possibleKeyUpdateInProgresss = false;

    protected abstract HKDF getHKDF();

    protected abstract short getHashLength();

    protected abstract short getKeyLength();

    public BaseAeadImpl(Version version, Role role, Logger logger) {
        this.nodeRole = role;
        this.log = logger;
        this.quicVersion = version;
    }

    public BaseAeadImpl(Version version, byte[] bArr, Role role, Logger logger) {
        this.nodeRole = role;
        this.log = logger;
        this.quicVersion = version;
        byte[] bArrHkdfExpandLabel = hkdfExpandLabel(version, bArr, role == Role.Client ? "client in" : "server in", "", getHashLength());
        logger.secret(role + " initial secret", bArrHkdfExpandLabel);
        computeKeys(bArrHkdfExpandLabel, true, true);
    }

    @Override // tech.kwik.core.crypto.Aead
    public synchronized void computeKeys(byte[] bArr) {
        this.trafficSecret = bArr;
        computeKeys(bArr, true, true);
    }

    @Override // tech.kwik.core.crypto.Aead
    public synchronized void computeKeyUpdate(boolean z) {
        try {
            String str = this.quicVersion.isV2() ? "quicv2 " : "quic ";
            this.newApplicationTrafficSecret = hkdfExpandLabel(this.quicVersion, this.trafficSecret, str + "ku", "", getHashLength());
            this.log.secret("Updated ApplicationTrafficSecret (" + (z ? "self" : "peer") + "): ", this.newApplicationTrafficSecret);
            computeKeys(this.newApplicationTrafficSecret, false, z);
            if (z) {
                this.trafficSecret = this.newApplicationTrafficSecret;
                this.keyUpdateCounter++;
                this.newApplicationTrafficSecret = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // tech.kwik.core.crypto.Aead
    public synchronized void confirmKeyUpdateIfInProgress() {
        if (this.possibleKeyUpdateInProgresss) {
            this.log.info("Installing updated keys (initiated by peer)");
            this.trafficSecret = this.newApplicationTrafficSecret;
            this.writeKey = this.newKey;
            this.writeKeySpec = null;
            this.writeIV = this.newIV;
            this.keyUpdateCounter++;
            this.newApplicationTrafficSecret = null;
            this.possibleKeyUpdateInProgresss = false;
            this.newKey = null;
            this.newIV = null;
            checkPeerKeys();
        }
    }

    @Override // tech.kwik.core.crypto.Aead
    public int getKeyUpdateCounter() {
        return this.keyUpdateCounter;
    }

    private void checkPeerKeys() {
        if (this.peerAead.getKeyUpdateCounter() < this.keyUpdateCounter) {
            this.log.debug("Keys out of sync; updating keys for peer");
            this.peerAead.computeKeyUpdate(true);
        }
    }

    @Override // tech.kwik.core.crypto.Aead
    public synchronized void cancelKeyUpdateIfInProgress() {
        if (this.possibleKeyUpdateInProgresss) {
            this.log.info("Discarding updated keys (initiated by peer)");
            this.newApplicationTrafficSecret = null;
            this.possibleKeyUpdateInProgresss = false;
            this.newKey = null;
            this.newIV = null;
        }
    }

    private void computeKeys(byte[] bArr, boolean z, boolean z2) {
        String str = this.quicVersion.isV2() ? "quicv2 " : "quic ";
        byte[] bArrHkdfExpandLabel = hkdfExpandLabel(this.quicVersion, bArr, str + "key", "", getKeyLength());
        if (z2) {
            this.writeKey = bArrHkdfExpandLabel;
            this.writeKeySpec = null;
        } else {
            this.newKey = bArrHkdfExpandLabel;
            this.newWriteKeySpec = null;
        }
        this.log.secret(this.nodeRole + " key", bArrHkdfExpandLabel);
        byte[] bArrHkdfExpandLabel2 = hkdfExpandLabel(this.quicVersion, bArr, str + "iv", "", (short) 12);
        if (z2) {
            this.writeIV = bArrHkdfExpandLabel2;
        } else {
            this.newIV = bArrHkdfExpandLabel2;
        }
        this.log.secret(this.nodeRole + " iv", bArrHkdfExpandLabel2);
        if (z) {
            this.hp = hkdfExpandLabel(this.quicVersion, bArr, str + "hp", "", getKeyLength());
            this.log.secret(this.nodeRole + " hp", this.hp);
        }
    }

    byte[] hkdfExpandLabel(Version version, byte[] bArr, String str, String str2, short s) {
        Charset charset = ISO_8859_1;
        byte[] bytes = "tls13 ".getBytes(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 3 + str.getBytes(charset).length + 1 + str2.getBytes(charset).length);
        byteBufferAllocate.putShort(s);
        byteBufferAllocate.put((byte) (bytes.length + str.getBytes().length));
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(str.getBytes(charset));
        byteBufferAllocate.put((byte) str2.getBytes(charset).length);
        byteBufferAllocate.put(str2.getBytes(charset));
        return getHKDF().expand(bArr, byteBufferAllocate.array(), s);
    }

    @Override // tech.kwik.core.crypto.Aead
    public byte[] getTrafficSecret() {
        return this.trafficSecret;
    }

    @Override // tech.kwik.core.crypto.Aead
    public byte[] getWriteIV() {
        if (this.possibleKeyUpdateInProgresss) {
            return this.newIV;
        }
        return this.writeIV;
    }

    public byte[] getHp() {
        return this.hp;
    }

    @Override // tech.kwik.core.crypto.Aead
    public short getKeyPhase() {
        return (short) (this.keyUpdateCounter % 2);
    }

    @Override // tech.kwik.core.crypto.Aead
    public void checkKeyPhase(short s) {
        if (this.keyUpdateCounter % 2 != s) {
            if (this.newKey == null) {
                computeKeyUpdate(false);
                this.log.secret("Computed new (updated) key", this.newKey);
                this.log.secret("Computed new (updated) iv", this.newIV);
            }
            this.log.info("Received key phase does not match current => possible key update in progress");
            this.possibleKeyUpdateInProgresss = true;
        }
    }

    @Override // tech.kwik.core.crypto.Aead
    public void setPeerAead(Aead aead) {
        this.peerAead = aead;
    }
}

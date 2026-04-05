package tech.kwik.core.packet;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.msgpack.core.MessagePack;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.NotYetImplementedException;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.QuicRuntimeException;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class RetryPacket extends QuicPacket {
    private static int V1_type = 3;
    private static int V2_type;
    private byte[] originalDestinationConnectionId;
    private byte[] rawPacketData;
    private byte[] retryIntegrityTag;
    private byte[] retryToken;
    private byte[] sourceConnectionId;
    private static final byte[] SECRET_KEY = {MessagePack.Code.UINT8, MessagePack.Code.UINT32, 24, 126, MessagePack.Code.INT8, -102, 9, MessagePack.Code.INT8, 87, 40, 21, 90, 108, -71, 107, -31};
    private static final byte[] SECRET_KEY_V1 = {-66, 12, 105, 11, -97, 102, 87, 90, 29, 118, 107, 84, -29, 104, MessagePack.Code.EXT16, 78};
    private static final byte[] SECRET_KEY_V2 = {-113, -76, -80, 27, 86, -84, 72, -30, 96, -5, MessagePack.Code.FLOAT64, MessagePack.Code.UINT32, -83, 124, MessagePack.Code.UINT8, -110};
    private static final byte[] NONCE = {-27, 73, 48, -7, 127, 33, 54, -16, 83, 10, -116, 28};
    private static final byte[] NONCE_V1 = {70, 21, -103, MessagePack.Code.INT64, 93, 99, 43, -14, 35, -104, 37, ByteSourceJsonBootstrapper.UTF8_BOM_2};
    private static final byte[] NONCE_V2 = {MessagePack.Code.FIXEXT16, 105, 105, -68, 45, 124, 109, -103, MessagePack.Code.FIXARRAY_PREFIX, ByteSourceJsonBootstrapper.UTF8_BOM_1, -80, 74};
    private static int MIN_PACKET_LENGTH = 23;

    @Override // tech.kwik.core.packet.QuicPacket
    public boolean canBeAcked() {
        return false;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public Long getPacketNumber() {
        return null;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PnSpace getPnSpace() {
        return null;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public boolean isAckEliciting() {
        return false;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public boolean isAckOnly() {
        return false;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public boolean isInflightPacket() {
        return false;
    }

    public static boolean isRetry(int i, Version version) {
        return version.isV2() ? i == 0 : i == 3;
    }

    public RetryPacket(Version version) {
        this.quicVersion = version;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public void parse(ByteBuffer byteBuffer, Aead aead, long j, Logger logger, int i) throws InvalidPacketException {
        logger.debug("Parsing " + getClass().getSimpleName());
        if (byteBuffer.remaining() < MIN_PACKET_LENGTH) {
            throw new InvalidPacketException();
        }
        int iRemaining = byteBuffer.remaining();
        this.packetSize = iRemaining;
        this.rawPacketData = new byte[iRemaining];
        byteBuffer.get(this.rawPacketData);
        byteBuffer.get();
        if (!Version.parse(byteBuffer.getInt()).equals(this.quicVersion)) {
            throw new InvalidPacketException();
        }
        int i2 = byteBuffer.get();
        if (byteBuffer.remaining() < i2 + 17) {
            throw new InvalidPacketException();
        }
        byte[] bArr = new byte[i2];
        this.destinationConnectionId = bArr;
        byteBuffer.get(bArr);
        int i3 = byteBuffer.get();
        if (byteBuffer.remaining() < i3) {
            throw new InvalidPacketException();
        }
        byte[] bArr2 = new byte[i3];
        this.sourceConnectionId = bArr2;
        byteBuffer.get(bArr2);
        logger.debug("Destination connection id", this.destinationConnectionId);
        logger.debug("Source connection id", this.sourceConnectionId);
        if (byteBuffer.remaining() < 16) {
            throw new InvalidPacketException();
        }
        byte[] bArr3 = new byte[byteBuffer.remaining() - 16];
        this.retryToken = bArr3;
        byteBuffer.get(bArr3);
        byte[] bArr4 = new byte[16];
        this.retryIntegrityTag = bArr4;
        byteBuffer.get(bArr4);
    }

    public boolean validateIntegrityTag(byte[] bArr) {
        return Arrays.equals(computeIntegrityTag(bArr), this.retryIntegrityTag);
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public EncryptionLevel getEncryptionLevel() {
        return EncryptionLevel.Initial;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public int estimateLength(int i) {
        throw new NotYetImplementedException();
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData) {
        return packetProcessor.process(this, packetMetaData);
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public byte[] generatePacketBytes(Aead aead) {
        int length = this.destinationConnectionId.length + 7 + this.sourceConnectionId.length + this.retryToken.length + 16;
        this.packetSize = length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.put((byte) ((getPacketType() << 4) | 192));
        byteBufferAllocate.put(this.quicVersion.getBytes());
        byteBufferAllocate.put((byte) this.destinationConnectionId.length);
        byteBufferAllocate.put(this.destinationConnectionId);
        byteBufferAllocate.put((byte) this.sourceConnectionId.length);
        byteBufferAllocate.put(this.sourceConnectionId);
        byteBufferAllocate.put(this.retryToken);
        this.rawPacketData = byteBufferAllocate.array();
        byteBufferAllocate.put(computeIntegrityTag(this.originalDestinationConnectionId));
        return byteBufferAllocate.array();
    }

    private int getPacketType() {
        int i;
        if (this.quicVersion.isV2()) {
            i = V2_type;
        } else {
            i = V1_type;
        }
        return (byte) i;
    }

    private byte[] computeIntegrityTag(byte[] bArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 7 + this.destinationConnectionId.length + 1 + this.sourceConnectionId.length + this.retryToken.length);
        byteBufferAllocate.put((byte) bArr.length);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(this.rawPacketData, 0, r8.length - 16);
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.quicVersion.isV1() ? SECRET_KEY_V1 : this.quicVersion.isV2() ? SECRET_KEY_V2 : SECRET_KEY, "AES");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, this.quicVersion.isV1() ? NONCE_V1 : this.quicVersion.isV2() ? NONCE_V2 : NONCE);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeySpec, gCMParameterSpec);
            cipher.updateAAD(byteBufferAllocate.array());
            return cipher.doFinal(new byte[0]);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | BadPaddingException | IllegalBlockSizeException unused) {
            throw new RuntimeException();
        } catch (NoSuchAlgorithmException e) {
            e = e;
            throw new QuicRuntimeException(e);
        } catch (NoSuchPaddingException e2) {
            e = e2;
            throw new QuicRuntimeException(e);
        }
    }

    public byte[] getRetryToken() {
        return this.retryToken;
    }

    public byte[] getSourceConnectionId() {
        return this.sourceConnectionId;
    }

    public String toString() {
        char cCharAt = getEncryptionLevel().name().charAt(0);
        int i = this.packetSize;
        byte[] bArr = this.retryToken;
        return "Packet " + cCharAt + "|-|R|" + i + "| Retry Token (" + bArr.length + "): " + Bytes.bytesToHex(bArr);
    }
}

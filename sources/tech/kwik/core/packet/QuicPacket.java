package tech.kwik.core.packet;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.frame.ConnectionCloseFrame;
import tech.kwik.core.frame.CryptoFrame;
import tech.kwik.core.frame.DataBlockedFrame;
import tech.kwik.core.frame.DatagramFrame;
import tech.kwik.core.frame.HandshakeDoneFrame;
import tech.kwik.core.frame.MaxDataFrame;
import tech.kwik.core.frame.MaxStreamDataFrame;
import tech.kwik.core.frame.MaxStreamsFrame;
import tech.kwik.core.frame.NewConnectionIdFrame;
import tech.kwik.core.frame.NewTokenFrame;
import tech.kwik.core.frame.Padding;
import tech.kwik.core.frame.PathChallengeFrame;
import tech.kwik.core.frame.PathResponseFrame;
import tech.kwik.core.frame.PingFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.ResetStreamFrame;
import tech.kwik.core.frame.RetireConnectionIdFrame;
import tech.kwik.core.frame.StopSendingFrame;
import tech.kwik.core.frame.StreamDataBlockedFrame;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.frame.StreamsBlockedFrame;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.NotYetImplementedException;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class QuicPacket {
    protected byte[] destinationConnectionId;
    protected List frames;
    protected boolean isProbe;
    protected long packetNumber = -1;
    protected int packetSize = -1;
    protected Version quicVersion;

    protected static int computePacketNumberSize(long j) {
        if (j <= 255) {
            return 1;
        }
        if (j <= 65535) {
            return 2;
        }
        return j <= 16777215 ? 3 : 4;
    }

    public abstract PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData);

    public boolean canBeAcked() {
        return true;
    }

    protected void checkReservedBits(byte b) {
    }

    public abstract int estimateLength(int i);

    public abstract byte[] generatePacketBytes(Aead aead);

    public abstract EncryptionLevel getEncryptionLevel();

    public abstract PnSpace getPnSpace();

    public abstract void parse(ByteBuffer byteBuffer, Aead aead, long j, Logger logger, int i);

    protected void setUnprotectedHeader(byte b) {
    }

    public QuicPacket() {
        this.frames = new ArrayList();
        this.frames = new ArrayList();
    }

    static byte[] encodePacketNumber(long j) {
        if (j <= 255) {
            return new byte[]{(byte) j};
        }
        if (j <= 65535) {
            return new byte[]{(byte) (j >> 8), (byte) (j & 255)};
        }
        if (j <= 16777215) {
            return new byte[]{(byte) (j >> 16), (byte) (j >> 8), (byte) (j & 255)};
        }
        if (j <= 4294967295L) {
            return new byte[]{(byte) (j >> 24), (byte) (j >> 16), (byte) (j >> 8), (byte) (j & 255)};
        }
        throw new NotYetImplementedException("cannot encode pn > 4 bytes");
    }

    static byte encodePacketNumberLength(byte b, long j) {
        int i;
        if (j <= 255) {
            return b;
        }
        if (j <= 65535) {
            i = b | 1;
        } else if (j <= 16777215) {
            i = b | 2;
        } else {
            if (j > 4294967295L) {
                throw new NotYetImplementedException("cannot encode pn > 4 bytes");
            }
            i = b | 3;
        }
        return (byte) i;
    }

    void parsePacketNumberAndPayload(ByteBuffer byteBuffer, byte b, int i, Aead aead, long j, Logger logger) throws InvalidPacketException, TransportError {
        int i2;
        if (byteBuffer.remaining() < i) {
            throw new InvalidPacketException();
        }
        int iPosition = byteBuffer.position();
        if (byteBuffer.remaining() < 4) {
            throw new InvalidPacketException();
        }
        if (byteBuffer.remaining() < 16) {
            throw new InvalidPacketException();
        }
        byte[] bArr = new byte[16];
        byteBuffer.get(bArr);
        byte[] bArrCreateHeaderProtectionMask = createHeaderProtectionMask(bArr, aead);
        if ((b & 128) == 128) {
            i2 = bArrCreateHeaderProtectionMask[0] & 15;
        } else {
            i2 = bArrCreateHeaderProtectionMask[0] & 31;
        }
        byte b2 = (byte) (b ^ i2);
        setUnprotectedHeader(b2);
        int i3 = (b2 & 3) + 1;
        byte[] bArr2 = new byte[i3];
        byteBuffer.get(bArr2);
        byte[] bArr3 = new byte[i3];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            bArr3[i4] = (byte) (bArr2[i4] ^ bArrCreateHeaderProtectionMask[i5]);
            i4 = i5;
        }
        long jDecodePacketNumber = decodePacketNumber(bytesToInt(bArr3), j, i3 * 8);
        this.packetNumber = jDecodePacketNumber;
        logger.decrypted("Unprotected packet number: " + jDecodePacketNumber);
        int iPosition2 = byteBuffer.position();
        int iPosition3 = byteBuffer.position();
        byte[] bArr4 = new byte[iPosition3];
        byteBuffer.get(bArr4);
        bArr4[0] = b2;
        System.arraycopy(bArr3, 0, bArr4, iPosition3 - i3, i3);
        logger.encrypted("Frame header", bArr4);
        int i6 = i - i3;
        if (i6 < 1) {
            throw new InvalidPacketException();
        }
        byte[] bArr5 = new byte[i6];
        byteBuffer.get(bArr5, 0, i6);
        logger.encrypted("Encrypted payload", bArr5);
        byte[] bArrDecryptPayload = decryptPayload(bArr5, bArr4, this.packetNumber, aead);
        logger.decrypted("Decrypted payload", bArrDecryptPayload);
        this.frames = new ArrayList();
        parseFrames(bArrDecryptPayload, logger);
        checkReservedBits(b2);
    }

    byte[] createHeaderProtectionMask(byte[] bArr, Aead aead) {
        return createHeaderProtectionMask(bArr, 4, aead);
    }

    byte[] createHeaderProtectionMask(byte[] bArr, int i, Aead aead) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 4 - i, bArr2, 0, 16);
        return aead.createHeaderProtectionMask(bArr2);
    }

    byte[] encryptPayload(byte[] bArr, byte[] bArr2, long j, Aead aead) {
        byte[] writeIV = aead.getWriteIV();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(writeIV.length);
        int i = 0;
        for (int i2 = 0; i2 < byteBufferAllocate.capacity() - 8; i2++) {
            byteBufferAllocate.put((byte) 0);
        }
        byteBufferAllocate.putLong(j);
        byte[] bArr3 = new byte[12];
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length;
        int i3 = 0;
        while (i < length) {
            bArr3[i3] = (byte) (bArrArray[i] ^ writeIV[i3]);
            i++;
            i3++;
        }
        return aead.aeadEncrypt(bArr2, bArr, bArr3);
    }

    byte[] decryptPayload(byte[] bArr, byte[] bArr2, long j, Aead aead) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        int i = 0;
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putLong(j);
        if (this instanceof ShortHeaderPacket) {
            aead.checkKeyPhase(((ShortHeaderPacket) this).keyPhaseBit);
        }
        byte[] writeIV = aead.getWriteIV();
        byte[] bArr3 = new byte[12];
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length;
        int i2 = 0;
        while (i < length) {
            bArr3[i2] = (byte) (bArrArray[i] ^ writeIV[i2]);
            i++;
            i2++;
        }
        return aead.aeadDecrypt(bArr2, bArr, bArr3);
    }

    static long decodePacketNumber(long j, long j2, int i) {
        long j3 = j2 + 1;
        long j4 = 1 << i;
        long j5 = j4 / 2;
        long j6 = j | ((~(j4 - 1)) & j3);
        return (j6 > j3 - j5 || j6 >= 4611686018427387904L - j4) ? (j6 <= j3 + j5 || j6 < j4) ? j6 : j6 - j4 : j6 + j4;
    }

    protected void parseFrames(byte[] bArr, Logger logger) throws InvalidPacketException, TransportError {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte b = -1;
        while (byteBufferWrap.remaining() > 0) {
            try {
                b = byteBufferWrap.get();
                if (b != 48 && b != 49) {
                    switch (b) {
                        case 0:
                            this.frames.add(new Padding().parse(byteBufferWrap, logger));
                            break;
                        case 1:
                            this.frames.add(new PingFrame(this.quicVersion).parse(byteBufferWrap, logger));
                            break;
                        case 2:
                        case 3:
                            this.frames.add(new AckFrame().parse(byteBufferWrap, logger));
                            break;
                        case 4:
                            this.frames.add(new ResetStreamFrame().parse(byteBufferWrap, logger));
                            break;
                        case 5:
                            this.frames.add(new StopSendingFrame(this.quicVersion).parse(byteBufferWrap, logger));
                            break;
                        case 6:
                            this.frames.add(new CryptoFrame().parse(byteBufferWrap, logger));
                            break;
                        case 7:
                            this.frames.add(new NewTokenFrame().parse(byteBufferWrap, logger));
                            break;
                        default:
                            switch (b) {
                                case 16:
                                    this.frames.add(new MaxDataFrame().parse(byteBufferWrap, logger));
                                    break;
                                case 17:
                                    this.frames.add(new MaxStreamDataFrame().parse(byteBufferWrap, logger));
                                    break;
                                case 18:
                                case 19:
                                    this.frames.add(new MaxStreamsFrame().parse(byteBufferWrap, logger));
                                    break;
                                case 20:
                                    this.frames.add(new DataBlockedFrame().parse(byteBufferWrap, logger));
                                    break;
                                case 21:
                                    this.frames.add(new StreamDataBlockedFrame().parse(byteBufferWrap, logger));
                                    break;
                                case 22:
                                case 23:
                                    this.frames.add(new StreamsBlockedFrame().parse(byteBufferWrap, logger));
                                    break;
                                case 24:
                                    this.frames.add(new NewConnectionIdFrame(this.quicVersion).parse(byteBufferWrap, logger));
                                    break;
                                case 25:
                                    this.frames.add(new RetireConnectionIdFrame(this.quicVersion).parse(byteBufferWrap, logger));
                                    break;
                                case 26:
                                    this.frames.add(new PathChallengeFrame(this.quicVersion).parse(byteBufferWrap, logger));
                                    break;
                                case 27:
                                    this.frames.add(new PathResponseFrame(this.quicVersion).parse(byteBufferWrap, logger));
                                    break;
                                case 28:
                                case 29:
                                    this.frames.add(new ConnectionCloseFrame(this.quicVersion).parse(byteBufferWrap, logger));
                                    break;
                                case 30:
                                    this.frames.add(new HandshakeDoneFrame(this.quicVersion).parse(byteBufferWrap, logger));
                                    break;
                                default:
                                    if (b >= 8 && b <= 15) {
                                        this.frames.add(new StreamFrame().parse(byteBufferWrap, logger));
                                    } else {
                                        throw new TransportError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR);
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.frames.add(new DatagramFrame().parse(byteBufferWrap, logger));
                }
            } catch (IllegalArgumentException unused) {
                logger.error("Parse error while parsing frame of type " + ((int) b) + ", packet will be marked invalid (and dropped)");
                throw new InvalidPacketException("unexpected large int value");
            } catch (BufferUnderflowException | IntegerTooLargeException unused2) {
                logger.error("Parse error while parsing frame of type " + ((int) b) + ".");
                throw new TransportError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR, "invalid frame encoding");
            } catch (InvalidIntegerEncodingException unused3) {
                logger.error("Parse error while parsing frame of type " + ((int) b) + ".");
                throw new TransportError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR, "invalid integer encoding");
            }
        }
    }

    public Long getPacketNumber() {
        long j = this.packetNumber;
        if (j >= 0) {
            return Long.valueOf(j);
        }
        throw new IllegalStateException("PN is not yet known");
    }

    public void setPacketNumber(long j) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        this.packetNumber = j;
    }

    protected ByteBuffer generatePayloadBytes(int i) {
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1500);
        this.frames.stream().forEachOrdered(new Consumer() { // from class: tech.kwik.core.packet.QuicPacket$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((QuicFrame) obj).serialize(byteBufferAllocate);
            }
        });
        if (byteBufferAllocate.position() + i < 4) {
            Padding padding = new Padding((4 - i) - byteBufferAllocate.position());
            this.frames.add(padding);
            padding.serialize(byteBufferAllocate);
        }
        return byteBufferAllocate;
    }

    protected void protectPacketNumberAndPayload(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, Aead aead) {
        int i3;
        int iPosition = byteBuffer.position() - i;
        byte[] bArr = new byte[byteBuffer.position()];
        byteBuffer.get(bArr);
        byte[] bArr2 = new byte[byteBuffer2.limit() + i2];
        byteBuffer2.get(bArr2, 0, byteBuffer2.limit());
        byte[] bArrEncryptPayload = encryptPayload(bArr2, bArr, this.packetNumber, aead);
        byteBuffer.put(bArrEncryptPayload);
        byte[] bArrEncodePacketNumber = encodePacketNumber(this.packetNumber);
        byte[] bArrCreateHeaderProtectionMask = createHeaderProtectionMask(bArrEncryptPayload, bArrEncodePacketNumber.length, aead);
        byte[] bArr3 = new byte[bArrEncodePacketNumber.length];
        int i4 = 0;
        while (i4 < bArrEncodePacketNumber.length) {
            int i5 = i4 + 1;
            bArr3[i4] = (byte) (bArrEncodePacketNumber[i4] ^ bArrCreateHeaderProtectionMask[i5]);
            i4 = i5;
        }
        byte b = byteBuffer.get(0);
        if ((b & 128) == 128) {
            i3 = bArrCreateHeaderProtectionMask[0] & 15;
        } else {
            i3 = bArrCreateHeaderProtectionMask[0] & 31;
        }
        byteBuffer.put(0, (byte) (((byte) i3) ^ b));
        int iPosition2 = byteBuffer.position();
        byteBuffer.put(bArr3);
    }

    static long bytesToInt(byte[] bArr) {
        long j = 0;
        for (byte b : bArr) {
            j = (j << 8) | ((long) (b & 255));
        }
        return j;
    }

    public void addFrame(QuicFrame quicFrame) {
        this.frames.add(quicFrame);
    }

    public void addFrames(List list) {
        this.frames.addAll(list);
    }

    public int getSize() {
        int i = this.packetSize;
        if (i > 0) {
            return i;
        }
        throw new IllegalStateException("no size for " + getClass().getSimpleName());
    }

    public List getFrames() {
        return this.frames;
    }

    public boolean isAckEliciting() {
        return this.frames.stream().anyMatch(new Predicate() { // from class: tech.kwik.core.packet.QuicPacket$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((QuicFrame) obj).isAckEliciting();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isAckOnly$3(QuicFrame quicFrame) {
        return quicFrame instanceof AckFrame;
    }

    public boolean isAckOnly() {
        return this.frames.stream().allMatch(new Predicate() { // from class: tech.kwik.core.packet.QuicPacket$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return QuicPacket.lambda$isAckOnly$3((QuicFrame) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isInflightPacket$4(QuicFrame quicFrame) {
        return quicFrame.isAckEliciting() || (quicFrame instanceof Padding);
    }

    public boolean isInflightPacket() {
        return this.frames.stream().anyMatch(new Predicate() { // from class: tech.kwik.core.packet.QuicPacket$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return QuicPacket.lambda$isInflightPacket$4((QuicFrame) obj);
            }
        });
    }

    public byte[] getDestinationConnectionId() {
        return this.destinationConnectionId;
    }

    public void setIsProbe(boolean z) {
        this.isProbe = z;
    }

    public Version getVersion() {
        return this.quicVersion;
    }
}

package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import org.msgpack.core.MessagePack;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.DecryptionException;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class ShortHeaderPacket extends QuicPacket {
    protected short keyPhaseBit;

    public ShortHeaderPacket(Version version) {
        this.quicVersion = version;
    }

    public ShortHeaderPacket(Version version, byte[] bArr, QuicFrame quicFrame) {
        this.quicVersion = version;
        this.destinationConnectionId = bArr;
        ArrayList arrayList = new ArrayList();
        this.frames = arrayList;
        if (quicFrame != null) {
            arrayList.add(quicFrame);
        }
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public void parse(ByteBuffer byteBuffer, Aead aead, long j, Logger logger, int i) throws InvalidPacketException {
        logger.debug("Parsing " + getClass().getSimpleName());
        if (byteBuffer.remaining() < i + 1) {
            throw new InvalidPacketException();
        }
        if (byteBuffer.position() != 0) {
            throw new IllegalStateException();
        }
        byte b = byteBuffer.get();
        checkPacketType(b);
        byte[] bArr = new byte[i];
        this.destinationConnectionId = bArr;
        byteBuffer.get(bArr);
        logger.debug("Destination connection id", bArr);
        try {
            try {
                parsePacketNumberAndPayload(byteBuffer, b, byteBuffer.limit() - byteBuffer.position(), aead, j, logger);
                aead.confirmKeyUpdateIfInProgress();
            } catch (DecryptionException e) {
                aead.cancelKeyUpdateIfInProgress();
                throw e;
            }
        } finally {
            this.packetSize = byteBuffer.position();
        }
    }

    @Override // tech.kwik.core.packet.QuicPacket
    protected void checkReservedBits(byte b) throws TransportError {
        if ((b & 24) != 0) {
            throw new TransportError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION, "Reserved bits in short header packet are not zero");
        }
    }

    @Override // tech.kwik.core.packet.QuicPacket
    protected void setUnprotectedHeader(byte b) {
        this.keyPhaseBit = (short) ((b & 4) >> 2);
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public int estimateLength(int i) {
        int iComputePacketNumberSize = QuicPacket.computePacketNumberSize(this.packetNumber);
        int iSum = getFrames().stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.core.packet.ShortHeaderPacket$$ExternalSyntheticLambda0
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((QuicFrame) obj).getFrameLength();
            }
        }).sum() + i;
        int iMax = Integer.max(0, (4 - iComputePacketNumberSize) - iSum);
        int length = this.destinationConnectionId.length + 1;
        if (this.packetNumber < 0) {
            iComputePacketNumberSize = 4;
        }
        return length + iComputePacketNumberSize + iSum + iMax + 16;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public EncryptionLevel getEncryptionLevel() {
        return EncryptionLevel.App;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PnSpace getPnSpace() {
        return PnSpace.App;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public byte[] generatePacketBytes(Aead aead) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1500);
        short keyPhase = aead.getKeyPhase();
        this.keyPhaseBit = keyPhase;
        byteBufferAllocate.put(QuicPacket.encodePacketNumberLength((byte) ((keyPhase << 2) | 64), this.packetNumber));
        byteBufferAllocate.put(this.destinationConnectionId);
        byte[] bArrEncodePacketNumber = QuicPacket.encodePacketNumber(this.packetNumber);
        byteBufferAllocate.put(bArrEncodePacketNumber);
        protectPacketNumberAndPayload(byteBufferAllocate, bArrEncodePacketNumber.length, generatePayloadBytes(bArrEncodePacketNumber.length), 0, aead);
        int iLimit = byteBufferAllocate.limit();
        this.packetSize = iLimit;
        byte[] bArr = new byte[iLimit];
        byteBufferAllocate.get(bArr);
        this.packetSize = iLimit;
        return bArr;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData) {
        return packetProcessor.process(this, packetMetaData);
    }

    protected void checkPacketType(byte b) {
        if ((b & MessagePack.Code.NIL) != 64) {
            throw new RuntimeException();
        }
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public byte[] getDestinationConnectionId() {
        return this.destinationConnectionId;
    }

    public String toString() {
        String str = this.isProbe ? "P" : "";
        char cCharAt = getEncryptionLevel().name().charAt(0);
        long j = this.packetNumber;
        String strValueOf = j >= 0 ? Long.valueOf(j) : ".";
        short s = this.keyPhaseBit;
        return "Packet " + str + cCharAt + "|" + strValueOf + "|S" + ((int) s) + "|" + Bytes.bytesToHex(this.destinationConnectionId) + "|" + this.packetSize + "|" + this.frames.size() + "  " + ((String) this.frames.stream().map(new Function() { // from class: tech.kwik.core.packet.ShortHeaderPacket$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((QuicFrame) obj).toString();
            }
        }).collect(Collectors.joining(" ")));
    }
}

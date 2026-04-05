package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LongHeaderPacket extends QuicPacket {
    private static int MIN_PACKET_LENGTH = 10;
    protected byte[] sourceConnectionId;

    protected abstract int estimateAdditionalFieldsLength();

    protected abstract void generateAdditionalFields(ByteBuffer byteBuffer);

    protected abstract byte getPacketType();

    protected abstract void parseAdditionalFields(ByteBuffer byteBuffer);

    public LongHeaderPacket(Version version) {
        this.quicVersion = version;
    }

    public LongHeaderPacket(Version version, byte[] bArr, byte[] bArr2, QuicFrame quicFrame) {
        this.quicVersion = version;
        this.sourceConnectionId = bArr;
        this.destinationConnectionId = bArr2;
        ArrayList arrayList = new ArrayList();
        this.frames = arrayList;
        if (quicFrame != null) {
            arrayList.add(quicFrame);
        }
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public byte[] generatePacketBytes(Aead aead) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1500);
        generateFrameHeaderInvariant(byteBufferAllocate);
        generateAdditionalFields(byteBufferAllocate);
        byte[] bArrEncodePacketNumber = QuicPacket.encodePacketNumber(this.packetNumber);
        ByteBuffer byteBufferGeneratePayloadBytes = generatePayloadBytes(bArrEncodePacketNumber.length);
        addLength(byteBufferAllocate, bArrEncodePacketNumber.length, byteBufferGeneratePayloadBytes.limit());
        byteBufferAllocate.put(bArrEncodePacketNumber);
        protectPacketNumberAndPayload(byteBufferAllocate, bArrEncodePacketNumber.length, byteBufferGeneratePayloadBytes, 0, aead);
        this.packetSize = byteBufferAllocate.limit();
        int iPosition = byteBufferAllocate.position();
        byte[] bArr = new byte[iPosition];
        byteBufferAllocate.get(bArr);
        this.packetSize = iPosition;
        return bArr;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    protected void checkReservedBits(byte b) throws TransportError {
        if ((b & 12) != 0) {
            throw new TransportError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION, "Reserved bits in long header packet are not zero");
        }
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public int estimateLength(int i) {
        int iComputePacketNumberSize = QuicPacket.computePacketNumberSize(this.packetNumber);
        int iSum = getFrames().stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.core.packet.LongHeaderPacket$$ExternalSyntheticLambda1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((QuicFrame) obj).getFrameLength();
            }
        }).sum() + i;
        return this.destinationConnectionId.length + 7 + this.sourceConnectionId.length + estimateAdditionalFieldsLength() + (iSum + 1 > 63 ? 2 : 1) + QuicPacket.computePacketNumberSize(this.packetNumber) + iSum + Integer.max(0, (4 - iComputePacketNumberSize) - iSum) + 16;
    }

    protected void generateFrameHeaderInvariant(ByteBuffer byteBuffer) {
        byte bEncodePacketNumberLength = QuicPacket.encodePacketNumberLength((byte) ((getPacketType() << 4) | 192), this.packetNumber);
        QuicPacket.encodePacketNumberLength(bEncodePacketNumberLength, this.packetNumber);
        byteBuffer.put(bEncodePacketNumberLength);
        byteBuffer.put(this.quicVersion.getBytes());
        byteBuffer.put((byte) this.destinationConnectionId.length);
        byteBuffer.put(this.destinationConnectionId);
        byteBuffer.put((byte) this.sourceConnectionId.length);
        byteBuffer.put(this.sourceConnectionId);
    }

    private void addLength(ByteBuffer byteBuffer, int i, int i2) {
        VariableLengthInteger.encode(i2 + 16 + i, byteBuffer);
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public void parse(ByteBuffer byteBuffer, Aead aead, long j, Logger logger, int i) throws InvalidPacketException, TransportError {
        logger.debug("Parsing " + getClass().getSimpleName());
        if (byteBuffer.position() != 0) {
            throw new IllegalStateException();
        }
        if (byteBuffer.remaining() < MIN_PACKET_LENGTH) {
            throw new InvalidPacketException();
        }
        byte b = byteBuffer.get();
        checkPacketType((b & 48) >> 4);
        if (!Version.parse(byteBuffer.getInt()).equals(this.quicVersion)) {
            throw new InvalidPacketException("Version does not match version of the connection");
        }
        int i2 = byteBuffer.get();
        if (i2 < 0 || i2 > 20) {
            throw new InvalidPacketException();
        }
        if (byteBuffer.remaining() < i2) {
            throw new InvalidPacketException();
        }
        byte[] bArr = new byte[i2];
        this.destinationConnectionId = bArr;
        byteBuffer.get(bArr);
        int i3 = byteBuffer.get();
        if (i3 < 0 || i3 > 20) {
            throw new InvalidPacketException();
        }
        if (byteBuffer.remaining() < i3) {
            throw new InvalidPacketException();
        }
        byte[] bArr2 = new byte[i3];
        this.sourceConnectionId = bArr2;
        byteBuffer.get(bArr2);
        logger.debug("Destination connection id", this.destinationConnectionId);
        logger.debug("Source connection id", this.sourceConnectionId);
        parseAdditionalFields(byteBuffer);
        try {
            int i4 = VariableLengthInteger.parseInt(byteBuffer);
            logger.debug("Length (PN + payload): " + i4);
            try {
                parsePacketNumberAndPayload(byteBuffer, b, i4, aead, j, logger);
            } finally {
                this.packetSize = byteBuffer.position();
            }
        } catch (IllegalArgumentException | IntegerTooLargeException | InvalidIntegerEncodingException unused) {
            throw new TransportError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR);
        }
    }

    public String toString() {
        String str = this.isProbe ? "P" : "";
        char cCharAt = getEncryptionLevel().name().charAt(0);
        long j = this.packetNumber;
        String strValueOf = j >= 0 ? Long.valueOf(j) : ".";
        int i = this.packetSize;
        return "Packet " + str + cCharAt + "|" + strValueOf + "|L|" + (i >= 0 ? Integer.valueOf(i) : ".") + "|" + this.frames.size() + "  " + ((String) this.frames.stream().map(new Function() { // from class: tech.kwik.core.packet.LongHeaderPacket$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((QuicFrame) obj).toString();
            }
        }).collect(Collectors.joining(" ")));
    }

    public byte[] getSourceConnectionId() {
        return this.sourceConnectionId;
    }

    protected void checkPacketType(int i) {
        if (i != getPacketType()) {
            throw new RuntimeException();
        }
    }
}

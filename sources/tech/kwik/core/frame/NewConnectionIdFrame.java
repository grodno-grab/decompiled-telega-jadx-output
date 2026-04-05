package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import java.util.Random;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class NewConnectionIdFrame extends QuicFrame {
    private static Random random = new Random();
    private byte[] connectionId;
    private Version quicVersion;
    private int retirePriorTo;
    private int sequenceNr;
    private byte[] statelessResetToken;

    public NewConnectionIdFrame(Version version) {
        this.quicVersion = version;
    }

    public NewConnectionIdFrame(Version version, int i, int i2, byte[] bArr) {
        this.quicVersion = version;
        this.sequenceNr = i;
        this.retirePriorTo = i2;
        this.connectionId = bArr;
        byte[] bArr2 = new byte[16];
        this.statelessResetToken = bArr2;
        random.nextBytes(bArr2);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.sequenceNr) + 1 + VariableLengthInteger.bytesNeeded(this.retirePriorTo) + 1 + this.connectionId.length + 16;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 24);
        VariableLengthInteger.encode(this.sequenceNr, byteBuffer);
        VariableLengthInteger.encode(this.retirePriorTo, byteBuffer);
        byteBuffer.put((byte) this.connectionId.length);
        byteBuffer.put(this.connectionId);
        byteBuffer.put(this.statelessResetToken);
    }

    public NewConnectionIdFrame parse(ByteBuffer byteBuffer, Logger logger) throws TransportError {
        byteBuffer.get();
        this.sequenceNr = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        this.retirePriorTo = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        int i = byteBuffer.get();
        if (i < 1 || i > 20) {
            throw new TransportError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR, "invalid connection id length");
        }
        byte[] bArr = new byte[i];
        this.connectionId = bArr;
        byteBuffer.get(bArr);
        byte[] bArr2 = new byte[16];
        this.statelessResetToken = bArr2;
        byteBuffer.get(bArr2);
        return this;
    }

    public String toString() {
        return "NewConnectionIdFrame[" + this.sequenceNr + ",<" + this.retirePriorTo + "|" + Bytes.bytesToHex(this.connectionId) + "|" + Bytes.bytesToHex(this.statelessResetToken) + "]";
    }

    public int getSequenceNr() {
        return this.sequenceNr;
    }

    public byte[] getConnectionId() {
        return this.connectionId;
    }

    public int getRetirePriorTo() {
        return this.retirePriorTo;
    }

    public byte[] getStatelessResetToken() {
        return this.statelessResetToken;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

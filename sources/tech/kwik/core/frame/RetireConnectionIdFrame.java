package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class RetireConnectionIdFrame extends QuicFrame {
    private int sequenceNr;

    public RetireConnectionIdFrame(Version version) {
    }

    public RetireConnectionIdFrame(Version version, int i) {
        this.sequenceNr = i;
    }

    public RetireConnectionIdFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.sequenceNr = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.sequenceNr) + 1;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 25);
        VariableLengthInteger.encode(this.sequenceNr, byteBuffer);
    }

    public String toString() {
        return "RetireConnectionIdFrame[" + this.sequenceNr + "]";
    }

    public boolean equals(Object obj) {
        return (obj instanceof RetireConnectionIdFrame) && ((RetireConnectionIdFrame) obj).sequenceNr == this.sequenceNr;
    }

    public int hashCode() {
        return Integer.hashCode(this.sequenceNr);
    }

    public int getSequenceNr() {
        return this.sequenceNr;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

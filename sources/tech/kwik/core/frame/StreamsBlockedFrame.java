package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class StreamsBlockedFrame extends QuicFrame {
    private boolean bidirectional;
    private long streamLimit;

    public StreamsBlockedFrame parse(ByteBuffer byteBuffer, Logger logger) {
        this.bidirectional = byteBuffer.get() == 22;
        this.streamLimit = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.streamLimit) + 1;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put(this.bidirectional ? (byte) 22 : (byte) 23);
        VariableLengthInteger.encode(this.streamLimit, byteBuffer);
    }

    public String toString() {
        return "StreamsBlockedFrame[" + (this.bidirectional ? "B" : "U") + "|" + this.streamLimit + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class DataBlockedFrame extends QuicFrame {
    private long streamDataLimit;

    public DataBlockedFrame() {
    }

    public DataBlockedFrame(long j) {
        this.streamDataLimit = j;
    }

    public DataBlockedFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.streamDataLimit = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.streamDataLimit) + 1;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 20);
        VariableLengthInteger.encode(this.streamDataLimit, byteBuffer);
    }

    public String toString() {
        return "DataBlockedFrame[" + this.streamDataLimit + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

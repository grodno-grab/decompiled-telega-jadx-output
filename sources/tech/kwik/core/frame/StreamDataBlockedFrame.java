package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class StreamDataBlockedFrame extends QuicFrame {
    private long streamDataLimit;
    private int streamId;

    public StreamDataBlockedFrame() {
    }

    public StreamDataBlockedFrame(Version version, int i, long j) {
        this.streamId = i;
        this.streamDataLimit = j;
    }

    public StreamDataBlockedFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.streamId = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        this.streamDataLimit = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.streamId) + 1 + VariableLengthInteger.bytesNeeded(this.streamDataLimit);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 21);
        VariableLengthInteger.encode(this.streamId, byteBuffer);
        VariableLengthInteger.encode(this.streamDataLimit, byteBuffer);
    }

    public static int getMaxSize(int i) {
        return VariableLengthInteger.bytesNeeded(i) + 9;
    }

    public String toString() {
        return "StreamDataBlockedFrame[" + this.streamId + "|" + this.streamDataLimit + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

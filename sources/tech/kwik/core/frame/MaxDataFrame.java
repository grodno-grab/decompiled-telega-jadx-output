package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class MaxDataFrame extends QuicFrame {
    private long maxData;

    public MaxDataFrame() {
    }

    public MaxDataFrame(long j) {
        this.maxData = j;
    }

    public MaxDataFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.maxData = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.maxData) + 1;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 16);
        VariableLengthInteger.encode(this.maxData, byteBuffer);
    }

    public long getMaxData() {
        return this.maxData;
    }

    public String toString() {
        return "MaxDataFrame[" + this.maxData + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

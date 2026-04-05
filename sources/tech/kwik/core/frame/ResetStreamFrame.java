package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class ResetStreamFrame extends QuicFrame {
    private long errorCode;
    private long finalSize;
    private int streamId;

    public static int getMaximumFrameSize(int i, long j) {
        return VariableLengthInteger.bytesNeeded(i) + 1 + VariableLengthInteger.bytesNeeded(j) + 8;
    }

    public ResetStreamFrame() {
    }

    public ResetStreamFrame(int i, long j, long j2) {
        this.streamId = i;
        this.errorCode = j;
        this.finalSize = j2;
    }

    public ResetStreamFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.streamId = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        this.errorCode = VariableLengthInteger.parseLong(byteBuffer);
        this.finalSize = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.streamId) + 1 + VariableLengthInteger.bytesNeeded(this.errorCode) + VariableLengthInteger.bytesNeeded(this.finalSize);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 4);
        VariableLengthInteger.encode(this.streamId, byteBuffer);
        VariableLengthInteger.encode(this.errorCode, byteBuffer);
        VariableLengthInteger.encode(this.finalSize, byteBuffer);
    }

    public String toString() {
        return "ResetStreamFrame[" + this.streamId + "|" + this.errorCode + "|" + this.finalSize + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }

    public int getStreamId() {
        return this.streamId;
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    public long getFinalSize() {
        return this.finalSize;
    }
}

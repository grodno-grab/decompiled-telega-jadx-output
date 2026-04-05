package tech.kwik.core.frame;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class MaxStreamDataFrame extends QuicFrame {
    private long maxData;
    private int streamId;

    public MaxStreamDataFrame() {
    }

    public MaxStreamDataFrame(int i, long j) {
        this.streamId = i;
        this.maxData = j;
    }

    public MaxStreamDataFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.streamId = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        this.maxData = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.streamId) + 1 + VariableLengthInteger.bytesNeeded(this.maxData);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 17);
        VariableLengthInteger.encode(this.streamId, byteBuffer);
        VariableLengthInteger.encode(this.maxData, byteBuffer);
    }

    public String toString() {
        return "MaxStreamDataFrame[" + this.streamId + StringUtils.PROCESS_POSTFIX_DELIMITER + this.maxData + "]";
    }

    public int getStreamId() {
        return this.streamId;
    }

    public long getMaxData() {
        return this.maxData;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

package tech.kwik.core.frame;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class StopSendingFrame extends QuicFrame {
    private long errorCode;
    private int streamId;

    public StopSendingFrame(Version version) {
    }

    public StopSendingFrame(Version version, Integer num, Long l) {
        this.streamId = num.intValue();
        this.errorCode = l.longValue();
    }

    public StopSendingFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        this.streamId = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        this.errorCode = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.streamId) + 1 + VariableLengthInteger.bytesNeeded(this.errorCode);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 5);
        VariableLengthInteger.encode(this.streamId, byteBuffer);
        VariableLengthInteger.encode(this.errorCode, byteBuffer);
    }

    public String toString() {
        return "StopSendingFrame[" + this.streamId + StringUtils.PROCESS_POSTFIX_DELIMITER + this.errorCode + "]";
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
}

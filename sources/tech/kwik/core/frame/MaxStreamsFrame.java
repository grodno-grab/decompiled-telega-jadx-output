package tech.kwik.core.frame;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class MaxStreamsFrame extends QuicFrame {
    private boolean appliesToBidirectional;
    private long maxStreams;

    public MaxStreamsFrame(long j, boolean z) {
        this.maxStreams = j;
        this.appliesToBidirectional = z;
    }

    public MaxStreamsFrame() {
    }

    public MaxStreamsFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byte b = byteBuffer.get();
        if (b != 18 && b != 19) {
            throw new RuntimeException();
        }
        this.appliesToBidirectional = b == 18;
        this.maxStreams = VariableLengthInteger.parseLong(byteBuffer);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.maxStreams) + 1;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) (this.appliesToBidirectional ? 18 : 19));
        VariableLengthInteger.encode(this.maxStreams, byteBuffer);
    }

    public String toString() {
        return "MaxStreamsFrame[" + (this.appliesToBidirectional ? "B" : "U") + StringUtils.COMMA + this.maxStreams + "]";
    }

    public long getMaxStreams() {
        return this.maxStreams;
    }

    public boolean isAppliesToBidirectional() {
        return this.appliesToBidirectional;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

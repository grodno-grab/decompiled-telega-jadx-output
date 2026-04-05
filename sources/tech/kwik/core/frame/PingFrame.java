package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class PingFrame extends QuicFrame {
    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return 1;
    }

    public PingFrame() {
    }

    public PingFrame(Version version) {
    }

    public PingFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 1);
    }

    public String toString() {
        return "PingFrame[]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

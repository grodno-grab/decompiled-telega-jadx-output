package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class HandshakeDoneFrame extends QuicFrame {
    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return 1;
    }

    public HandshakeDoneFrame(Version version) {
    }

    public HandshakeDoneFrame parse(ByteBuffer byteBuffer, Logger logger) {
        if (byteBuffer.get() == 30) {
            return this;
        }
        throw new RuntimeException();
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 30);
    }

    public String toString() {
        return "HandshakeDoneFrame[]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

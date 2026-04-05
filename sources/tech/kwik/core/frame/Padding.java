package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class Padding extends QuicFrame {
    private int length;

    @Override // tech.kwik.core.frame.QuicFrame
    public boolean isAckEliciting() {
        return false;
    }

    public Padding() {
    }

    public Padding(int i) {
        this.length = i;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return this.length;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put(new byte[this.length]);
    }

    public Padding parse(ByteBuffer byteBuffer, Logger logger) {
        byte b = 0;
        while (byteBuffer.position() < byteBuffer.limit() && (b = byteBuffer.get()) == 0) {
            this.length++;
        }
        if (b != 0) {
        }
        return this;
    }

    public String toString() {
        return "Padding(" + this.length + ")";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

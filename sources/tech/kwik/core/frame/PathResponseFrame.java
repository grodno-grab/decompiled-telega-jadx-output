package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class PathResponseFrame extends QuicFrame {
    private byte[] data;

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return 9;
    }

    public PathResponseFrame(Version version, byte[] bArr) {
        if (bArr.length != 8) {
            throw new IllegalArgumentException("Path Response Frame must contain 8 bytes data");
        }
        this.data = bArr;
    }

    public PathResponseFrame(Version version) {
    }

    public PathResponseFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        byte[] bArr = new byte[8];
        this.data = bArr;
        byteBuffer.get(bArr);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 27);
        byteBuffer.put(this.data);
    }

    public String toString() {
        return "PathResponseFrame[" + Bytes.bytesToHex(this.data) + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

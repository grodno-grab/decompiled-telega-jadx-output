package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class PathChallengeFrame extends QuicFrame {
    private byte[] data;

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return 9;
    }

    public PathChallengeFrame(Version version) {
    }

    public PathChallengeFrame parse(ByteBuffer byteBuffer, Logger logger) {
        if (byteBuffer.get() != 26) {
            throw new RuntimeException();
        }
        byte[] bArr = new byte[8];
        this.data = bArr;
        byteBuffer.get(bArr);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 26);
        byteBuffer.put(this.data);
    }

    public byte[] getData() {
        return this.data;
    }

    public String toString() {
        return "PathChallengeFrame[" + Bytes.bytesToHex(this.data) + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

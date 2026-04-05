package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class NewTokenFrame extends QuicFrame {
    private byte[] newToken;

    public NewTokenFrame parse(ByteBuffer byteBuffer, Logger logger) {
        byteBuffer.get();
        byte[] bArr = new byte[VariableLengthInteger.parseInt(byteBuffer)];
        this.newToken = bArr;
        byteBuffer.get(bArr);
        logger.debug("Got New Token: ", this.newToken);
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.newToken.length) + 1 + this.newToken.length;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 7);
        VariableLengthInteger.encode(this.newToken.length, byteBuffer);
        byteBuffer.put(this.newToken);
    }

    public String toString() {
        return "NewTokenFrame[" + Bytes.bytesToHex(this.newToken) + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }

    public byte[] getToken() {
        return this.newToken;
    }
}

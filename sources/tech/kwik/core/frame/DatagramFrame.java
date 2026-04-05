package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.ImplementationError;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class DatagramFrame extends QuicFrame {
    private byte[] data;

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.data.length) + 1 + this.data.length;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 49);
        VariableLengthInteger.encode(this.data.length, byteBuffer);
        byteBuffer.put(this.data);
    }

    public QuicFrame parse(ByteBuffer byteBuffer, Logger logger) throws InvalidIntegerEncodingException, IntegerTooLargeException {
        int i = VariableLengthInteger.parseInt(byteBuffer);
        if (i == 49) {
            byte[] bArr = new byte[VariableLengthInteger.parseInt(byteBuffer)];
            this.data = bArr;
            byteBuffer.get(bArr);
        } else if (i == 48) {
            byte[] bArr2 = new byte[byteBuffer.remaining()];
            this.data = bArr2;
            byteBuffer.get(bArr2);
        } else {
            throw new ImplementationError();
        }
        return this;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }

    public String toString() {
        return "DatagramFrame [" + Bytes.bytesToHex(this.data) + "]";
    }

    public byte[] getData() {
        return this.data;
    }
}

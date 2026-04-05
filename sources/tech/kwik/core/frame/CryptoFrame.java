package tech.kwik.core.frame;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.stream.StreamElement;

/* JADX INFO: loaded from: classes5.dex */
public class CryptoFrame extends QuicFrame implements StreamElement {
    private byte[] bytes;
    private byte[] cryptoData;
    private int length;
    private long offset;

    @Override // tech.kwik.core.stream.StreamElement
    public boolean isFinal() {
        return false;
    }

    public CryptoFrame() {
    }

    public CryptoFrame(Version version, long j, byte[] bArr) {
        this.offset = j;
        this.cryptoData = bArr;
        this.length = bArr.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 12);
        VariableLengthInteger.encode(6, byteBufferAllocate);
        VariableLengthInteger.encode(j, byteBufferAllocate);
        VariableLengthInteger.encode(bArr.length, byteBufferAllocate);
        byteBufferAllocate.put(bArr);
        this.bytes = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.get(this.bytes);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.offset) + 1 + VariableLengthInteger.bytesNeeded(this.cryptoData.length) + this.cryptoData.length;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 6);
        VariableLengthInteger.encode(this.offset, byteBuffer);
        VariableLengthInteger.encode(this.cryptoData.length, byteBuffer);
        byteBuffer.put(this.cryptoData);
    }

    public CryptoFrame parse(ByteBuffer byteBuffer, Logger logger) throws InvalidIntegerEncodingException, IntegerTooLargeException {
        logger.debug("Parsing Crypto frame");
        byteBuffer.get();
        this.offset = VariableLengthInteger.parseLong(byteBuffer);
        int i = VariableLengthInteger.parseInt(byteBuffer);
        this.length = i;
        byte[] bArr = new byte[i];
        this.cryptoData = bArr;
        byteBuffer.get(bArr);
        logger.decrypted("Crypto data [" + this.offset + StringUtils.COMMA + this.length + "]", this.cryptoData);
        return this;
    }

    public String toString() {
        return "CryptoFrame[" + this.offset + StringUtils.COMMA + this.length + "]";
    }

    @Override // tech.kwik.core.stream.StreamElement
    public byte[] getStreamData() {
        return this.cryptoData;
    }

    @Override // tech.kwik.core.stream.StreamElement
    public long getOffset() {
        return this.offset;
    }

    @Override // tech.kwik.core.stream.StreamElement
    public int getLength() {
        return this.length;
    }

    @Override // tech.kwik.core.stream.StreamElement
    public long getUpToOffset() {
        return this.offset + ((long) this.length);
    }

    @Override // java.lang.Comparable
    public int compareTo(StreamElement streamElement) {
        if (this.offset != streamElement.getOffset()) {
            return Long.compare(this.offset, streamElement.getOffset());
        }
        return Long.compare(this.length, streamElement.getLength());
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

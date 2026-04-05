package tech.kwik.core.frame;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.stream.StreamElement;

/* JADX INFO: loaded from: classes5.dex */
public class StreamFrame extends QuicFrame implements StreamElement {
    private int frameLength;
    private boolean isFinal;
    private int length;
    private long offset;
    private byte[] streamData;
    private int streamId;
    private StreamType streamType;

    public StreamFrame() {
    }

    public StreamFrame(Version version, int i, long j, byte[] bArr, boolean z) {
        this(version, i, j, bArr, 0, bArr.length, z);
    }

    public StreamFrame(int i, long j, byte[] bArr, int i2, int i3, boolean z) {
        this(Version.getDefault(), i, j, bArr, i2, i3, z);
    }

    public StreamFrame(Version version, final int i, long j, byte[] bArr, int i2, int i3, boolean z) {
        this.streamType = (StreamType) Stream.of((Object[]) StreamType.values()).filter(new Predicate() { // from class: tech.kwik.core.frame.StreamFrame$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StreamFrame.lambda$new$0(i, (StreamType) obj);
            }
        }).findFirst().get();
        this.streamId = i;
        this.offset = j;
        byte[] bArr2 = new byte[i3];
        this.streamData = bArr2;
        ByteBuffer.wrap(bArr2).put(bArr, i2, i3);
        this.length = i3;
        this.isFinal = z;
        this.frameLength = VariableLengthInteger.bytesNeeded(i) + 1 + VariableLengthInteger.bytesNeeded(this.offset) + VariableLengthInteger.bytesNeeded(this.length) + this.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(int i, StreamType streamType) {
        return streamType.value == (i & 3);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        if (this.frameLength > byteBuffer.remaining()) {
            throw new IllegalArgumentException();
        }
        byte b = (byte) 14;
        if (this.isFinal) {
            b = (byte) (b | 1);
        }
        byteBuffer.put(b);
        VariableLengthInteger.encode(this.streamId, byteBuffer);
        VariableLengthInteger.encode(this.offset, byteBuffer);
        VariableLengthInteger.encode(this.length, byteBuffer);
        byteBuffer.put(this.streamData);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return this.frameLength;
    }

    public StreamFrame parse(ByteBuffer byteBuffer, Logger logger) {
        int iPosition = byteBuffer.position();
        byte b = byteBuffer.get();
        boolean z = (b & 4) == 4;
        boolean z2 = (b & 2) == 2;
        this.isFinal = (b & 1) == 1;
        this.streamId = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        this.streamType = (StreamType) Stream.of((Object[]) StreamType.values()).filter(new Predicate() { // from class: tech.kwik.core.frame.StreamFrame$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$parse$1((StreamType) obj);
            }
        }).findFirst().get();
        if (z) {
            this.offset = VariableLengthInteger.parseLong(byteBuffer);
        }
        if (z2) {
            this.length = VariableLengthInteger.parseInt(byteBuffer);
        } else {
            this.length = byteBuffer.limit() - byteBuffer.position();
        }
        byte[] bArr = new byte[this.length];
        this.streamData = bArr;
        byteBuffer.get(bArr);
        this.frameLength = byteBuffer.position() - iPosition;
        logger.decrypted("Stream data", this.streamData);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$parse$1(StreamType streamType) {
        return streamType.value == (this.streamId & 3);
    }

    public String toString() {
        return "StreamFrame[" + this.streamId + "(" + this.streamType.abbrev + ")," + this.offset + StringUtils.COMMA + this.length + (this.isFinal ? ",fin" : "") + "]";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamFrame)) {
            return false;
        }
        StreamFrame streamFrame = (StreamFrame) obj;
        return this.streamId == streamFrame.streamId && this.offset == streamFrame.offset && this.length == streamFrame.length && this.isFinal == streamFrame.isFinal && Arrays.equals(this.streamData, streamFrame.streamData);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.streamId), Long.valueOf(this.offset), Integer.valueOf(this.length));
    }

    @Override // java.lang.Comparable
    public int compareTo(StreamElement streamElement) {
        if (this.offset != streamElement.getOffset()) {
            return Long.compare(this.offset, streamElement.getOffset());
        }
        return Long.compare(this.length, streamElement.getLength());
    }

    public int getStreamId() {
        return this.streamId;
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
    public byte[] getStreamData() {
        return this.streamData;
    }

    @Override // tech.kwik.core.stream.StreamElement
    public long getUpToOffset() {
        return this.offset + ((long) this.length);
    }

    @Override // tech.kwik.core.stream.StreamElement
    public boolean isFinal() {
        return this.isFinal;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

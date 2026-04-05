package tech.kwik.core.frame;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class AckFrame extends QuicFrame {
    private static final int FIXED_SENDER_ACK_DELAY_SCALE = (int) Math.pow(2.0d, 3.0d);
    private int ackDelay;
    private List acknowledgedRanges;
    private int delayScale;
    private byte[] frameBytes;
    private long largestAcknowledged;
    private String stringRepresentation;

    @Override // tech.kwik.core.frame.QuicFrame
    public boolean isAckEliciting() {
        return false;
    }

    public AckFrame() {
        this.delayScale = 8;
        this.stringRepresentation = null;
    }

    public AckFrame(Version version, List list, int i) {
        this.delayScale = 8;
        this.stringRepresentation = null;
        if (!Range.validRangeList(list)) {
            throw new IllegalArgumentException("invalid range");
        }
        this.acknowledgedRanges = AckFrame$$ExternalSyntheticBackport0.m(list);
        int i2 = FIXED_SENDER_ACK_DELAY_SCALE;
        this.delayScale = i2;
        this.ackDelay = (i * 1000) / i2;
        Iterator it = list.iterator();
        Range range = (Range) it.next();
        this.largestAcknowledged = range.getLargest();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1000);
        byteBufferAllocate.put((byte) 2);
        VariableLengthInteger.encode(this.largestAcknowledged, byteBufferAllocate);
        VariableLengthInteger.encode(this.ackDelay, byteBufferAllocate);
        VariableLengthInteger.encode(list.size() - 1, byteBufferAllocate);
        VariableLengthInteger.encode(range.size() - 1, byteBufferAllocate);
        long smallest = range.getSmallest();
        while (it.hasNext()) {
            Range range2 = (Range) it.next();
            int largest = (int) ((smallest - range2.getLargest()) - 2);
            int size = range2.size() - 1;
            VariableLengthInteger.encode(largest, byteBufferAllocate);
            VariableLengthInteger.encode(size, byteBufferAllocate);
            smallest = range2.getSmallest();
        }
        this.frameBytes = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.get(this.frameBytes);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        byte[] bArr = this.frameBytes;
        if (bArr != null) {
            return bArr.length;
        }
        throw new IllegalStateException("frame length not known for parsed frames");
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        byteBuffer.put(this.frameBytes);
    }

    public AckFrame parse(ByteBuffer byteBuffer, Logger logger) throws InvalidIntegerEncodingException, TransportError, IntegerTooLargeException {
        logger.debug("Parsing AckFrame");
        this.acknowledgedRanges = new ArrayList();
        byte b = byteBuffer.get();
        this.largestAcknowledged = VariableLengthInteger.parseLong(byteBuffer);
        this.ackDelay = parseVariableLengthIntegerLimitedToInt(byteBuffer);
        int i = VariableLengthInteger.parseInt(byteBuffer);
        long jAddAcknowledgeRange = this.largestAcknowledged - ((long) (addAcknowledgeRange(this.largestAcknowledged, parseVariableLengthIntegerLimitedToInt(byteBuffer) + 1) - 1));
        for (int i2 = 0; i2 < i; i2++) {
            int variableLengthIntegerLimitedToInt = parseVariableLengthIntegerLimitedToInt(byteBuffer) + 1;
            jAddAcknowledgeRange -= (long) (variableLengthIntegerLimitedToInt + addAcknowledgeRange((jAddAcknowledgeRange - ((long) variableLengthIntegerLimitedToInt)) - 1, parseVariableLengthIntegerLimitedToInt(byteBuffer) + 1));
        }
        if (b == 3) {
            VariableLengthInteger.parseLong(byteBuffer);
            VariableLengthInteger.parseLong(byteBuffer);
            VariableLengthInteger.parseLong(byteBuffer);
        }
        return this;
    }

    private int addAcknowledgeRange(long j, int i) throws TransportError {
        long j2 = (j - ((long) i)) + 1;
        if (j2 < 0) {
            throw new TransportError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR, "negative packet number in ACK frame");
        }
        this.acknowledgedRanges.add(new Range(j2, j));
        return i;
    }

    public Stream getAckedPacketNumbers() {
        return this.acknowledgedRanges.stream().flatMap(new Function() { // from class: tech.kwik.core.frame.AckFrame$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Range) obj).stream();
            }
        });
    }

    public List getAcknowledgedRanges() {
        return this.acknowledgedRanges;
    }

    public String toString() {
        if (this.stringRepresentation == null) {
            this.stringRepresentation = (String) this.acknowledgedRanges.stream().map(new Function() { // from class: tech.kwik.core.frame.AckFrame$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return AckFrame.lambda$toString$1((Range) obj);
                }
            }).collect(Collectors.joining(StringUtils.COMMA));
        }
        return "AckFrame[" + this.stringRepresentation + "|Δ" + ((this.ackDelay * this.delayScale) / 1000) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$toString$1(Range range) {
        StringBuilder sb;
        if (range.size() == 1) {
            long largest = range.getLargest();
            sb = new StringBuilder();
            sb.append(largest);
        } else {
            long largest2 = range.getLargest();
            long smallest = range.getSmallest();
            sb = new StringBuilder();
            sb.append(largest2);
            sb.append("-");
            sb.append(smallest);
        }
        return sb.toString();
    }

    public long getLargestAcknowledged() {
        return this.largestAcknowledged;
    }

    public int getAckDelay() {
        return (this.ackDelay * this.delayScale) / 1000;
    }

    public void setDelayExponent(int i) {
        this.delayScale = (int) Math.pow(2.0d, i);
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}

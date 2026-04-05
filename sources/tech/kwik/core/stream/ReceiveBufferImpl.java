package tech.kwik.core.stream;

import java.nio.ByteBuffer;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListSet;

/* JADX INFO: loaded from: classes5.dex */
public class ReceiveBufferImpl implements ReceiveBuffer {
    private volatile long bufferedOutOfOrderData;
    private final Queue contiguousFrames;
    private volatile long contiguousUpToOffset;
    private volatile boolean discarded;
    private final int maxCombinedFrameSize;
    private final NavigableSet outOfOrderFrames;
    private volatile long readUpToOffset;
    private volatile long streamEndOffset;

    public ReceiveBufferImpl() {
        this(5120);
    }

    public ReceiveBufferImpl(int i) {
        this.outOfOrderFrames = new ConcurrentSkipListSet();
        this.contiguousFrames = new ConcurrentLinkedQueue();
        this.contiguousUpToOffset = 0L;
        this.readUpToOffset = 0L;
        this.streamEndOffset = -1L;
        this.maxCombinedFrameSize = i;
    }

    @Override // tech.kwik.core.stream.ReceiveBuffer
    public long bytesAvailable() {
        return this.contiguousUpToOffset - this.readUpToOffset;
    }

    public boolean allRead() {
        return this.streamEndOffset >= 0 && this.readUpToOffset == this.streamEndOffset;
    }

    @Override // tech.kwik.core.stream.ReceiveBuffer
    public int read(ByteBuffer byteBuffer) {
        if (allRead()) {
            return -1;
        }
        StreamElement streamElement = (StreamElement) this.contiguousFrames.peek();
        int i = 0;
        while (streamElement != null && byteBuffer.hasRemaining()) {
            int iMin = (int) Long.min(byteBuffer.remaining(), streamElement.getUpToOffset() - this.readUpToOffset);
            byteBuffer.put(streamElement.getStreamData(), (int) (this.readUpToOffset - streamElement.getOffset()), iMin);
            this.readUpToOffset += (long) iMin;
            i += iMin;
            if (this.readUpToOffset == streamElement.getUpToOffset()) {
                this.contiguousFrames.remove();
                streamElement = (StreamElement) this.contiguousFrames.peek();
            }
        }
        return i;
    }

    @Override // tech.kwik.core.stream.ReceiveBuffer
    public boolean allDataReceived() {
        return this.streamEndOffset >= 0 && this.contiguousUpToOffset == this.streamEndOffset;
    }

    @Override // tech.kwik.core.stream.ReceiveBuffer
    public long readOffset() {
        return this.readUpToOffset;
    }

    @Override // tech.kwik.core.stream.ReceiveBuffer
    public boolean add(StreamElement streamElement) throws Exception {
        try {
            if (streamElement.getLength() > 0) {
                addWithoutOverlap(streamElement);
            }
            if (streamElement.isFinal()) {
                this.streamEndOffset = streamElement.getUpToOffset();
            }
            long j = this.contiguousUpToOffset;
            while (!this.outOfOrderFrames.isEmpty() && ((StreamElement) this.outOfOrderFrames.first()).getOffset() <= this.contiguousUpToOffset) {
                StreamElement streamElementShrinkFrame = (StreamElement) this.outOfOrderFrames.pollFirst();
                if (streamElementShrinkFrame.getUpToOffset() > this.contiguousUpToOffset) {
                    if (streamElementShrinkFrame.getOffset() < this.contiguousUpToOffset) {
                        streamElementShrinkFrame = shrinkFrame(streamElementShrinkFrame, this.contiguousUpToOffset, streamElementShrinkFrame.getUpToOffset());
                    }
                    this.contiguousFrames.add(streamElementShrinkFrame);
                    this.contiguousUpToOffset = streamElementShrinkFrame.getUpToOffset();
                    this.bufferedOutOfOrderData -= (long) streamElementShrinkFrame.getLength();
                }
            }
            return this.contiguousUpToOffset > j;
        } catch (Exception e) {
            if (this.discarded) {
                return false;
            }
            throw e;
        }
    }

    private void addWithoutOverlap(StreamElement streamElement) {
        StreamElement streamElement2 = (StreamElement) this.outOfOrderFrames.lower(streamElement);
        if (streamElement2 != null && overlapping(streamElement2, streamElement)) {
            if (combinedLength(streamElement2, streamElement) <= this.maxCombinedFrameSize) {
                streamElement = combine(streamElement2, streamElement);
                this.outOfOrderFrames.remove(streamElement2);
                this.bufferedOutOfOrderData -= (long) streamElement2.getLength();
            } else {
                streamElement = shrinkFrame(streamElement, streamElement2.getUpToOffset(), streamElement.getUpToOffset());
                if (this.outOfOrderFrames.lower(streamElement) != streamElement2) {
                    StreamElement streamElement3 = (StreamElement) this.outOfOrderFrames.lower(streamElement);
                    streamElement = combine(streamElement3, streamElement);
                    this.outOfOrderFrames.remove(streamElement3);
                    this.bufferedOutOfOrderData -= (long) streamElement3.getLength();
                }
            }
        }
        StreamElement streamElementCombineWithElementsAfter = combineWithElementsAfter(streamElement);
        if (this.outOfOrderFrames.add(streamElementCombineWithElementsAfter)) {
            this.bufferedOutOfOrderData += (long) streamElementCombineWithElementsAfter.getLength();
        }
    }

    StreamElement combineWithElementsAfter(StreamElement streamElement) {
        StreamElement streamElement2 = (StreamElement) this.outOfOrderFrames.higher(streamElement);
        while (streamElement2 != null && overlapping(streamElement, streamElement2)) {
            if (combinedLength(streamElement, streamElement2) <= this.maxCombinedFrameSize) {
                streamElement = combine(streamElement, streamElement2);
                this.outOfOrderFrames.remove(streamElement2);
                this.bufferedOutOfOrderData -= (long) streamElement2.getLength();
            } else {
                streamElement = shrinkFrame(streamElement, streamElement.getOffset(), streamElement2.getOffset());
            }
            streamElement2 = (StreamElement) this.outOfOrderFrames.higher(streamElement);
        }
        return streamElement;
    }

    static boolean overlapping(StreamElement streamElement, StreamElement streamElement2) {
        return streamElement.getUpToOffset() > streamElement2.getOffset();
    }

    static long combinedLength(StreamElement streamElement, StreamElement streamElement2) {
        return Long.max(streamElement.getUpToOffset(), streamElement2.getUpToOffset()) - Long.min(streamElement.getOffset(), streamElement2.getOffset());
    }

    static StreamElement combine(StreamElement streamElement, StreamElement streamElement2) {
        if (contains(streamElement, streamElement2)) {
            return streamElement;
        }
        if (contains(streamElement2, streamElement)) {
            return streamElement2;
        }
        int upToOffset = (int) (streamElement.getUpToOffset() - streamElement2.getOffset());
        byte[] bArr = new byte[(streamElement.getLength() + streamElement2.getLength()) - upToOffset];
        System.arraycopy(streamElement.getStreamData(), 0, bArr, 0, streamElement.getLength());
        System.arraycopy(streamElement2.getStreamData(), upToOffset, bArr, streamElement.getLength(), streamElement2.getLength() - upToOffset);
        return new SimpleStreamElement(streamElement.getOffset(), bArr, streamElement.isFinal() || streamElement2.isFinal());
    }

    private static StreamElement shrinkFrame(StreamElement streamElement, long j, long j2) {
        int i = (int) (j2 - j);
        if (i == streamElement.getLength()) {
            return streamElement;
        }
        byte[] bArr = new byte[i];
        System.arraycopy(streamElement.getStreamData(), (int) (j - streamElement.getOffset()), bArr, 0, i);
        return new SimpleStreamElement(j, bArr, streamElement.isFinal());
    }

    static boolean contains(StreamElement streamElement, StreamElement streamElement2) {
        return streamElement.getOffset() <= streamElement2.getOffset() && streamElement.getUpToOffset() >= streamElement2.getUpToOffset();
    }

    @Override // tech.kwik.core.stream.ReceiveBuffer
    public void discardAllData() {
        this.discarded = true;
        this.outOfOrderFrames.clear();
        this.bufferedOutOfOrderData = 0L;
        this.contiguousFrames.clear();
    }

    private static class SimpleStreamElement implements StreamElement {
        private final byte[] data;
        private final boolean isFinal;
        private final long offset;

        public SimpleStreamElement(long j, byte[] bArr, boolean z) {
            this.offset = j;
            this.data = bArr;
            this.isFinal = z;
        }

        @Override // tech.kwik.core.stream.StreamElement
        public long getOffset() {
            return this.offset;
        }

        @Override // tech.kwik.core.stream.StreamElement
        public int getLength() {
            return this.data.length;
        }

        @Override // tech.kwik.core.stream.StreamElement
        public byte[] getStreamData() {
            return this.data;
        }

        @Override // tech.kwik.core.stream.StreamElement
        public long getUpToOffset() {
            return this.offset + ((long) this.data.length);
        }

        @Override // tech.kwik.core.stream.StreamElement
        public boolean isFinal() {
            return this.isFinal;
        }

        @Override // java.lang.Comparable
        public int compareTo(StreamElement streamElement) {
            if (this.offset != streamElement.getOffset()) {
                return Long.compare(this.offset, streamElement.getOffset());
            }
            return Integer.compare(this.data.length, streamElement.getLength());
        }

        public String toString() {
            long j = this.offset;
            return j + ".." + ((((long) this.data.length) + j) - 1);
        }
    }
}

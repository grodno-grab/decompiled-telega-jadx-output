package tech.kwik.core.stream;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import tech.kwik.core.frame.StreamFrame;

/* JADX INFO: loaded from: classes5.dex */
public class RetransmitBuffer {
    private Queue data = new ConcurrentLinkedQueue();

    public void add(StreamFrame streamFrame) {
        this.data.add(streamFrame);
    }

    public StreamFrame getFrameToRetransmit(int i) {
        if (this.data.isEmpty()) {
            return null;
        }
        StreamFrame streamFrame = (StreamFrame) this.data.poll();
        if (streamFrame.getFrameLength() <= i) {
            return streamFrame;
        }
        StreamFrame streamFrame2 = new StreamFrame(streamFrame.getStreamId(), streamFrame.getOffset(), streamFrame.getStreamData(), 0, streamFrame.getLength() - (streamFrame.getFrameLength() - i), false);
        this.data.add(new StreamFrame(streamFrame.getStreamId(), streamFrame.getOffset() + ((long) streamFrame2.getLength()), streamFrame.getStreamData(), streamFrame2.getLength(), streamFrame.getLength() - streamFrame2.getLength(), streamFrame.isFinal()));
        return streamFrame2;
    }

    public boolean hasDataToRetransmit() {
        return !this.data.isEmpty();
    }
}

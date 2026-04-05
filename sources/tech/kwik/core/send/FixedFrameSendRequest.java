package tech.kwik.core.send;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: loaded from: classes5.dex */
public class FixedFrameSendRequest implements SendRequest {
    private final QuicFrame fixedFrame;
    private final Consumer lostCallback;

    public FixedFrameSendRequest(QuicFrame quicFrame, Consumer consumer) {
        this.fixedFrame = quicFrame;
        this.lostCallback = consumer;
    }

    public Class getFrameType() {
        return this.fixedFrame.getClass();
    }

    @Override // tech.kwik.core.send.SendRequest
    public int getEstimatedSize() {
        return this.fixedFrame.getFrameLength();
    }

    @Override // tech.kwik.core.send.SendRequest
    public QuicFrame getFrame(int i) {
        return this.fixedFrame;
    }

    @Override // tech.kwik.core.send.SendRequest
    public Consumer getLostCallback() {
        return this.lostCallback;
    }
}

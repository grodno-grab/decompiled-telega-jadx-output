package tech.kwik.core.send;

import java.util.function.Consumer;
import java.util.function.Function;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: loaded from: classes5.dex */
class FrameSupplierSendRequest implements SendRequest {
    private int estimatedSize;
    private Function frameSupplier;
    private Consumer lostCallback;

    public FrameSupplierSendRequest(int i, Function function, Consumer consumer) {
        this.estimatedSize = i;
        this.frameSupplier = function;
        this.lostCallback = consumer;
    }

    @Override // tech.kwik.core.send.SendRequest
    public int getEstimatedSize() {
        return this.estimatedSize;
    }

    @Override // tech.kwik.core.send.SendRequest
    public QuicFrame getFrame(int i) {
        return (QuicFrame) this.frameSupplier.apply(Integer.valueOf(i));
    }

    @Override // tech.kwik.core.send.SendRequest
    public Consumer getLostCallback() {
        return this.lostCallback;
    }
}

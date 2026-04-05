package tech.kwik.core.stream;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class StreamInputStreamImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ StreamInputStreamImpl f$0;

    public /* synthetic */ StreamInputStreamImpl$$ExternalSyntheticLambda1(StreamInputStreamImpl streamInputStreamImpl) {
        this.f$0 = streamInputStreamImpl;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.retransmitMaxData((QuicFrame) obj);
    }
}

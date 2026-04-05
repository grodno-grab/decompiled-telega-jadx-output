package tech.kwik.core.stream;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class StreamOutputStreamImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ StreamOutputStreamImpl f$0;

    public /* synthetic */ StreamOutputStreamImpl$$ExternalSyntheticLambda3(StreamOutputStreamImpl streamOutputStreamImpl) {
        this.f$0 = streamOutputStreamImpl;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.retransmitResetFrame((QuicFrame) obj);
    }
}

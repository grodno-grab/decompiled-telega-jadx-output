package tech.kwik.core.stream;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class StreamManager$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ StreamManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.retransmitMaxStreams((QuicFrame) obj);
    }
}

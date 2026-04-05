package tech.kwik.core.cid;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ConnectionIdManager$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ ConnectionIdManager f$0;

    public /* synthetic */ ConnectionIdManager$$ExternalSyntheticLambda1(ConnectionIdManager connectionIdManager) {
        this.f$0 = connectionIdManager;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.retransmitFrame((QuicFrame) obj);
    }
}

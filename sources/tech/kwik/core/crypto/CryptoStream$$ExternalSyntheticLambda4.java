package tech.kwik.core.crypto;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class CryptoStream$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ CryptoStream f$0;

    public /* synthetic */ CryptoStream$$ExternalSyntheticLambda4(CryptoStream cryptoStream) {
        this.f$0 = cryptoStream;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.retransmitCrypto((QuicFrame) obj);
    }
}

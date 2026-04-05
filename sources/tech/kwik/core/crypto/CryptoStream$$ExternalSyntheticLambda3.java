package tech.kwik.core.crypto;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class CryptoStream$$ExternalSyntheticLambda3 implements Function {
    public final /* synthetic */ CryptoStream f$0;

    public /* synthetic */ CryptoStream$$ExternalSyntheticLambda3(CryptoStream cryptoStream) {
        this.f$0 = cryptoStream;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.f$0.sendFrame(((Integer) obj).intValue());
    }
}

package tech.kwik.core.stream;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class StreamOutputStreamImpl$$ExternalSyntheticLambda4 implements Function {
    public final /* synthetic */ StreamOutputStreamImpl f$0;

    public /* synthetic */ StreamOutputStreamImpl$$ExternalSyntheticLambda4(StreamOutputStreamImpl streamOutputStreamImpl) {
        this.f$0 = streamOutputStreamImpl;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.f$0.sendBlockReason(((Integer) obj).intValue());
    }
}

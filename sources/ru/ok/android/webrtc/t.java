package ru.ok.android.webrtc;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.webrtc.SoftwareVideoDecoderFactory;
import ru.ok.android.webrtc.OKDefaultVideoDecoderFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends Lambda implements Function0 {
    public final /* synthetic */ OKDefaultVideoDecoderFactory a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(OKDefaultVideoDecoderFactory oKDefaultVideoDecoderFactory) {
        super(0);
        this.a = oKDefaultVideoDecoderFactory;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            return new SoftwareVideoDecoderFactory();
        } catch (Throwable th) {
            return new OKDefaultVideoDecoderFactory.StubVideoDecoderFactory(this.a.b, new IllegalStateException("Can't create SoftwareVideoDecoder", th));
        }
    }
}

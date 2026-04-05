package ru.ok.android.webrtc;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.webrtc.EglBase;
import org.webrtc.HardwareVideoEncoderFactory;
import ru.ok.android.webrtc.PatchedVideoEncoderFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends Lambda implements Function0 {
    public final /* synthetic */ EglBase.Context a;
    public final /* synthetic */ PatchedVideoEncoderFactory b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(EglBase.Context context, PatchedVideoEncoderFactory patchedVideoEncoderFactory) {
        super(0);
        this.a = context;
        this.b = patchedVideoEncoderFactory;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            return new HardwareVideoEncoderFactory(this.a, false, false);
        } catch (Throwable th) {
            return new PatchedVideoEncoderFactory.StubVideoEncoderFactory(this.b.a, new IllegalStateException("Can't create HardwareVideoEncoder", th));
        }
    }
}

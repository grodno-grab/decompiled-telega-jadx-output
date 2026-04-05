package ru.ok.android.webrtc;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.webrtc.SoftwareVideoEncoderFactory;
import ru.ok.android.webrtc.PatchedVideoEncoderFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends Lambda implements Function0 {
    public final /* synthetic */ PatchedVideoEncoderFactory a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(PatchedVideoEncoderFactory patchedVideoEncoderFactory) {
        super(0);
        this.a = patchedVideoEncoderFactory;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            return new SoftwareVideoEncoderFactory();
        } catch (Throwable th) {
            return new PatchedVideoEncoderFactory.StubVideoEncoderFactory(this.a.a, new IllegalStateException("Can't create SoftwareVideoEncoder", th));
        }
    }
}

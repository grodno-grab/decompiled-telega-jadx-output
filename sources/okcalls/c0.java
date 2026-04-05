package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.codecs.CodecListEstimator;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends Lambda implements Function0 {
    public static final c0 a = new c0();

    public c0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new CodecListEstimator();
    }
}

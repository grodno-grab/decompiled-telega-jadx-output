package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import ru.ok.android.webrtc.codecs.CodecListEstimator;

/* JADX INFO: loaded from: classes4.dex */
public final class g1 extends Lambda implements Function0 {
    public final /* synthetic */ CodecListEstimator a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(CodecListEstimator codecListEstimator) {
        super(0);
        this.a = codecListEstimator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(RangesKt.coerceIn(CodecListEstimator.a(this.a) - 5, 4, 10));
    }
}

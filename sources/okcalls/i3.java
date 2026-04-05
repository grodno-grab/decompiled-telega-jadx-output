package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.signaling.transport.SignalingTransport;

/* JADX INFO: loaded from: classes4.dex */
public final class i3 extends Lambda implements Function1 {
    public final /* synthetic */ SignalingTransport a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(SignalingTransport signalingTransport) {
        super(1);
        this.a = signalingTransport;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.n.sendEmptyMessageDelayed(2, this.a.g);
        return Unit.INSTANCE;
    }
}

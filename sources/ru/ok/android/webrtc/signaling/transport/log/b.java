package ru.ok.android.webrtc.signaling.transport.log;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.signaling.transport.log.LogThrottler;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends Lambda implements Function1 {
    public final /* synthetic */ SignalingLogger a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SignalingLogger signalingLogger) {
        super(1);
        this.a = signalingLogger;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogThrottler.ThrottleInfo info = (LogThrottler.ThrottleInfo) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        this.a.a("pong", info);
        return Unit.INSTANCE;
    }
}

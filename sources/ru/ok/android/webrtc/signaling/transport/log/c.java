package ru.ok.android.webrtc.signaling.transport.log;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends Lambda implements Function1 {
    public final /* synthetic */ SignalingLogger a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SignalingLogger signalingLogger) {
        super(1);
        this.a = signalingLogger;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.a(it, null);
        return Unit.INSTANCE;
    }
}

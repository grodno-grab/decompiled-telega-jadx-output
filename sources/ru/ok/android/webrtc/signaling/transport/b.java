package ru.ok.android.webrtc.signaling.transport;

import kotlin.jvm.internal.Intrinsics;
import okcalls.h3;
import ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener a;
    public final h3 b;

    public b(SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener listener, h3 peerInfo) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(peerInfo, "peerInfo");
        this.a = listener;
        this.b = peerInfo;
    }
}

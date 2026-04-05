package ru.ok.android.webrtc;

import org.webrtc.PeerConnection;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends b0 {
    public final /* synthetic */ PeerConnectionClient b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(PeerConnectionClient peerConnectionClient) {
        super(peerConnectionClient);
        this.b = peerConnectionClient;
    }

    @Override // ru.ok.android.webrtc.b0
    public final void a(PeerConnection peerConnection) {
        this.b.l();
    }
}

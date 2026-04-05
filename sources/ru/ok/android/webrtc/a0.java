package ru.ok.android.webrtc;

import org.webrtc.PeerConnection;
import ru.ok.android.webrtc.utils.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends b0 {
    public final Consumer b;

    public a0(PeerConnectionClient peerConnectionClient, Consumer consumer) {
        super(peerConnectionClient);
        this.b = consumer;
    }

    @Override // ru.ok.android.webrtc.b0
    public final void a(PeerConnection peerConnection) {
        this.b.accept(peerConnection);
    }
}

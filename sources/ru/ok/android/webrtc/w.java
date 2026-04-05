package ru.ok.android.webrtc;

import org.webrtc.PeerConnection;
import ru.ok.android.webrtc.utils.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends b0 {
    public final /* synthetic */ Consumer b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(PeerConnectionClient peerConnectionClient, Consumer consumer) {
        super(peerConnectionClient);
        this.b = consumer;
    }

    @Override // ru.ok.android.webrtc.b0
    public final void a(PeerConnection peerConnection) {
        this.b.accept(peerConnection);
    }
}

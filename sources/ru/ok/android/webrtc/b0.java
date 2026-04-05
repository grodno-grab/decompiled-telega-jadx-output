package ru.ok.android.webrtc;

import org.webrtc.PeerConnection;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b0 implements Runnable {
    public final /* synthetic */ PeerConnectionClient a;

    public b0(PeerConnectionClient peerConnectionClient) {
        this.a = peerConnectionClient;
    }

    public abstract void a(PeerConnection peerConnection);

    @Override // java.lang.Runnable
    public final void run() {
        PeerConnection peerConnectionN = this.a.n();
        if (peerConnectionN != null) {
            a(peerConnectionN);
        }
    }
}

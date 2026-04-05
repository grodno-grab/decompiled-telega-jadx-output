package okcalls;

import ru.ok.android.webrtc.signaling.transport.SignalingTransport;

/* JADX INFO: loaded from: classes4.dex */
public final class g3 implements Runnable {
    public final /* synthetic */ SignalingTransport a;

    public g3(SignalingTransport signalingTransport) {
        this.a = signalingTransport;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object socketLock = this.a.getSocketLock();
        SignalingTransport signalingTransport = this.a;
        synchronized (socketLock) {
            signalingTransport.getSignalingLogger().log("transport.DISCONNECT");
            signalingTransport.safelyCloseSocketWithCodeAndReason(1001, "dispose");
        }
    }
}

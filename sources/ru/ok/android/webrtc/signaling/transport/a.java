package ru.ok.android.webrtc.signaling.transport;

import android.os.Process;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okcalls.f3;
import ru.ok.android.webrtc.signaling.transport.SignalingTransport;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Runnable {
    public final boolean a;
    public final /* synthetic */ SignalingTransport b;

    public a(SignalingTransport signalingTransport, boolean z) {
        this.b = signalingTransport;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int threadPriority = Process.getThreadPriority(Process.myTid());
        try {
            Process.setThreadPriority(10);
            Object socketLock = this.b.getSocketLock();
            final SignalingTransport signalingTransport = this.b;
            synchronized (socketLock) {
                signalingTransport.safelyDoIfSocketExists(new f3(signalingTransport));
                signalingTransport.getSignalingLogger().logConnect(signalingTransport.q);
                signalingTransport.safelyCreateNewSocket(signalingTransport.q, new SignalingTransport.SocketListener() { // from class: ru.ok.android.webrtc.signaling.transport.SignalingTransport$Connect$run$1$2
                    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport.SocketListener
                    public void onClosed(int i, String reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        signalingTransport.a(reason);
                    }

                    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport.SocketListener
                    public void onFailure(Throwable reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        SignalingTransport.access$handleSocketFailure(signalingTransport, this.a, reason);
                    }

                    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport.SocketListener
                    public void onMessage(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        SignalingTransport.access$handleSocketMessage(signalingTransport, text);
                    }

                    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport.SocketListener
                    public void onOpen() {
                        SignalingTransport.access$handleSocketOpen(signalingTransport);
                    }
                });
                Unit unit = Unit.INSTANCE;
            }
        } catch (Throwable th) {
            try {
                SignalingTransport.access$handleSocketFailure(this.b, this.a, th);
            } finally {
                Process.setThreadPriority(threadPriority);
            }
        }
    }
}

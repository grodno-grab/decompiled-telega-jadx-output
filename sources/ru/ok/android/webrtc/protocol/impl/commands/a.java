package ru.ok.android.webrtc.protocol.impl.commands;

import ru.ok.android.webrtc.protocol.RtcTransport;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements RtcTransport.ConnectionStateListener {
    public final /* synthetic */ RtcCommandExecutorImpl a;

    public a(RtcCommandExecutorImpl rtcCommandExecutorImpl) {
        this.a = rtcCommandExecutorImpl;
    }

    public final void a(RtcTransport rtcTransport, boolean z) {
        RtcCommandExecutorImpl rtcCommandExecutorImpl = this.a;
        RtcTransport rtcTransport2 = (RtcTransport) rtcCommandExecutorImpl.b.get();
        if (rtcCommandExecutorImpl.j.get() || rtcTransport2 != rtcTransport) {
            return;
        }
        if (z) {
            rtcCommandExecutorImpl.b();
        } else {
            rtcCommandExecutorImpl.a();
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcTransport.ConnectionStateListener
    public final void onConnectionStateChanged(final RtcTransport rtcTransport, final boolean z) {
        RtcCommandExecutorImpl rtcCommandExecutorImpl = this.a;
        rtcCommandExecutorImpl.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.commands.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(rtcTransport, z);
            }
        });
    }
}

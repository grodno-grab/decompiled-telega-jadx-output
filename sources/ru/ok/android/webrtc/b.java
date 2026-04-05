package ru.ok.android.webrtc;

import ru.ok.android.webrtc.LocalMediaStreamSource;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements LocalMediaStreamSource.ScreenCaptureStateListener {
    public final /* synthetic */ Call a;

    public b(Call call) {
        this.a = call;
    }

    public final void a(boolean z) {
        try {
            Call call = this.a;
            if (call.a() && call.z0.handleMediaOptionsForSetScreenCapture(false)) {
                if (call.n0.enableScreenCapture(false, false)) {
                    call.x();
                    call.b(CallEvents.LOCAL_MEDIA_SETTINGS_CHANGED, (Object) null);
                }
                if (call.g0 == null) {
                    return;
                }
                PeerVideoSettings peerVideoSettings = (!call.isMyScreenCaptureEnabled() || call.P0) ? call.Z0 : call.Y0;
                if (peerVideoSettings == null) {
                    return;
                }
                if (call.g0.isActive()) {
                    call.g0.presetVideoSettings(peerVideoSettings);
                } else {
                    call.g0.onPeerVideoSettingsChange(peerVideoSettings);
                }
            }
        } catch (Throwable th) {
            this.a.logger.logException("OKRTCCall", "Error apply screen capture stopped state (fast=" + z + ")", th);
        }
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamSource.ScreenCaptureStateListener
    public final void onScreenCaptureStarted(boolean z) {
        this.a.logger.log("OKRTCCall", "Screen capture has started, fast=" + z);
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamSource.ScreenCaptureStateListener
    public final void onScreenCaptureStopped(final boolean z) {
        this.a.logger.log("OKRTCCall", "Screen capture has stopped, fast=" + z);
        this.a.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(z);
            }
        });
    }
}

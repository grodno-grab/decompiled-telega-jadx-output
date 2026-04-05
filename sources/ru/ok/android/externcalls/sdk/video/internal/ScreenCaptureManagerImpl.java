package ru.ok.android.externcalls.sdk.video.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;
import ru.ok.android.webrtc.Call;

/* JADX INFO: compiled from: ScreenCaptureManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ScreenCaptureManagerImpl implements ScreenCaptureManager {
    private final Call call;

    public ScreenCaptureManagerImpl(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.call = call;
    }

    @Override // ru.ok.android.externcalls.sdk.video.ScreenCaptureManager
    public boolean isScreenCaptureEnabled() {
        return this.call.isMyScreenCaptureEnabled();
    }

    @Override // ru.ok.android.externcalls.sdk.video.ScreenCaptureManager
    public void setScreenCaptureEnabled(boolean z, boolean z2) {
        Call call = this.call;
        call.setScreenCaptureEnabled(z, z2);
        if (z) {
            return;
        }
        call.setAudioCaptureEnabled(false);
    }

    @Override // ru.ok.android.externcalls.sdk.video.ScreenCaptureManager
    public void setAudioCaptureEnabled(boolean z) {
        this.call.setAudioCaptureEnabled(z);
    }
}

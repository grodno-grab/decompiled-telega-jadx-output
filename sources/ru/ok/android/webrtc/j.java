package ru.ok.android.webrtc;

import ru.ok.android.webrtc.LocalMediaStreamAdapter;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements LocalMediaStreamAdapter.OnCameraStreamListener {
    public final /* synthetic */ Call a;

    public j(Call call) {
        this.a = call;
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamAdapter.OnCameraStreamListener
    public final void onCameraStreamChanged(boolean z) {
        this.a.b(CallEvents.CAMERA_CHANGED, Boolean.valueOf(z));
    }
}

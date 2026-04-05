package ru.ok.android.webrtc;

import java.util.Iterator;
import ru.ok.android.webrtc.CameraCapturerAdapter;
import ru.ok.android.webrtc.LocalMediaStreamAdapter;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.mediarecord.VideoRecord;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements VideoRecord.EventListener {
    public final /* synthetic */ LocalMediaStreamAdapter a;

    public r(LocalMediaStreamAdapter localMediaStreamAdapter) {
        this.a = localMediaStreamAdapter;
    }

    public final void a(boolean z, boolean z2) {
        this.a.n.log("OKRTCLmsAdapter", "capture state changed, isCapturing=" + z + ", isFailedStart=" + z2);
        CameraCapturerAdapter cameraCapturerAdapter = this.a.r;
        if (cameraCapturerAdapter != null) {
            if (z) {
                Iterator it = cameraCapturerAdapter.f.iterator();
                while (it.hasNext()) {
                    ((CameraCapturerAdapter.EventListener) it.next()).onCameraCapturerStreamStarted();
                }
            } else if (z2) {
                return;
            } else {
                cameraCapturerAdapter.stop();
            }
        }
        LocalMediaStreamAdapter.OnCameraStreamListener onCameraStreamListener = this.a.x;
        if (onCameraStreamListener != null) {
            onCameraStreamListener.onCameraStreamChanged(z);
        }
        LocalMediaStreamAdapter localMediaStreamAdapter = this.a;
        Iterator it2 = localMediaStreamAdapter.c.iterator();
        while (it2.hasNext()) {
            ((LocalMediaStreamSource.EventListener) it2.next()).onLocalMediaStreamChanged(localMediaStreamAdapter);
        }
    }

    @Override // ru.ok.android.webrtc.mediarecord.VideoRecord.EventListener
    public final void onCaptureStateChanged(final boolean z, final boolean z2) {
        this.a.g.execute(new Runnable() { // from class: ru.ok.android.webrtc.r$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(z, z2);
            }
        });
    }
}

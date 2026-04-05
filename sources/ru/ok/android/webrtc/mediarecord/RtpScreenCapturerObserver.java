package ru.ok.android.webrtc.mediarecord;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.CapturerObserver;
import org.webrtc.VideoFrame;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.rotation.RotationProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class RtpScreenCapturerObserver implements CapturerObserver {
    public final RotationProvider a;
    public final LocalMediaStreamSource.ScreenCaptureStateListener b;
    public CapturerObserver c;

    public RtpScreenCapturerObserver(RotationProvider rotationProvider, LocalMediaStreamSource.ScreenCaptureStateListener screenCaptureListener) {
        Intrinsics.checkNotNullParameter(rotationProvider, "rotationProvider");
        Intrinsics.checkNotNullParameter(screenCaptureListener, "screenCaptureListener");
        this.a = rotationProvider;
        this.b = screenCaptureListener;
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStarted(boolean z) {
        if (z) {
            this.b.onScreenCaptureStarted(true);
        }
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStopped() {
        this.b.onScreenCaptureStopped(true);
    }

    @Override // org.webrtc.CapturerObserver
    public void onFrameCaptured(VideoFrame videoFrame) {
        if (videoFrame != null) {
            float fCurrentRotation = this.a.currentRotation();
            if (fCurrentRotation != 0.0f) {
                float f = 360;
                videoFrame = new VideoFrame(videoFrame.getBuffer(), (int) (f - ((videoFrame.getRotation() + fCurrentRotation) % f)), videoFrame.getTimestampNs());
            }
        } else {
            videoFrame = null;
        }
        CapturerObserver capturerObserver = this.c;
        if (capturerObserver != null) {
            capturerObserver.onFrameCaptured(videoFrame);
        }
    }

    public final void setCapturerObserver(CapturerObserver capturerObserver) {
        Intrinsics.checkNotNullParameter(capturerObserver, "capturerObserver");
        this.c = capturerObserver;
    }
}

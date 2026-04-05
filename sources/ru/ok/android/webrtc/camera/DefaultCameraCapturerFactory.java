package ru.ok.android.webrtc.camera;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.CameraVideoCapturer;
import ru.ok.android.webrtc.CapturedFrameInterceptor;
import ru.ok.android.webrtc.OKCameraCapturer;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.camera.CameraStatCollector;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultCameraCapturerFactory implements OKCameraCapturer.Factory {
    public final RTCLog b;

    public DefaultCameraCapturerFactory(CapturedFrameInterceptor capturedFrameInterceptor, RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.b = log;
    }

    @Override // ru.ok.android.webrtc.OKCameraCapturer.Factory
    public OKCameraCapturer create(CameraVideoCapturer original) {
        Intrinsics.checkNotNullParameter(original, "original");
        return new OKCameraCapturer(new PatchedVideoCapturer(original, null, new CameraStatCollector(this.b), this.b));
    }
}

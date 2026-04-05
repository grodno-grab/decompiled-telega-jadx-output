package ru.ok.android.webrtc;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.CameraVideoCapturer;

/* JADX INFO: loaded from: classes5.dex */
public class OKCameraCapturer {
    public final CameraVideoCapturer instance;

    public interface Factory {
        OKCameraCapturer create(CameraVideoCapturer cameraVideoCapturer);
    }

    public OKCameraCapturer(CameraVideoCapturer instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
    }
}

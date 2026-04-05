package ru.ok.android.webrtc;

import android.content.Intent;
import java.util.concurrent.Executor;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;

/* JADX INFO: loaded from: classes5.dex */
public interface VideoCaptureFactory {
    CameraCapturerAdapter createCameraCapturer(CameraParams cameraParams);

    ScreenCapturerAdapter createScreenCapturer(Intent intent, Executor executor);
}

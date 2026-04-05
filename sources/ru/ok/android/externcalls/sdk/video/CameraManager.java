package ru.ok.android.externcalls.sdk.video;

import ru.ok.android.webrtc.enumerator.camera.CameraParams;

/* JADX INFO: compiled from: CameraManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface CameraManager {
    boolean isCameraEnabled();

    boolean isCapturingFromFrontCamera();

    void setCameraEnabled(boolean z);

    void switchCamera(CameraParams cameraParams);
}

package ru.ok.android.externcalls.sdk.video.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;

/* JADX INFO: compiled from: CameraManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CameraManagerImpl implements CameraManager {
    private final Call call;
    private final Function0 isInited;
    private final Function0 isPrepared;

    public CameraManagerImpl(Call call, Function0 isInited, Function0 isPrepared) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(isInited, "isInited");
        Intrinsics.checkNotNullParameter(isPrepared, "isPrepared");
        this.call = call;
        this.isInited = isInited;
        this.isPrepared = isPrepared;
    }

    @Override // ru.ok.android.externcalls.sdk.video.CameraManager
    public boolean isCapturingFromFrontCamera() {
        return this.call.getVideoCaptureState() == 1;
    }

    @Override // ru.ok.android.externcalls.sdk.video.CameraManager
    public boolean isCameraEnabled() {
        return this.call.isVideoEnabled();
    }

    @Override // ru.ok.android.externcalls.sdk.video.CameraManager
    public void setCameraEnabled(boolean z) {
        if (((Boolean) this.isPrepared.invoke()).booleanValue()) {
            this.call.setVideoEnabled(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.video.CameraManager
    public void switchCamera(CameraParams cameraParams) {
        this.call.switchCamera(cameraParams);
    }
}

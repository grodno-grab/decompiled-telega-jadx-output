package ru.ok.android.webrtc.enumerator.base;

import java.util.List;
import org.webrtc.CameraEnumerator;
import ru.ok.android.webrtc.enumerator.camera.CameraInfo;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;

/* JADX INFO: loaded from: classes5.dex */
public interface CameraEnumeratorHandler extends CameraEnumerator {
    List getCameraInfoList();

    CameraInfo getFirstCamera(CameraParams.Facing facing);
}

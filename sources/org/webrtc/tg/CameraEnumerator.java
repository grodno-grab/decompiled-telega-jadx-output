package org.webrtc.tg;

import java.util.List;
import org.webrtc.tg.CameraEnumerationAndroid;
import org.webrtc.tg.CameraVideoCapturer;

/* JADX INFO: loaded from: classes5.dex */
public interface CameraEnumerator {
    CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler);

    String[] getDeviceNames();

    List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String str);

    boolean isBackFacing(String str);

    boolean isFrontFacing(String str);
}

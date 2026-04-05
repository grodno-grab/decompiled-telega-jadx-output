package ru.ok.android.webrtc.camera;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.Size;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class CaptureFormatHelper implements CameraVideoCapturer.CaptureFormatHelper {
    public final RTCLog a;

    public CaptureFormatHelper(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = log;
    }

    @Override // org.webrtc.CameraVideoCapturer.CaptureFormatHelper
    public CameraEnumerationAndroid.CaptureFormat.FramerateRange getClosestSupportedFramerateRange(List framerateRanges, int i) {
        Intrinsics.checkNotNullParameter(framerateRanges, "framerateRanges");
        CameraEnumerationAndroid.CaptureFormat.FramerateRange closestSupportedFramerateRange = super.getClosestSupportedFramerateRange(framerateRanges, i);
        this.a.log("CaptureFormatHelper", "available fps ranges are " + CollectionsKt.joinToString$default(framerateRanges, ", ", null, null, 0, null, null, 62, null));
        this.a.log("CaptureFormatHelper", "closest frame rate range for requested " + i + " is " + closestSupportedFramerateRange);
        Intrinsics.checkNotNullExpressionValue(closestSupportedFramerateRange, "apply(...)");
        return closestSupportedFramerateRange;
    }

    @Override // org.webrtc.CameraVideoCapturer.CaptureFormatHelper
    public Size getClosestSupportedSize(List sizes, int i, int i2) {
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Size closestSupportedSize = super.getClosestSupportedSize(sizes, i, i2);
        this.a.log("CaptureFormatHelper", "available frame sizes are " + CollectionsKt.joinToString$default(sizes, ", ", null, null, 0, null, null, 62, null));
        this.a.log("CaptureFormatHelper", "closest frame size range for requested " + i + "x" + i2 + " is " + closestSupportedSize);
        Intrinsics.checkNotNullExpressionValue(closestSupportedSize, "apply(...)");
        return closestSupportedSize;
    }
}

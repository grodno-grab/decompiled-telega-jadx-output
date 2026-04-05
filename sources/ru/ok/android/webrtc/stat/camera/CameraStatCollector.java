package ru.ok.android.webrtc.stat.camera;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.Size;
import org.webrtc.VideoFrame;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.TimedEvent;

/* JADX INFO: loaded from: classes5.dex */
public final class CameraStatCollector {
    public final RTCLog a;
    public final TimedEvent b;
    public volatile Size c;
    public long d;

    public CameraStatCollector(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = log;
        this.b = new TimedEvent(0.3d);
        this.c = new Size(0, 0);
        this.d = SystemClock.elapsedRealtime();
    }

    public final void onCameraFrame$webrtc_android_sdk_release(VideoFrame videoFrame) {
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        this.b.fire();
        this.c = new Size(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
        if (SystemClock.elapsedRealtime() - this.d < 10000) {
            return;
        }
        this.a.log("CameraStatCollector", toString());
        this.d = SystemClock.elapsedRealtime();
    }

    public String toString() {
        return "fps estimation: " + this.b.perSecond() + ", frame size: " + this.c;
    }
}

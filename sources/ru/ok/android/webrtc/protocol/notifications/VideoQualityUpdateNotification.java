package ru.ok.android.webrtc.protocol.notifications;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.protocol.RtcNotification;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoQualityUpdateNotification implements RtcNotification {
    public final VideoQualityUpdate a;

    public VideoQualityUpdateNotification(VideoQualityUpdate videoQuality) {
        Intrinsics.checkNotNullParameter(videoQuality, "videoQuality");
        this.a = videoQuality;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoQualityUpdateNotification) && Intrinsics.areEqual(this.a, ((VideoQualityUpdateNotification) obj).a);
    }

    public final VideoQualityUpdate getVideoQuality() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "VideoQualityUpdateNotification(videoQuality=" + this.a + ")";
    }
}

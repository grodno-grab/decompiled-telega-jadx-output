package ru.ok.android.webrtc.video.qualityupdate;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoQualityUpdates {
    public final Map a;

    public final VideoQualityUpdate getCameraQuality() {
        return (VideoQualityUpdate) this.a.get(0);
    }

    public final VideoQualityUpdate getScreenShareQuality() {
        return (VideoQualityUpdate) this.a.get(1);
    }

    public final VideoQualityUpdate getVideoQualityBySource(int i) {
        return (VideoQualityUpdate) this.a.get(Integer.valueOf(i));
    }

    public final void updateVideoQuality(VideoQualityUpdate videoQuality) {
        Intrinsics.checkNotNullParameter(videoQuality, "videoQuality");
        this.a.put(Integer.valueOf(videoQuality.getSource()), videoQuality);
    }

    public VideoQualityUpdates(Map sourceToQuality) {
        Intrinsics.checkNotNullParameter(sourceToQuality, "sourceToQuality");
        this.a = sourceToQuality;
    }

    public /* synthetic */ VideoQualityUpdates(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : map);
    }
}

package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;

/* JADX INFO: loaded from: classes5.dex */
public interface CallVideoQualityUpdateListener {

    public static final class VideoQualityUpdateParams {
        public final VideoQualityUpdate a;

        public VideoQualityUpdateParams(VideoQualityUpdate data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.a = data;
        }

        public final VideoQualityUpdate getData() {
            return this.a;
        }
    }

    void onVideoQualityUpdate(VideoQualityUpdateParams videoQualityUpdateParams);
}

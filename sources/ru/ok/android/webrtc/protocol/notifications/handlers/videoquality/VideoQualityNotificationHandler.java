package ru.ok.android.webrtc.protocol.notifications.handlers.videoquality;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener;
import ru.ok.android.webrtc.listeners.proxy.VideoQualityListenerProxy;
import ru.ok.android.webrtc.protocol.RtcNotification;
import ru.ok.android.webrtc.protocol.notifications.VideoQualityUpdateNotification;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoQualityNotificationHandler {
    public final VideoQualityListenerProxy a;

    public VideoQualityNotificationHandler(VideoQualityListenerProxy videoQualityListenerProxy) {
        Intrinsics.checkNotNullParameter(videoQualityListenerProxy, "videoQualityListenerProxy");
        this.a = videoQualityListenerProxy;
    }

    public final void onVideoQualityUpdate(RtcNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (notification instanceof VideoQualityUpdateNotification) {
            this.a.onVideoQualityUpdate(new CallVideoQualityUpdateListener.VideoQualityUpdateParams(((VideoQualityUpdateNotification) notification).getVideoQuality()));
        }
    }
}

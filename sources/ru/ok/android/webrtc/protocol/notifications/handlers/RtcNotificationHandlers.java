package ru.ok.android.webrtc.protocol.notifications.handlers;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.protocol.notifications.handlers.videoquality.VideoQualityNotificationHandler;

/* JADX INFO: loaded from: classes5.dex */
public final class RtcNotificationHandlers {
    public final VideoQualityNotificationHandler a;

    public RtcNotificationHandlers(CallListenersProxy listenersProxy, RTCLog rtcLog) {
        Intrinsics.checkNotNullParameter(listenersProxy, "listenersProxy");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        this.a = new VideoQualityNotificationHandler(listenersProxy.getVideoQualityListenerProxy());
    }

    public final VideoQualityNotificationHandler getVideoQualityUpdateHandler() {
        return this.a;
    }
}

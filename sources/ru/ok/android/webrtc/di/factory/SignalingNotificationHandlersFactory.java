package ru.ok.android.webrtc.di.factory;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.signaling.notification.SignalingNotificationHandlers;
import ru.ok.android.webrtc.signaling.parser.SignalingParsers;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingNotificationHandlersFactory {
    public final CallParticipants a;
    public final SignalingParsers b;
    public final CallListenersProxy c;
    public final RTCLog d;
    public final CallParams e;

    public SignalingNotificationHandlersFactory(CallParticipants callParticipants, SignalingParsers signalingParsers, CallListenersProxy listenersProxy, RTCLog rtcLog, CallParams params) {
        Intrinsics.checkNotNullParameter(callParticipants, "callParticipants");
        Intrinsics.checkNotNullParameter(signalingParsers, "signalingParsers");
        Intrinsics.checkNotNullParameter(listenersProxy, "listenersProxy");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = callParticipants;
        this.b = signalingParsers;
        this.c = listenersProxy;
        this.d = rtcLog;
        this.e = params;
    }

    public final SignalingNotificationHandlers create(CallSessionRoomsManager callSessionRoomsManager, Function2 eventSender) {
        Intrinsics.checkNotNullParameter(callSessionRoomsManager, "callSessionRoomsManager");
        Intrinsics.checkNotNullParameter(eventSender, "eventSender");
        return new SignalingNotificationHandlers(callSessionRoomsManager, this.a, this.b, eventSender, this.c, this.d, this.e);
    }
}

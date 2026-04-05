package ru.ok.android.webrtc.signaling.notification;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.listeners.proxy.RateCallListenerProxy;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.signaling.chat.ChatHandler;
import ru.ok.android.webrtc.signaling.contactcall.ContactCallNotificationHandler;
import ru.ok.android.webrtc.signaling.feature.CallFeatureNotificationHandler;
import ru.ok.android.webrtc.signaling.feedback.FeedbackNotificationHandler;
import ru.ok.android.webrtc.signaling.movie.MovieShareNotificationHandler;
import ru.ok.android.webrtc.signaling.parser.SignalingParsers;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomNotificationHandler;
import ru.ok.android.webrtc.signaling.urlsharing.UrlSharingHandler;
import ru.ok.android.webrtc.signaling.waitingroom.WaitingRoomNotificationHandler;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingNotificationHandlers {
    public final MovieShareNotificationHandler a;
    public final CallFeatureNotificationHandler b;
    public final SessionRoomNotificationHandler c;
    public final FeedbackNotificationHandler d;
    public final WaitingRoomNotificationHandler e;
    public final RateCallListenerProxy f;
    public final ContactCallNotificationHandler g;
    public final UrlSharingHandler h;
    public final ChatHandler i;

    public SignalingNotificationHandlers(CallSessionRoomsManager callSessionRoomsManager, CallParticipants callParticipants, SignalingParsers signalingParsers, Function2 eventSender, CallListenersProxy listenersProxy, RTCLog rtcLog, CallParams params) {
        Intrinsics.checkNotNullParameter(callSessionRoomsManager, "callSessionRoomsManager");
        Intrinsics.checkNotNullParameter(callParticipants, "callParticipants");
        Intrinsics.checkNotNullParameter(signalingParsers, "signalingParsers");
        Intrinsics.checkNotNullParameter(eventSender, "eventSender");
        Intrinsics.checkNotNullParameter(listenersProxy, "listenersProxy");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = new MovieShareNotificationHandler(callParticipants, signalingParsers.movieSharesInfoParser, eventSender);
        this.b = new CallFeatureNotificationHandler(eventSender, rtcLog, signalingParsers.featureParser, signalingParsers.rolesParser);
        this.c = new SessionRoomNotificationHandler(rtcLog, signalingParsers.sessionRoomUpdateParser, signalingParsers.sessionRoomParticipantsUpdateParser, signalingParsers.sessionRoomsParser, callSessionRoomsManager, params.isSessionRoomsFeatureEnabled());
        this.d = new FeedbackNotificationHandler(rtcLog, signalingParsers.feedbackParser, signalingParsers.sessionRoomCommonParser, listenersProxy.getFeedbackListenerProxy());
        this.e = new WaitingRoomNotificationHandler(signalingParsers.waitingRoomParser, listenersProxy.getWaitingRoomListenerProxy());
        this.f = listenersProxy.getRateCallListenersProxy();
        this.g = new ContactCallNotificationHandler(callParticipants, signalingParsers.contactCallParser, listenersProxy.getContactCallListenerProxy());
        this.h = new UrlSharingHandler(listenersProxy.getUrlSharingListenerProxy(), signalingParsers.urlSharingParser);
        this.i = new ChatHandler(listenersProxy.getChatListenerProxy(), signalingParsers.chatParser);
    }

    public final CallFeatureNotificationHandler getCallFeatureNotificationHandler() {
        return this.b;
    }

    public final ChatHandler getChatHandler() {
        return this.i;
    }

    public final ContactCallNotificationHandler getContactCallNotificationHandler() {
        return this.g;
    }

    public final FeedbackNotificationHandler getFeedbackNotificationHandler() {
        return this.d;
    }

    public final MovieShareNotificationHandler getMovieShareNotificationHandler() {
        return this.a;
    }

    public final RateCallListenerProxy getRateCallHandler() {
        return this.f;
    }

    public final SessionRoomNotificationHandler getSessionRoomNotificationHandler() {
        return this.c;
    }

    public final UrlSharingHandler getUrlSharingHandler() {
        return this.h;
    }

    public final WaitingRoomNotificationHandler getWaitingRoomNotificationHandler() {
        return this.e;
    }
}

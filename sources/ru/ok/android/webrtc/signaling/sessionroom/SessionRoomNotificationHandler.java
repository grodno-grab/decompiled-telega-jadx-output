package ru.ok.android.webrtc.signaling.sessionroom;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomParticipantsUpdate;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomUpdatedEvent;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomsUpdatedEvent;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRooms;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomNotificationHandler {
    public final SessionRoomUpdateParser a;
    public final SessionRoomParticipantsUpdateParser b;
    public final SessionRoomsParser c;
    public final CallSessionRoomsManager d;
    public final boolean e;

    public SessionRoomNotificationHandler(RTCLog logger, SessionRoomUpdateParser sessionRoomUpdateParser, SessionRoomParticipantsUpdateParser sessionRoomParticipantsUpdateParser, SessionRoomsParser sessionRoomsParser, CallSessionRoomsManager callSessionRoomsManager, boolean z) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sessionRoomUpdateParser, "sessionRoomUpdateParser");
        Intrinsics.checkNotNullParameter(sessionRoomParticipantsUpdateParser, "sessionRoomParticipantsUpdateParser");
        Intrinsics.checkNotNullParameter(sessionRoomsParser, "sessionRoomsParser");
        Intrinsics.checkNotNullParameter(callSessionRoomsManager, "callSessionRoomsManager");
        this.a = sessionRoomUpdateParser;
        this.b = sessionRoomParticipantsUpdateParser;
        this.c = sessionRoomsParser;
        this.d = callSessionRoomsManager;
        this.e = z;
    }

    public final void onConnectionRooms(JSONObject roomsObject) {
        SignalingSessionRooms signalingSessionRooms;
        Intrinsics.checkNotNullParameter(roomsObject, "roomsObject");
        if (this.e && (signalingSessionRooms = this.c.parse(roomsObject)) != null) {
            this.d.onRoomsState(signalingSessionRooms);
        }
    }

    public final void onRoomParticipantsUpdated(JSONObject notification) {
        SessionRoomParticipantsUpdate sessionRoomParticipantsUpdate;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (this.e && (sessionRoomParticipantsUpdate = this.b.parse(notification)) != null) {
            this.d.onRoomsParticipantsUpdated(sessionRoomParticipantsUpdate);
        }
    }

    public final void onRoomUpdated(JSONObject notification) {
        SessionRoomUpdatedEvent roomUpdate;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (this.e && (roomUpdate = this.a.parseRoomUpdate(notification)) != null) {
            this.d.onRoomUpdated(roomUpdate);
        }
    }

    public final void onRoomsUpdated(JSONObject notification) {
        SessionRoomsUpdatedEvent roomsUpdate;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (this.e && (roomsUpdate = this.a.parseRoomsUpdate(notification)) != null) {
            this.d.onRoomsUpdated(roomsUpdate);
        }
    }
}

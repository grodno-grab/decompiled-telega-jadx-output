package ru.ok.android.webrtc.signaling.sessionroom;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomCommonParser {
    public SessionRoomCommonParser(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
    }

    public final SessionRoomId parseRoomIdUnsafe(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return json.has("roomId") ? new SessionRoomId.Room(json.getInt("roomId")) : SessionRoomId.MainCall.INSTANCE;
    }
}

package ru.ok.android.webrtc.signaling.sessionroom;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRoom;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRooms;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomsParser {
    public final RTCLog a;
    public final SessionRoomCommonParser b;
    public final SessionRoomUpdateParser c;

    public SessionRoomsParser(RTCLog logger, SessionRoomCommonParser sessionRoomCommonParser, SessionRoomUpdateParser sessionRoomUpdateParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        Intrinsics.checkNotNullParameter(sessionRoomUpdateParser, "sessionRoomUpdateParser");
        this.a = logger;
        this.b = sessionRoomCommonParser;
        this.c = sessionRoomUpdateParser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    public final SignalingSessionRooms parse(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            ?? arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("rooms");
            if (jSONArrayOptJSONArray == null) {
                arrayList = CollectionsKt.emptyList();
            } else {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    SignalingSessionRoom roomUpdateUnsafe = jSONObjectOptJSONObject != null ? this.c.parseRoomUpdateUnsafe(jSONObjectOptJSONObject) : null;
                    if (roomUpdateUnsafe != null) {
                        arrayList.add(roomUpdateUnsafe);
                    }
                }
            }
            return new SignalingSessionRooms(this.b.parseRoomIdUnsafe(jsonObject), arrayList);
        } catch (JSONException e) {
            this.a.logException("SessionRoomsParser", "Can't parse rooms state", e);
            return null;
        }
    }
}

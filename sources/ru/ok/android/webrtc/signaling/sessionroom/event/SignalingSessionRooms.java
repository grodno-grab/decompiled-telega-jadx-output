package ru.ok.android.webrtc.signaling.sessionroom.event;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingSessionRooms {
    public final SessionRoomId a;
    public final List b;

    public SignalingSessionRooms(SessionRoomId roomId, List rooms) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.a = roomId;
        this.b = rooms;
    }

    public final SessionRoomId getRoomId() {
        return this.a;
    }

    public final List getRooms() {
        return this.b;
    }
}

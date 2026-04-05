package ru.ok.android.externcalls.sdk.sessionroom;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoom;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: SessionRoomsManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomsManager$SessionRoomInfo {
    private final SessionRoom room;
    private final SessionRoomId roomId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionRoomsManager$SessionRoomInfo)) {
            return false;
        }
        SessionRoomsManager$SessionRoomInfo sessionRoomsManager$SessionRoomInfo = (SessionRoomsManager$SessionRoomInfo) obj;
        return Intrinsics.areEqual(this.roomId, sessionRoomsManager$SessionRoomInfo.roomId) && Intrinsics.areEqual(this.room, sessionRoomsManager$SessionRoomInfo.room);
    }

    public int hashCode() {
        int iHashCode = this.roomId.hashCode() * 31;
        SessionRoom sessionRoom = this.room;
        return iHashCode + (sessionRoom == null ? 0 : sessionRoom.hashCode());
    }

    public String toString() {
        return "SessionRoomInfo(roomId=" + this.roomId + ", room=" + this.room + ")";
    }

    public SessionRoomsManager$SessionRoomInfo(SessionRoomId roomId, SessionRoom sessionRoom) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.roomId = roomId;
        this.room = sessionRoom;
    }

    public final SessionRoomId getRoomId() {
        return this.roomId;
    }

    public final SessionRoom getRoom() {
        return this.room;
    }
}

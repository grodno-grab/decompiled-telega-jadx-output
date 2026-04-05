package ru.ok.android.webrtc.signaling.urlsharing;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class RoomSignalingUrlSharingInfo {
    public final CallParticipant.ParticipantId a;
    public final String b;
    public final SessionRoomId c;

    public RoomSignalingUrlSharingInfo(CallParticipant.ParticipantId initiator, String str, SessionRoomId roomId) {
        Intrinsics.checkNotNullParameter(initiator, "initiator");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = initiator;
        this.b = str;
        this.c = roomId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomSignalingUrlSharingInfo)) {
            return false;
        }
        RoomSignalingUrlSharingInfo roomSignalingUrlSharingInfo = (RoomSignalingUrlSharingInfo) obj;
        return Intrinsics.areEqual(this.a, roomSignalingUrlSharingInfo.a) && Intrinsics.areEqual(this.b, roomSignalingUrlSharingInfo.b) && Intrinsics.areEqual(this.c, roomSignalingUrlSharingInfo.c);
    }

    public final CallParticipant.ParticipantId getInitiator() {
        return this.a;
    }

    public final SessionRoomId getRoomId() {
        return this.c;
    }

    public final String getUrl() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        return "RoomSignalingUrlSharingInfo(initiator=" + this.a + ", url=" + this.b + ", roomId=" + this.c + ")";
    }
}

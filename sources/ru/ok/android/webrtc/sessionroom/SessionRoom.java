package ru.ok.android.webrtc.sessionroom;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okcalls.n;
import okcalls.x0;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoom {
    public final SessionRoomId.Room a;
    public final String b;
    public final boolean c;
    public final int d;
    public final List e;
    public final CallParticipant.ParticipantId f;
    public final Long g;

    public SessionRoom(SessionRoomId.Room id, String name, boolean z, int i, List list, CallParticipant.ParticipantId participantId, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = id;
        this.b = name;
        this.c = z;
        this.d = i;
        this.e = list;
        this.f = participantId;
        this.g = l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionRoom)) {
            return false;
        }
        SessionRoom sessionRoom = (SessionRoom) obj;
        return Intrinsics.areEqual(this.a, sessionRoom.a) && Intrinsics.areEqual(this.b, sessionRoom.b) && this.c == sessionRoom.c && this.d == sessionRoom.d && Intrinsics.areEqual(this.e, sessionRoom.e) && Intrinsics.areEqual(this.f, sessionRoom.f) && Intrinsics.areEqual(this.g, sessionRoom.g);
    }

    public final SessionRoomId.Room getId() {
        return this.a;
    }

    public final CallParticipant.ParticipantId getPinnedParticipantId() {
        return this.f;
    }

    public int hashCode() {
        int iA = x0.a(this.d, n.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31);
        List list = this.e;
        int iHashCode = (iA + (list == null ? 0 : list.hashCode())) * 31;
        CallParticipant.ParticipantId participantId = this.f;
        int iHashCode2 = (iHashCode + (participantId == null ? 0 : participantId.hashCode())) * 31;
        Long l = this.g;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "SessionRoom(id=" + this.a + ", name=" + this.b + ", isActive=" + this.c + ", participantCount=" + this.d + ", participantIds=" + this.e + ", pinnedParticipantId=" + this.f + ", timeoutMs=" + this.g + ")";
    }
}

package ru.ok.android.webrtc.sessionroom;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okcalls.n;
import okcalls.x0;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class CallSessionRoom {
    public final SessionRoomId.Room a;
    public final String b;
    public final boolean c;
    public final List d;
    public final int e;
    public final CallParticipant.ParticipantId f;
    public final Long g;

    public CallSessionRoom(SessionRoomId.Room id, String name, boolean z, List list, int i, CallParticipant.ParticipantId participantId, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = id;
        this.b = name;
        this.c = z;
        this.d = list;
        this.e = i;
        this.f = participantId;
        this.g = l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallSessionRoom)) {
            return false;
        }
        CallSessionRoom callSessionRoom = (CallSessionRoom) obj;
        return Intrinsics.areEqual(this.a, callSessionRoom.a) && Intrinsics.areEqual(this.b, callSessionRoom.b) && this.c == callSessionRoom.c && Intrinsics.areEqual(this.d, callSessionRoom.d) && this.e == callSessionRoom.e && Intrinsics.areEqual(this.f, callSessionRoom.f) && Intrinsics.areEqual(this.g, callSessionRoom.g);
    }

    public final SessionRoomId.Room getId() {
        return this.a;
    }

    public final String getName() {
        return this.b;
    }

    public final int getParticipantCount() {
        return this.e;
    }

    public final List getParticipantIds() {
        return this.d;
    }

    public final CallParticipant.ParticipantId getPinnedParticipantId() {
        return this.f;
    }

    public final Long getTimeoutMs() {
        return this.g;
    }

    public int hashCode() {
        int iA = n.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        List list = this.d;
        int iA2 = x0.a(this.e, (iA + (list == null ? 0 : list.hashCode())) * 31, 31);
        CallParticipant.ParticipantId participantId = this.f;
        int iHashCode = (iA2 + (participantId == null ? 0 : participantId.hashCode())) * 31;
        Long l = this.g;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final boolean isActive() {
        return this.c;
    }

    public String toString() {
        return "CallSessionRoom(id=" + this.a + ", name=" + this.b + ", isActive=" + this.c + ", participantIds=" + this.d + ", participantCount=" + this.e + ", pinnedParticipantId=" + this.f + ", timeoutMs=" + this.g + ")";
    }
}

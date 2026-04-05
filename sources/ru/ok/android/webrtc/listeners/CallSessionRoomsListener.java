package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoom;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public interface CallSessionRoomsListener {

    public static final class ActiveRoomChangedParams {
        public final SessionRoomId a;
        public SessionRoom b;

        public ActiveRoomChangedParams(SessionRoomId roomId, SessionRoom sessionRoom) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            this.a = roomId;
            this.b = sessionRoom;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveRoomChangedParams)) {
                return false;
            }
            ActiveRoomChangedParams activeRoomChangedParams = (ActiveRoomChangedParams) obj;
            return Intrinsics.areEqual(this.a, activeRoomChangedParams.a) && Intrinsics.areEqual(this.b, activeRoomChangedParams.b);
        }

        public final SessionRoom getRoom() {
            return this.b;
        }

        public final SessionRoomId getRoomId() {
            return this.a;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            SessionRoom sessionRoom = this.b;
            return iHashCode + (sessionRoom == null ? 0 : sessionRoom.hashCode());
        }

        public String toString() {
            return "ActiveRoomChangedParams(roomId=" + this.a + ", room=" + this.b + ")";
        }
    }

    public static final class InvitedParams {
        public final CallParticipant a;
        public final SessionRoomId b;
        public SessionRoom c;

        public InvitedParams(CallParticipant me2, SessionRoomId roomId, SessionRoom sessionRoom) {
            Intrinsics.checkNotNullParameter(me2, "me");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            this.a = me2;
            this.b = roomId;
            this.c = sessionRoom;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InvitedParams)) {
                return false;
            }
            InvitedParams invitedParams = (InvitedParams) obj;
            return Intrinsics.areEqual(this.a, invitedParams.a) && Intrinsics.areEqual(this.b, invitedParams.b) && Intrinsics.areEqual(this.c, invitedParams.c);
        }

        public final SessionRoom getRoom() {
            return this.c;
        }

        public final SessionRoomId getRoomId() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
            SessionRoom sessionRoom = this.c;
            return iHashCode + (sessionRoom == null ? 0 : sessionRoom.hashCode());
        }

        public String toString() {
            return "InvitedParams(me=" + this.a + ", roomId=" + this.b + ", room=" + this.c + ")";
        }
    }

    public static final class RemovedParams {
        public final SessionRoomId a;

        public RemovedParams(SessionRoomId roomId) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            this.a = roomId;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemovedParams) && Intrinsics.areEqual(this.a, ((RemovedParams) obj).a);
        }

        public final SessionRoomId getRoomId() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "RemovedParams(roomId=" + this.a + ")";
        }
    }

    public static final class UpdatedParams {
        public final SessionRoomId a;
        public SessionRoom b;

        public UpdatedParams(SessionRoomId roomId, SessionRoom room) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(room, "room");
            this.a = roomId;
            this.b = room;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdatedParams)) {
                return false;
            }
            UpdatedParams updatedParams = (UpdatedParams) obj;
            return Intrinsics.areEqual(this.a, updatedParams.a) && Intrinsics.areEqual(this.b, updatedParams.b);
        }

        public final SessionRoom getRoom() {
            return this.b;
        }

        public final SessionRoomId getRoomId() {
            return this.a;
        }

        public int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        public String toString() {
            return "UpdatedParams(roomId=" + this.a + ", room=" + this.b + ")";
        }
    }

    void onCurrentParticipantActiveRoomChanged(ActiveRoomChangedParams activeRoomChangedParams);

    default void onCurrentParticipantInvitedToRoom(InvitedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    default void onRoomRemoved(RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    default void onRoomUpdated(UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }
}

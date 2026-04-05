package ru.ok.android.webrtc.listeners;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public interface CallParticipantsListener {

    public static final class AddedParams {
        public final SessionRoomId a;
        public final List b;

        public AddedParams(SessionRoomId roomId, List addedParticipants) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(addedParticipants, "addedParticipants");
            this.a = roomId;
            this.b = addedParticipants;
        }

        public final List getAddedParticipants() {
            return this.b;
        }

        public final SessionRoomId getRoomId() {
            return this.a;
        }
    }

    public static final class ChangedParams {
        public final SessionRoomId a;
        public final List b;

        public ChangedParams(SessionRoomId roomId, List changedParticipants) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(changedParticipants, "changedParticipants");
            this.a = roomId;
            this.b = changedParticipants;
        }

        public final List getChangedParticipants() {
            return this.b;
        }
    }

    public static final class DeAnonParams {
        public final SessionRoomId a;
        public final List b;

        public DeAnonParams(SessionRoomId roomId, List changedParticipants) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(changedParticipants, "changedParticipants");
            this.a = roomId;
            this.b = changedParticipants;
        }

        public final List getChangedParticipants() {
            return this.b;
        }
    }

    public static final class RemovedParams {
        public final SessionRoomId a;
        public final List b;

        public RemovedParams(SessionRoomId roomId, List removedParticipants) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(removedParticipants, "removedParticipants");
            this.a = roomId;
            this.b = removedParticipants;
        }

        public final List getRemovedParticipants() {
            return this.b;
        }
    }

    void onCallParticipantsAdded(AddedParams addedParams);

    void onCallParticipantsChanged(ChangedParams changedParams);

    void onCallParticipantsDeAnonimized(DeAnonParams deAnonParams);

    void onCallParticipantsRemoved(RemovedParams removedParams);
}

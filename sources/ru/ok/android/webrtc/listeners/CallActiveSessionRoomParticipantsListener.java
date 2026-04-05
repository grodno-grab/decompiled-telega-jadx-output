package ru.ok.android.webrtc.listeners;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoom;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public interface CallActiveSessionRoomParticipantsListener {

    public static final class AddedParams {
        public final Collection a;
        public final Collection b;
        public final CallParticipant c;

        public AddedParams(Collection addedParticipants, Collection allParticipants, CallParticipant me2) {
            Intrinsics.checkNotNullParameter(addedParticipants, "addedParticipants");
            Intrinsics.checkNotNullParameter(allParticipants, "allParticipants");
            Intrinsics.checkNotNullParameter(me2, "me");
            this.a = addedParticipants;
            this.b = allParticipants;
            this.c = me2;
        }

        public final Collection getAddedParticipants() {
            return this.a;
        }
    }

    public static final class ChangedParams {
        public final Collection a;
        public final Collection b;
        public final CallParticipant c;

        public ChangedParams(Collection changedParticipants, Collection allParticipants, CallParticipant me2) {
            Intrinsics.checkNotNullParameter(changedParticipants, "changedParticipants");
            Intrinsics.checkNotNullParameter(allParticipants, "allParticipants");
            Intrinsics.checkNotNullParameter(me2, "me");
            this.a = changedParticipants;
            this.b = allParticipants;
            this.c = me2;
        }

        public final Collection getChangedParticipants() {
            return this.a;
        }
    }

    public static final class DeAnonParams {
        public final Collection a;
        public final Collection b;
        public final CallParticipant c;

        public DeAnonParams(Collection deAnonParticipants, Collection allParticipants, CallParticipant me2) {
            Intrinsics.checkNotNullParameter(deAnonParticipants, "deAnonParticipants");
            Intrinsics.checkNotNullParameter(allParticipants, "allParticipants");
            Intrinsics.checkNotNullParameter(me2, "me");
            this.a = deAnonParticipants;
            this.b = allParticipants;
            this.c = me2;
        }

        public final Collection getDeAnonParticipants() {
            return this.a;
        }
    }

    public static final class RemovedParams {
        public final Collection a;
        public final Collection b;
        public final CallParticipant c;

        public RemovedParams(Collection removedParticipants, Collection allParticipants, CallParticipant me2) {
            Intrinsics.checkNotNullParameter(removedParticipants, "removedParticipants");
            Intrinsics.checkNotNullParameter(allParticipants, "allParticipants");
            Intrinsics.checkNotNullParameter(me2, "me");
            this.a = removedParticipants;
            this.b = allParticipants;
            this.c = me2;
        }

        public final Collection getRemovedParticipants() {
            return this.a;
        }
    }

    public static final class UpdatedParams {
        public final Collection a;
        public final SessionRoomId b;
        public final Collection c;
        public final SessionRoomId d;
        public final SessionRoom e;
        public final CallParticipant f;

        public UpdatedParams(Collection oldParticipants, SessionRoomId oldRoomId, Collection newParticipants, SessionRoomId newRoomId, SessionRoom sessionRoom, CallParticipant me2) {
            Intrinsics.checkNotNullParameter(oldParticipants, "oldParticipants");
            Intrinsics.checkNotNullParameter(oldRoomId, "oldRoomId");
            Intrinsics.checkNotNullParameter(newParticipants, "newParticipants");
            Intrinsics.checkNotNullParameter(newRoomId, "newRoomId");
            Intrinsics.checkNotNullParameter(me2, "me");
            this.a = oldParticipants;
            this.b = oldRoomId;
            this.c = newParticipants;
            this.d = newRoomId;
            this.e = sessionRoom;
            this.f = me2;
        }

        public final CallParticipant getMe() {
            return this.f;
        }

        public final Collection getNewParticipants() {
            return this.c;
        }

        public final SessionRoom getNewRoom() {
            return this.e;
        }

        public final SessionRoomId getNewRoomId() {
            return this.d;
        }

        public final Collection getOldParticipants() {
            return this.a;
        }
    }

    void onActiveParticipantUpdated(UpdatedParams updatedParams);

    void onActiveParticipantsAdded(AddedParams addedParams);

    void onActiveParticipantsChanged(ChangedParams changedParams);

    void onActiveParticipantsDeAnonimized(DeAnonParams deAnonParams);

    void onActiveParticipantsRemoved(RemovedParams removedParams);
}

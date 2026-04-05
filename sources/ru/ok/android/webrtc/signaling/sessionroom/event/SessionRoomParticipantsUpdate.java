package ru.ok.android.webrtc.signaling.sessionroom.event;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParamsList;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomParticipantsUpdate {
    public final SessionRoomId a;
    public final int b;
    public final List c;
    public final ParticipantAddOrUpdateParamsList d;
    public final List e;

    public SessionRoomParticipantsUpdate(SessionRoomId roomId, int i, List addedParticipantIds, ParticipantAddOrUpdateParamsList participantAddOrUpdateParamsList, List removedParticipantIds) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(addedParticipantIds, "addedParticipantIds");
        Intrinsics.checkNotNullParameter(removedParticipantIds, "removedParticipantIds");
        this.a = roomId;
        this.b = i;
        this.c = addedParticipantIds;
        this.d = participantAddOrUpdateParamsList;
        this.e = removedParticipantIds;
    }

    public final List getAddedParticipantIds() {
        return this.c;
    }

    public final ParticipantAddOrUpdateParamsList getAddedParticipants() {
        return this.d;
    }

    public final int getParticipantsCount() {
        return this.b;
    }

    public final List getRemovedParticipantIds() {
        return this.e;
    }

    public final SessionRoomId getRoomId() {
        return this.a;
    }
}

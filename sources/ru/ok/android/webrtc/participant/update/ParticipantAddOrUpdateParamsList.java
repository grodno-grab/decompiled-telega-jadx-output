package ru.ok.android.webrtc.participant.update;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantAddOrUpdateParamsList {
    public final List a;
    public final Set b;
    public final List c;

    public ParticipantAddOrUpdateParamsList(List participants, Set idsToRemove, List participantStates) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(idsToRemove, "idsToRemove");
        Intrinsics.checkNotNullParameter(participantStates, "participantStates");
        this.a = participants;
        this.b = idsToRemove;
        this.c = participantStates;
    }

    public final List getParticipantStates() {
        return this.c;
    }

    public final List getParticipants() {
        return this.a;
    }

    public ParticipantAddOrUpdateParamsList() {
        this(CollectionsKt.emptyList(), SetsKt.emptySet(), CollectionsKt.emptyList());
    }
}

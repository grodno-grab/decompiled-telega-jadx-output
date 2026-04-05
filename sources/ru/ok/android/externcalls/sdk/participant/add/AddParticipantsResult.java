package ru.ok.android.externcalls.sdk.participant.add;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddParticipantsResult.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AddParticipantsResult {
    private final Collection accepted;
    private final Collection addedIds;
    private final Collection bannedParticipantIds;
    private final Collection rejectedParticipantsIds;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddParticipantsResult)) {
            return false;
        }
        AddParticipantsResult addParticipantsResult = (AddParticipantsResult) obj;
        return Intrinsics.areEqual(this.addedIds, addParticipantsResult.addedIds) && Intrinsics.areEqual(this.accepted, addParticipantsResult.accepted) && Intrinsics.areEqual(this.rejectedParticipantsIds, addParticipantsResult.rejectedParticipantsIds) && Intrinsics.areEqual(this.bannedParticipantIds, addParticipantsResult.bannedParticipantIds);
    }

    public int hashCode() {
        return (((((this.addedIds.hashCode() * 31) + this.accepted.hashCode()) * 31) + this.rejectedParticipantsIds.hashCode()) * 31) + this.bannedParticipantIds.hashCode();
    }

    public String toString() {
        return "AddParticipantsResult(addedIds=" + this.addedIds + ", accepted=" + this.accepted + ", rejectedParticipantsIds=" + this.rejectedParticipantsIds + ", bannedParticipantIds=" + this.bannedParticipantIds + ")";
    }

    public AddParticipantsResult(Collection addedIds, Collection accepted, Collection rejectedParticipantsIds, Collection bannedParticipantIds) {
        Intrinsics.checkNotNullParameter(addedIds, "addedIds");
        Intrinsics.checkNotNullParameter(accepted, "accepted");
        Intrinsics.checkNotNullParameter(rejectedParticipantsIds, "rejectedParticipantsIds");
        Intrinsics.checkNotNullParameter(bannedParticipantIds, "bannedParticipantIds");
        this.addedIds = addedIds;
        this.accepted = accepted;
        this.rejectedParticipantsIds = rejectedParticipantsIds;
        this.bannedParticipantIds = bannedParticipantIds;
    }

    public final Collection getAddedIds() {
        return this.addedIds;
    }
}

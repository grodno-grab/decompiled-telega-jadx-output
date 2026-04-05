package ru.ok.android.externcalls.sdk.stereo.hands;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* JADX INFO: compiled from: StereoHandQueueItem.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StereoHandQueueItem {
    private final long addedTs;
    private final ParticipantId participantId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StereoHandQueueItem)) {
            return false;
        }
        StereoHandQueueItem stereoHandQueueItem = (StereoHandQueueItem) obj;
        return Intrinsics.areEqual(this.participantId, stereoHandQueueItem.participantId) && this.addedTs == stereoHandQueueItem.addedTs;
    }

    public int hashCode() {
        return (this.participantId.hashCode() * 31) + Long.hashCode(this.addedTs);
    }

    public String toString() {
        return "StereoHandQueueItem(participantId=" + this.participantId + ", addedTs=" + this.addedTs + ")";
    }

    public StereoHandQueueItem(ParticipantId participantId, long j) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        this.participantId = participantId;
        this.addedTs = j;
    }

    public final ParticipantId getParticipantId() {
        return this.participantId;
    }

    public final long getAddedTs() {
        return this.addedTs;
    }
}

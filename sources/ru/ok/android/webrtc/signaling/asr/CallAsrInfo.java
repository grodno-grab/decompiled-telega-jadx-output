package ru.ok.android.webrtc.signaling.asr;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class CallAsrInfo {
    public final CallParticipant.ParticipantId a;
    public final Long b;

    public CallAsrInfo(CallParticipant.ParticipantId initiatorId, Long l) {
        Intrinsics.checkNotNullParameter(initiatorId, "initiatorId");
        this.a = initiatorId;
        this.b = l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallAsrInfo)) {
            return false;
        }
        CallAsrInfo callAsrInfo = (CallAsrInfo) obj;
        return Intrinsics.areEqual(this.a, callAsrInfo.a) && Intrinsics.areEqual(this.b, callAsrInfo.b);
    }

    public final CallParticipant.ParticipantId getInitiatorId() {
        return this.a;
    }

    public final Long getMovieId() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "CallAsrInfo(initiatorId=" + this.a + ", movieId=" + this.b + ")";
    }
}

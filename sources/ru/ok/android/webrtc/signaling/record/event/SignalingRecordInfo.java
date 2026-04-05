package ru.ok.android.webrtc.signaling.record.event;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.record.RecordType;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingRecordInfo {
    public final long a;
    public final RecordType b;
    public final CallParticipant.ParticipantId c;
    public final long d;
    public final String e;
    public final String f;

    public SignalingRecordInfo(long j, RecordType recordType, CallParticipant.ParticipantId initiator, long j2, String str, String str2) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(initiator, "initiator");
        this.a = j;
        this.b = recordType;
        this.c = initiator;
        this.d = j2;
        this.e = str;
        this.f = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignalingRecordInfo)) {
            return false;
        }
        SignalingRecordInfo signalingRecordInfo = (SignalingRecordInfo) obj;
        return this.a == signalingRecordInfo.a && this.b == signalingRecordInfo.b && Intrinsics.areEqual(this.c, signalingRecordInfo.c) && this.d == signalingRecordInfo.d && Intrinsics.areEqual(this.e, signalingRecordInfo.e) && Intrinsics.areEqual(this.f, signalingRecordInfo.f);
    }

    public final CallParticipant.ParticipantId getInitiator() {
        return this.c;
    }

    public final String getRecordExternalMovieId() {
        return this.e;
    }

    public final String getRecordExternalOwnerId() {
        return this.f;
    }

    public final long getRecordMovieId() {
        return this.a;
    }

    public final long getRecordStartTime() {
        return this.d;
    }

    public final RecordType getRecordType() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31)) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SignalingRecordInfo(recordMovieId=" + this.a + ", recordType=" + this.b + ", initiator=" + this.c + ", recordStartTime=" + this.d + ", recordExternalMovieId=" + this.e + ", recordExternalOwnerId=" + this.f + ")";
    }
}

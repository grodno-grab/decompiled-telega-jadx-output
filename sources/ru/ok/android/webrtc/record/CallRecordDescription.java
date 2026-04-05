package ru.ok.android.webrtc.record;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class CallRecordDescription {
    public final long a;
    public final RecordType b;
    public final CallParticipant.ParticipantId c;
    public final long d;
    public final String e;
    public final String f;

    public CallRecordDescription(long j, RecordType recordType, CallParticipant.ParticipantId initiator, long j2, String str, String str2) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(initiator, "initiator");
        this.a = j;
        this.b = recordType;
        this.c = initiator;
        this.d = j2;
        this.e = str;
        this.f = str2;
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
}

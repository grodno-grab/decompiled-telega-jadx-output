package ru.ok.android.externcalls.sdk.record;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.record.RecordType;

/* JADX INFO: compiled from: RecordDescription.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RecordDescription {
    private final String externalMovieId;
    private final String externalOwnerId;
    private final ParticipantId initiator;
    private final long movieId;
    private final long start;
    private final RecordType type;

    public RecordDescription(ParticipantId initiator, RecordType type, long j, long j2, String str, String str2) {
        Intrinsics.checkNotNullParameter(initiator, "initiator");
        Intrinsics.checkNotNullParameter(type, "type");
        this.initiator = initiator;
        this.type = type;
        this.start = j;
        this.movieId = j2;
        this.externalMovieId = str;
        this.externalOwnerId = str2;
    }

    public final ParticipantId getInitiator() {
        return this.initiator;
    }
}

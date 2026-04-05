package ru.ok.android.externcalls.sdk.feedback;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* JADX INFO: compiled from: ParticipantFeedback.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantFeedback {
    private final long finishTimeMs;
    private final String key;
    private final ParticipantId participantId;
    private final ParticipantFeedbackSource source;

    public ParticipantFeedback(String key, long j, ParticipantId participantId, ParticipantFeedbackSource source) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(source, "source");
        this.key = key;
        this.finishTimeMs = j;
        this.participantId = participantId;
        this.source = source;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getFinishTimeMs() {
        return this.finishTimeMs;
    }

    public final ParticipantId getParticipantId() {
        return this.participantId;
    }

    public /* synthetic */ ParticipantFeedback(String str, long j, ParticipantId participantId, ParticipantFeedbackSource participantFeedbackSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, participantId, (i & 8) != 0 ? ParticipantFeedbackSource.UNKNOWN : participantFeedbackSource);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ParticipantFeedback) {
            return Intrinsics.areEqual(this.participantId, ((ParticipantFeedback) obj).participantId);
        }
        return false;
    }

    public int hashCode() {
        return this.participantId.hashCode();
    }
}

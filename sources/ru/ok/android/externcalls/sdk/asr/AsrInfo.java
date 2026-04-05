package ru.ok.android.externcalls.sdk.asr;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;

/* JADX INFO: compiled from: AsrInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrInfo {
    private final ConversationParticipant initiator;
    private final Long movieId;

    public AsrInfo(ConversationParticipant initiator, Long l) {
        Intrinsics.checkNotNullParameter(initiator, "initiator");
        this.initiator = initiator;
        this.movieId = l;
    }
}

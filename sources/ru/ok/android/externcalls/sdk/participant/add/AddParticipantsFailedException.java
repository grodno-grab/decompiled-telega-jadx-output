package ru.ok.android.externcalls.sdk.participant.add;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddParticipantsFailedException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AddParticipantsFailedException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddParticipantsFailedException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}

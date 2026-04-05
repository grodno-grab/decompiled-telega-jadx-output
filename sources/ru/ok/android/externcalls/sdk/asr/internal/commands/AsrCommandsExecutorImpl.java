package ru.ok.android.externcalls.sdk.asr.internal.commands;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* JADX INFO: compiled from: AsrCommandsExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrCommandsExecutorImpl implements AsrCommandsExecutor {
    private final ParticipantStore participantStore;
    private final SignalingProvider signalingProvider;

    public AsrCommandsExecutorImpl(SignalingProvider signalingProvider, ParticipantStore participantStore) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(participantStore, "participantStore");
        this.signalingProvider = signalingProvider;
        this.participantStore = participantStore;
    }
}

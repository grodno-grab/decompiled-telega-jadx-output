package ru.ok.android.externcalls.sdk.chat.internal.command;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* JADX INFO: compiled from: ChatCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ChatCommandExecutorImpl implements ChatCommandExecutor {
    private final ParticipantStore participantStore;
    private final SignalingProvider signalingProvider;

    public ChatCommandExecutorImpl(SignalingProvider signalingProvider, ParticipantStore participantStore) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(participantStore, "participantStore");
        this.signalingProvider = signalingProvider;
        this.participantStore = participantStore;
    }
}

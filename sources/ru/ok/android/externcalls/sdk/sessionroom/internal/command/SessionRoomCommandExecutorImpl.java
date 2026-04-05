package ru.ok.android.externcalls.sdk.sessionroom.internal.command;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* JADX INFO: compiled from: SessionRoomCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomCommandExecutorImpl extends SessionRoomCommandExecutorBase implements SessionRoomCommandExecutor {
    private final ParticipantStatesManagerImpl participantStatesManager;
    private final SignalingProvider signalingProvider;

    public SessionRoomCommandExecutorImpl(ParticipantStatesManagerImpl participantStatesManager, SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(participantStatesManager, "participantStatesManager");
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.participantStatesManager = participantStatesManager;
        this.signalingProvider = signalingProvider;
    }
}

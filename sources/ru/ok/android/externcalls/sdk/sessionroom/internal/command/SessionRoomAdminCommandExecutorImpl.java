package ru.ok.android.externcalls.sdk.sessionroom.internal.command;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* JADX INFO: compiled from: SessionRoomAdminCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomAdminCommandExecutorImpl extends SessionRoomCommandExecutorBase implements SessionRoomAdminCommandExecutor {
    private final SessionRoomParticipantsDataProviderImpl participantDataProvider;
    private final SignalingProvider signalingProvider;

    public SessionRoomAdminCommandExecutorImpl(SignalingProvider signalingProvider, SessionRoomParticipantsDataProviderImpl participantDataProvider) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(participantDataProvider, "participantDataProvider");
        this.signalingProvider = signalingProvider;
        this.participantDataProvider = participantDataProvider;
    }
}

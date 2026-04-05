package ru.ok.android.externcalls.sdk.sessionroom.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomCommandExecutor;
import ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;

/* JADX INFO: compiled from: SessionRoomsManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomsManagerImpl implements CallSessionRoomsListener, SessionRoomCommandExecutor, SessionRoomAdminCommandExecutor {
    private final SessionRoomAdminCommandExecutor adminCommandExecutor;
    private final SessionRoomCommandExecutor commandExecutor;
    private final SessionRoomListenerManagerImpl listenerManager;
    private final SessionRoomParticipantsDataProviderImpl participantDataProvider;

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.listenerManager.onCurrentParticipantActiveRoomChanged(params);
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantInvitedToRoom(CallSessionRoomsListener.InvitedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.listenerManager.onCurrentParticipantInvitedToRoom(params);
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomRemoved(CallSessionRoomsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.listenerManager.onRoomRemoved(params);
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomUpdated(CallSessionRoomsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.listenerManager.onRoomUpdated(params);
    }

    public SessionRoomsManagerImpl(SessionRoomListenerManagerImpl listenerManager, SessionRoomCommandExecutor commandExecutor, SessionRoomAdminCommandExecutor adminCommandExecutor, SessionRoomParticipantsDataProviderImpl participantDataProvider) {
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(adminCommandExecutor, "adminCommandExecutor");
        Intrinsics.checkNotNullParameter(participantDataProvider, "participantDataProvider");
        this.listenerManager = listenerManager;
        this.commandExecutor = commandExecutor;
        this.adminCommandExecutor = adminCommandExecutor;
        this.participantDataProvider = participantDataProvider;
    }
}

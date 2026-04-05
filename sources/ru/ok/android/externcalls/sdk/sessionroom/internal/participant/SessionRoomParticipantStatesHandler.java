package ru.ok.android.externcalls.sdk.sessionroom.internal.participant;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: SessionRoomParticipantStatesHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomParticipantStatesHandler implements CallSessionRoomsListener, CallActiveSessionRoomParticipantsListener {
    private final Function0 isMeCreatorOrAdmin;
    private final ParticipantStatesManagerImpl participantStatesManager;
    private SessionRoomId roomId;

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsRemoved(CallActiveSessionRoomParticipantsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public SessionRoomParticipantStatesHandler(ParticipantStatesManagerImpl participantStatesManager, Function0 isMeCreatorOrAdmin) {
        Intrinsics.checkNotNullParameter(participantStatesManager, "participantStatesManager");
        Intrinsics.checkNotNullParameter(isMeCreatorOrAdmin, "isMeCreatorOrAdmin");
        this.participantStatesManager = participantStatesManager;
        this.isMeCreatorOrAdmin = isMeCreatorOrAdmin;
        this.roomId = SessionRoomId.MainCall.INSTANCE;
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(this.roomId, params.getRoomId())) {
            return;
        }
        lowerMyHandAndDismissAssistanceRequestIfNecessary();
        SessionRoomId roomId = params.getRoomId();
        if (((Boolean) this.isMeCreatorOrAdmin.invoke()).booleanValue() && (roomId instanceof SessionRoomId.Room)) {
            ParticipantStatesManagerImpl.resetStates$default(this.participantStatesManager, ParticipantStatesManagerImpl.State.ASSISTANCE_REQUESTED, (SessionRoomId.Room) roomId, null, null, 12, null);
        }
        this.roomId = roomId;
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsAdded(CallActiveSessionRoomParticipantsListener.AddedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        dismissAssistanceRequestIfAdminAppearedInRoom(params.getAddedParticipants());
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantUpdated(CallActiveSessionRoomParticipantsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        dismissAssistanceRequestIfAdminAppearedInRoom(params.getNewParticipants());
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsChanged(CallActiveSessionRoomParticipantsListener.ChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        dismissAssistanceRequestIfAdminAppearedInRoom(params.getChangedParticipants());
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsDeAnonimized(CallActiveSessionRoomParticipantsListener.DeAnonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        dismissAssistanceRequestIfAdminAppearedInRoom(params.getDeAnonParticipants());
    }

    private final void dismissAssistanceRequestIfAdminAppearedInRoom(Collection collection) {
        if (this.roomId instanceof SessionRoomId.MainCall) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            List roles = ((CallParticipant) it.next()).getRoles();
            Intrinsics.checkNotNullExpressionValue(roles, "getRoles(...)");
            if (roles.contains(CallParticipant.Role.ADMIN) || roles.contains(CallParticipant.Role.CREATOR)) {
                dismissAssistanceRequestIfNecessary();
                return;
            }
        }
    }

    private final void dismissAssistanceRequestIfNecessary() {
        if (this.participantStatesManager.isAssistanceRequested()) {
            this.participantStatesManager.setAssistanceRequested(false);
        }
    }

    private final void lowerMyHandAndDismissAssistanceRequestIfNecessary() {
        ParticipantStatesManagerImpl participantStatesManagerImpl = this.participantStatesManager;
        ParticipantStatesManagerImpl.State state = ParticipantStatesManagerImpl.State.HAND_RAISED;
        ParticipantStatesManagerImpl.Companion companion = ParticipantStatesManagerImpl.Companion;
        ParticipantStatesManagerImpl.updateMyStates$default(participantStatesManagerImpl, MapsKt.mapOf(TuplesKt.to(state, companion.getSTATE_OFF()), TuplesKt.to(ParticipantStatesManagerImpl.State.ASSISTANCE_REQUESTED, companion.getSTATE_OFF())), null, null, 6, null);
    }
}

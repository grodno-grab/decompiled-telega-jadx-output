package ru.ok.android.externcalls.sdk.participant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.id.CallExternalIdConverter;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.CallParticipantsListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: ParticipantsUpdater.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantsUpdater implements CallActiveSessionRoomParticipantsListener, CallParticipantsListener, CallSessionRoomsListener {
    private final CallParams callParams;
    private final IdMappingWrapper idMappingWrapper;
    private final ConversationEventsListener listener;
    private final LocalIdMappings localIdMappings;
    private final MappingUpdater mappingUpdater;
    private final MeChanger meChanger;
    private final ParticipantStatesManagerImpl statesManager;
    private final ParticipantStore store;

    /* JADX INFO: compiled from: ParticipantsUpdater.kt */
    public interface MappingUpdater {
        void reportIfApplicable();

        void triggerMapUpdate();
    }

    /* JADX INFO: compiled from: ParticipantsUpdater.kt */
    public interface MeChanger {
        void updateMyExternalId(ParticipantId participantId);
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsAdded(CallActiveSessionRoomParticipantsListener.AddedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsChanged(CallActiveSessionRoomParticipantsListener.ChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsDeAnonimized(CallActiveSessionRoomParticipantsListener.DeAnonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsRemoved(CallActiveSessionRoomParticipantsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public ParticipantsUpdater(ConversationEventsListener listener, ParticipantStore store, ParticipantStatesManagerImpl statesManager, IdMappingWrapper idMappingWrapper, LocalIdMappings localIdMappings, MappingUpdater mappingUpdater, MeChanger meChanger, CallParams callParams) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(statesManager, "statesManager");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        Intrinsics.checkNotNullParameter(localIdMappings, "localIdMappings");
        Intrinsics.checkNotNullParameter(mappingUpdater, "mappingUpdater");
        Intrinsics.checkNotNullParameter(meChanger, "meChanger");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        this.listener = listener;
        this.store = store;
        this.statesManager = statesManager;
        this.idMappingWrapper = idMappingWrapper;
        this.localIdMappings = localIdMappings;
        this.mappingUpdater = mappingUpdater;
        this.meChanger = meChanger;
        this.callParams = callParams;
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsAdded(CallParticipantsListener.AddedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<CallParticipant> addedParticipants = params.getAddedParticipants();
        ArrayList arrayList = new ArrayList(addedParticipants.size());
        for (CallParticipant callParticipant : addedParticipants) {
            ParticipantStore participantStore = this.store;
            CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
            if (participantId != null) {
                ConversationParticipant byInternal = participantStore.getByInternal(participantId);
                ParticipantId participantIdConvert = CallExternalIdConverter.convert(callParticipant.getExternalId());
                if (participantIdConvert != null) {
                    this.idMappingWrapper.addMapping(participantIdConvert, callParticipant.getParticipantId());
                    if (byInternal == null) {
                        byInternal = this.store.getParticipantById(participantIdConvert);
                    }
                }
                arrayList.add(byInternal);
            }
        }
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        for (Object obj : addedParticipants) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CallParticipant callParticipant2 = (CallParticipant) obj;
            ConversationParticipant conversationParticipant = (ConversationParticipant) arrayList.get(i);
            if (conversationParticipant == null) {
                CallParticipant.ParticipantId participantId2 = callParticipant2.getParticipantId();
                if (participantId2 != null) {
                    Intrinsics.checkNotNull(participantId2);
                    ConversationParticipant conversationParticipantCreateConversationParticipantFromInternal = ConversationParticipantExtensionsKt.createConversationParticipantFromInternal(participantId2, this.idMappingWrapper);
                    ConversationParticipantExtensionsKt.setCallParticipantExt(conversationParticipantCreateConversationParticipantFromInternal, callParticipant2, this.localIdMappings);
                    this.store.add(conversationParticipantCreateConversationParticipantFromInternal, params.getRoomId());
                    z = true;
                }
            } else {
                if (conversationParticipant.getCallParticipant() == null) {
                    ConversationParticipantExtensionsKt.setCallParticipantExt(conversationParticipant, callParticipant2, this.localIdMappings);
                }
                z2 = true;
            }
            i = i2;
        }
        if (z) {
            this.mappingUpdater.triggerMapUpdate();
        }
        if (z2) {
            this.mappingUpdater.reportIfApplicable();
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsChanged(CallParticipantsListener.ChangedParams params) {
        ParticipantId participantIdConvert;
        ConversationParticipant participantById;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        for (CallParticipant callParticipant : params.getChangedParticipants()) {
            ParticipantStore participantStore = this.store;
            CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
            if (participantId != null) {
                ConversationParticipant byInternal = participantStore.getByInternal(participantId);
                if (byInternal != null) {
                    if (byInternal.getCallParticipant() == null) {
                        ConversationParticipantExtensionsKt.setCallParticipantExt(byInternal, callParticipant, this.localIdMappings);
                    }
                    if (ConversationParticipantExtensionsKt.isReportedExt(byInternal)) {
                        arrayList.add(byInternal);
                    }
                } else if (this.callParams.getExperiments().isStartCallByExternalIdEnabled() && (participantIdConvert = CallExternalIdConverter.convert(callParticipant.getExternalId())) != null && (participantById = this.store.getParticipantById(participantIdConvert)) != null) {
                    ConversationParticipantExtensionsKt.setCallParticipantExt(participantById, callParticipant, this.localIdMappings);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.listener.onParticipantsChanged(arrayList);
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsDeAnonimized(CallParticipantsListener.DeAnonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (CallParticipant callParticipant : params.getChangedParticipants()) {
            ParticipantStore participantStore = this.store;
            CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
            if (participantId != null) {
                ConversationParticipant byInternal = participantStore.getByInternal(participantId);
                CallExternalId externalId = callParticipant.getExternalId();
                if (byInternal != null && externalId != null && !Intrinsics.areEqual(externalId.getId(), byInternal.getExternalId().id)) {
                    ParticipantId externalId2 = byInternal.getExternalId();
                    ParticipantId participantIdConvert = CallExternalIdConverter.convert(externalId);
                    if (participantIdConvert != null) {
                        Intrinsics.checkNotNull(externalId2);
                        ConversationParticipantExtensionsKt.deAnonymizeExt(byInternal, callParticipant, externalId2, participantIdConvert, this.localIdMappings);
                        CallParticipant.ParticipantId participantId2 = callParticipant.getParticipantId();
                        ConversationParticipant me2 = this.store.getMe();
                        if (Intrinsics.areEqual(participantId2, me2 != null ? me2.getInternalId() : null)) {
                            this.meChanger.updateMyExternalId(participantIdConvert);
                        }
                        if (ConversationParticipantExtensionsKt.isReportedExt(byInternal)) {
                            arrayList.add(byInternal);
                            linkedHashMap.put(participantIdConvert, externalId2);
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.listener.onParticipantsDeAnonymized(arrayList, linkedHashMap);
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsRemoved(CallParticipantsListener.RemovedParams params) {
        ConversationParticipant byInternal;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (CallParticipant callParticipant : params.getRemovedParticipants()) {
            CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
            if (participantId != null && (byInternal = this.store.getByInternal(participantId)) != null) {
                if (byInternal.getCallParticipant() == null) {
                    ConversationParticipantExtensionsKt.setCallParticipantExt(byInternal, callParticipant, this.localIdMappings);
                }
                hashSet.add(participantId);
                if (ConversationParticipantExtensionsKt.isReportedExt(byInternal)) {
                    arrayList.add(byInternal);
                }
            }
        }
        this.store.removeByInternal(hashSet);
        if (arrayList.isEmpty()) {
            return;
        }
        this.statesManager.onParticipantsRemoved(arrayList);
        this.listener.onParticipantsRemoved(arrayList);
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantUpdated(CallActiveSessionRoomParticipantsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.store.setActiveSessionRoom(params.getNewRoomId(), params.getNewRoom());
        ConversationEventsListener conversationEventsListener = this.listener;
        Collection newParticipants = params.getNewParticipants();
        Intrinsics.checkNotNull(newParticipants, "null cannot be cast to non-null type kotlin.collections.MutableCollection<ru.ok.android.externcalls.sdk.ConversationParticipant>");
        conversationEventsListener.onParticipantsUpdated(TypeIntrinsics.asMutableCollection(newParticipants));
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.store.setActiveSessionRoom(params.getRoomId(), params.getRoom());
        this.mappingUpdater.reportIfApplicable();
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomUpdated(CallSessionRoomsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.store.maybeUpdateRoom(params.getRoom());
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantInvitedToRoom(CallSessionRoomsListener.InvitedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.store.setProposedSessionRoom(params.getRoomId(), params.getRoom());
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomRemoved(CallSessionRoomsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(this.store.getProposedRoomId(), params.getRoomId())) {
            this.store.setProposedSessionRoom(SessionRoomId.MainCall.INSTANCE, null);
        }
        if (Intrinsics.areEqual(this.store.getActiveRoomId(), params.getRoomId())) {
            this.store.setActiveSessionRoom(SessionRoomId.MainCall.INSTANCE, null);
        }
    }
}

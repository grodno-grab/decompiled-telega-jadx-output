package ru.ok.android.webrtc.sessionroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.a1;
import okcalls.b1;
import okcalls.c1;
import okcalls.z0;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.CallSessionRoomAsrRecordListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomRecordInfoListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.listeners.CallUrlSharingListener;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.listeners.proxy.ParticipantStateListenerProxy;
import ru.ok.android.webrtc.media_options.internal.CallMediaOptionsDelegate;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.sessionroom.GetRoomsCommand;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.sessionroom.update.CallSessionRoomAddOrUpdateParams;
import ru.ok.android.webrtc.signaling.participant.GetParticipantListChunkCommand;
import ru.ok.android.webrtc.signaling.participant.model.ParticipantListType;
import ru.ok.android.webrtc.signaling.participant.model.SignalingParticipantListChunk;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomUpdatedEvent;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomsEventType;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomsUpdatedEvent;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRoom;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRooms;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallSessionRoomsManager {
    public final RTCLog a;
    public final CallParticipants b;
    public final CallSessionRooms c;
    public final CallMediaOptionsDelegate d;
    public final CallListenersProxy e;
    public final GetParticipantListChunkCommand f;
    public final GetRoomsCommand g;
    public final TimeProvider h;

    public CallSessionRoomsManager(RTCLog logger, CallParticipants callParticipants, CallSessionRooms callSessionRooms, CallMediaOptionsDelegate mediaOptionsDelegate, CallListenersProxy callListenersProxy, GetParticipantListChunkCommand getParticipantListChunkCommand, GetRoomsCommand getAllRoomsCommand, TimeProvider serverTimeProvider) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callParticipants, "callParticipants");
        Intrinsics.checkNotNullParameter(callSessionRooms, "callSessionRooms");
        Intrinsics.checkNotNullParameter(mediaOptionsDelegate, "mediaOptionsDelegate");
        Intrinsics.checkNotNullParameter(callListenersProxy, "callListenersProxy");
        Intrinsics.checkNotNullParameter(getParticipantListChunkCommand, "getParticipantListChunkCommand");
        Intrinsics.checkNotNullParameter(getAllRoomsCommand, "getAllRoomsCommand");
        Intrinsics.checkNotNullParameter(serverTimeProvider, "serverTimeProvider");
        this.a = logger;
        this.b = callParticipants;
        this.c = callSessionRooms;
        this.d = mediaOptionsDelegate;
        this.e = callListenersProxy;
        this.f = getParticipantListChunkCommand;
        this.g = getAllRoomsCommand;
        this.h = serverTimeProvider;
    }

    public static final void access$onAllParticipantsLoaded(CallSessionRoomsManager callSessionRoomsManager, SessionRoomId sessionRoomId, SignalingParticipantListChunk signalingParticipantListChunk) {
        if (callSessionRoomsManager.b.getCurrentUserParticipant().isAdminOrCreator() || Intrinsics.areEqual(callSessionRoomsManager.b.getActiveRoomId(), sessionRoomId)) {
            callSessionRoomsManager.b.addOrUpdateBatch(signalingParticipantListChunk.getParticipants().getParticipants(), sessionRoomId);
            for (CallParticipant.ParticipantState participantState : signalingParticipantListChunk.getParticipants().getParticipantStates()) {
                ParticipantStateListenerProxy participantStateListenerProxy = callSessionRoomsManager.e.getParticipantStateListenerProxy();
                CallParticipant.ParticipantId participantId = participantState.participantId;
                Intrinsics.checkNotNullExpressionValue(participantId, "participantId");
                participantStateListenerProxy.onStateChanged(participantId, participantState);
            }
        }
    }

    public final void a(SignalingSessionRoom signalingSessionRoom) {
        CallSessionRooms callSessionRooms = this.c;
        CallSessionRoomAddOrUpdateParams.Builder name = new CallSessionRoomAddOrUpdateParams.Builder(new SessionRoomId.Room(signalingSessionRoom.getId())).setName(signalingSessionRoom.getName());
        Boolean boolIsActive = signalingSessionRoom.isActive();
        if (boolIsActive != null) {
            name.setActive(boolIsActive.booleanValue());
        }
        List participantIds = signalingSessionRoom.getParticipantIds();
        if (participantIds != null) {
            name.setParticipantIds(participantIds);
        }
        List addParticipantIds = signalingSessionRoom.getAddParticipantIds();
        if (addParticipantIds != null) {
            name.setAddParticipantIds(addParticipantIds);
        }
        List removeParticipantIds = signalingSessionRoom.getRemoveParticipantIds();
        if (removeParticipantIds != null) {
            name.setRemoveParticipantIds(removeParticipantIds);
        }
        Integer participantCount = signalingSessionRoom.getParticipantCount();
        if (participantCount != null) {
            name.setParticipantCount(participantCount.intValue());
        }
        Long timeoutMs = signalingSessionRoom.getTimeoutMs();
        Long lMapToLocalTimeMs = timeoutMs != null ? this.h.mapToLocalTimeMs(timeoutMs.longValue()) : null;
        if (lMapToLocalTimeMs != null) {
            name.setTimeoutMs(Long.valueOf(lMapToLocalTimeMs.longValue()));
        }
        name.setPinnedParticipantId(signalingSessionRoom.getPinnedParticipantId());
        CallSessionRoom callSessionRoomAddOrUpdate = callSessionRooms.addOrUpdate(name.build());
        if (callSessionRoomAddOrUpdate == null) {
            return;
        }
        List participantIds2 = callSessionRoomAddOrUpdate.getParticipantIds();
        if (participantIds2 != null && CollectionsKt.contains(participantIds2, this.b.getCurrentUserParticipant().getParticipantId())) {
            this.b.setProposedRoomId(callSessionRoomAddOrUpdate.getId());
        } else if (Intrinsics.areEqual(callSessionRoomAddOrUpdate.getId(), this.b.getProposedRoomId())) {
            this.b.setProposedRoomId(SessionRoomId.MainCall.INSTANCE);
        }
        SignalingParticipantListChunk participants = signalingSessionRoom.getParticipants();
        if (participants != null) {
            SessionRoomId.Room id = callSessionRoomAddOrUpdate.getId();
            if (this.b.getCurrentUserParticipant().isAdminOrCreator() || Intrinsics.areEqual(this.b.getActiveRoomId(), id)) {
                this.b.addOrUpdateBatch(participants.getParticipants().getParticipants(), id);
                for (CallParticipant.ParticipantState participantState : participants.getParticipants().getParticipantStates()) {
                    ParticipantStateListenerProxy participantStateListenerProxy = this.e.getParticipantStateListenerProxy();
                    CallParticipant.ParticipantId participantId = participantState.participantId;
                    Intrinsics.checkNotNullExpressionValue(participantId, "participantId");
                    participantStateListenerProxy.onStateChanged(participantId, participantState);
                }
            }
        }
        this.e.getSessionRoomsListenerProxy().onRoomUpdated(new CallSessionRoomsListener.UpdatedParams(callSessionRoomAddOrUpdate.getId(), CallSessionRoomKt.toSessionRoom(callSessionRoomAddOrUpdate)));
    }

    public final void handlePinParticipant(boolean z, CallParticipant.ParticipantId participantId, SessionRoomId.Room sessionRoomId) {
        Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
        CallSessionRooms callSessionRooms = this.c;
        CallSessionRoomAddOrUpdateParams.Builder builder = new CallSessionRoomAddOrUpdateParams.Builder(sessionRoomId);
        if (z) {
            participantId = null;
        }
        callSessionRooms.addOrUpdate(builder.setPinnedParticipantId(participantId).setIsImplicitUpdate(true).build());
    }

    public final void onIsMeAdminMayHaveChanged(boolean z) {
        if (z) {
            this.g.requestRooms(new GetRoomsCommand.Params(false), new b1(this), new c1(this));
        }
    }

    public final void onRoomUpdated(SessionRoomUpdatedEvent event) {
        SignalingSessionRoom room;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getEvents().contains(SessionRoomsEventType.UPDATE) && (room = event.getRoom()) != null) {
            a(room);
        }
        if (event.getEvents().contains(SessionRoomsEventType.ACTIVATE)) {
            CallSessionRooms callSessionRooms = this.c;
            CallSessionRoomAddOrUpdateParams.Builder active = new CallSessionRoomAddOrUpdateParams.Builder(new SessionRoomId.Room(event.getRoomId())).setActive(!event.getDeactivate());
            SignalingSessionRoom room2 = event.getRoom();
            Long timeoutMs = room2 != null ? room2.getTimeoutMs() : null;
            callSessionRooms.addOrUpdate(active.setTimeoutMs(timeoutMs != null ? this.h.mapToLocalTimeMs(timeoutMs.longValue()) : null).build());
        }
        event.getEvents().contains(SessionRoomsEventType.TIMEOUT);
        if (event.getEvents().contains(SessionRoomsEventType.REMOVE)) {
            SessionRoomId.Room room3 = new SessionRoomId.Room(event.getRoomId());
            if (Intrinsics.areEqual(this.b.getProposedRoomId(), room3)) {
                this.b.setProposedRoomId(SessionRoomId.MainCall.INSTANCE);
            }
            this.c.remove(room3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRoomsParticipantsUpdated(ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomParticipantsUpdate r8) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager.onRoomsParticipantsUpdated(ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomParticipantsUpdate):void");
    }

    public final void onRoomsState(SignalingSessionRooms roomsState) throws JSONException {
        Intrinsics.checkNotNullParameter(roomsState, "roomsState");
        List rooms = roomsState.getRooms();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(rooms, 10));
        Iterator it = rooms.iterator();
        while (it.hasNext()) {
            arrayList.add(new SessionRoomId.Room(((SignalingSessionRoom) it.next()).getId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        for (SessionRoomId.Room room : this.c.getSessionRoomIds()) {
            if (!set.contains(room)) {
                this.c.remove(room);
            }
        }
        Iterator it2 = roomsState.getRooms().iterator();
        while (it2.hasNext()) {
            a((SignalingSessionRoom) it2.next());
        }
        for (SignalingSessionRoom signalingSessionRoom : roomsState.getRooms()) {
            this.e.getSessionRoomRecordInfoProxy().onSessionRoomRecordInfo(new CallSessionRoomRecordInfoListener.SessionRoomRecordInfoState(signalingSessionRoom.getRecordInfo(), new SessionRoomId.Room(signalingSessionRoom.getId())));
        }
        for (SignalingSessionRoom signalingSessionRoom2 : roomsState.getRooms()) {
            this.e.getUrlSharingListenerProxy().onUrlSharingInfoUpdated(new CallUrlSharingListener.UrlSharingState(new SessionRoomId.Room(signalingSessionRoom2.getId()), signalingSessionRoom2.getUrlSharingInfo()));
        }
        for (SignalingSessionRoom signalingSessionRoom3 : roomsState.getRooms()) {
            this.e.getSessionRoomAsrRecordInfoProxy().onSessionRoomAsrRecordInfo(new CallSessionRoomAsrRecordListener.SessionRoomAsrRecordState(signalingSessionRoom3.getAsrRecordInfo(), new SessionRoomId.Room(signalingSessionRoom3.getId())));
        }
        for (SignalingSessionRoom signalingSessionRoom4 : roomsState.getRooms()) {
            this.d.setupMediaOptionStatesForCall(signalingSessionRoom4.getMuteStates(), new JSONObject(), "CallSessionRoomsManager#applyMuteStates", CallMediaOptionsDelegate.CallMediaOptionsAcceptPolicy.DEFAULT_TO_CALL_OPTIONS, new SessionRoomId.Room(signalingSessionRoom4.getId()), true);
        }
        if (roomsState.getRoomId() instanceof SessionRoomId.MainCall) {
            return;
        }
        SessionRoomId roomId = roomsState.getRoomId();
        if (!Intrinsics.areEqual(this.b.getActiveRoomId(), roomId)) {
            this.b.setActiveRoomId(roomId);
            this.e.getSessionRoomsListenerProxy().onCurrentParticipantActiveRoomChanged(new CallSessionRoomsListener.ActiveRoomChangedParams(roomId, roomId instanceof SessionRoomId.Room ? this.c.getSessionRoom((SessionRoomId.Room) roomId) : null));
        }
        SessionRoomId roomId2 = roomsState.getRoomId();
        this.f.requestChunk(new GetParticipantListChunkCommand.Params(ParticipantListType.GRID, 0, roomId2), new z0(this, roomId2), new a1(this));
    }

    public final void onRoomsUpdated(SessionRoomsUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = event.getUpdates().iterator();
        while (it.hasNext()) {
            onRoomUpdated((SessionRoomUpdatedEvent) it.next());
        }
    }
}

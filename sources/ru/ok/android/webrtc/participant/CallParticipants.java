package ru.ok.android.webrtc.participant;

import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.y0;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.CallParticipantsListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.media_options.internal.MutableMediaOptions;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.talking.TalkingParticipantsCollection;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParams;
import ru.ok.android.webrtc.sessionroom.CallSessionRooms;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class CallParticipants {
    public final CallParticipant a;
    public final CallListenersProxy b;
    public final CallSessionRooms c;
    public final RTCLog d;
    public final TalkingParticipantsCollection e;
    public final HashMap f;
    public final HashMap g;
    public final LongSparseArray h;
    public CallParticipant.ParticipantId i;
    public SessionRoomId j;
    public SessionRoomId k;

    public CallParticipants(CallParticipant currentUserParticipant, CallListenersProxy callListenersProxy, CallSessionRooms callSessionRooms, RTCLog logger) {
        Intrinsics.checkNotNullParameter(currentUserParticipant, "currentUserParticipant");
        Intrinsics.checkNotNullParameter(callListenersProxy, "callListenersProxy");
        Intrinsics.checkNotNullParameter(callSessionRooms, "callSessionRooms");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = currentUserParticipant;
        this.b = callListenersProxy;
        this.c = callSessionRooms;
        this.d = logger;
        this.e = new TalkingParticipantsCollection();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new LongSparseArray();
        SessionRoomId.MainCall mainCall = SessionRoomId.MainCall.INSTANCE;
        this.j = mainCall;
        this.k = mainCall;
    }

    public static /* synthetic */ CallParticipant addOrUpdate$default(CallParticipants callParticipants, ParticipantAddOrUpdateParams participantAddOrUpdateParams, SessionRoomId sessionRoomId, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionRoomId = null;
        }
        return callParticipants.addOrUpdate(participantAddOrUpdateParams, sessionRoomId);
    }

    public static /* synthetic */ List addOrUpdateBatch$default(CallParticipants callParticipants, List list, SessionRoomId sessionRoomId, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionRoomId = null;
        }
        return callParticipants.addOrUpdateBatch(list, sessionRoomId);
    }

    public static /* synthetic */ List removeBatch$default(CallParticipants callParticipants, List list, SessionRoomId sessionRoomId, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionRoomId = null;
        }
        return callParticipants.removeBatch(list, sessionRoomId);
    }

    public final SessionRoomId a(CallParticipant.ParticipantId participantId) {
        SessionRoomId sessionRoomId = (SessionRoomId) this.g.get(participantId);
        return sessionRoomId == null ? Intrinsics.areEqual(participantId, this.a.getParticipantId()) ? this.k : SessionRoomId.MainCall.INSTANCE : sessionRoomId;
    }

    public final CallParticipant addOrUpdate(ParticipantAddOrUpdateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return addOrUpdate$default(this, params, null, 2, null);
    }

    public final List addOrUpdateBatch(List addOrUpdateParamsList) {
        Intrinsics.checkNotNullParameter(addOrUpdateParamsList, "addOrUpdateParamsList");
        return addOrUpdateBatch$default(this, addOrUpdateParamsList, null, 2, null);
    }

    public final void clear() {
        ArrayList arrayList = new ArrayList(a(this.k).values());
        this.e.clear();
        this.i = null;
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantsRemoved(new CallActiveSessionRoomParticipantsListener.RemovedParams(arrayList, CollectionsKt.emptyList(), this.a));
        this.c.clear();
    }

    public final CallParticipant deAnon(CallParticipant.ParticipantId internalId, CallExternalId newExternalId) {
        Intrinsics.checkNotNullParameter(internalId, "internalId");
        Intrinsics.checkNotNullParameter(newExternalId, "newExternalId");
        if (getParticipant(internalId) == null) {
            return null;
        }
        SessionRoomId sessionRoomIdA = a(internalId);
        y0 y0VarA = a(new ParticipantAddOrUpdateParams.Builder(internalId).setExternalIdIfNotNull(newExternalId).build(), sessionRoomIdA);
        List listListOf = CollectionsKt.listOf(y0VarA.a);
        if (Intrinsics.areEqual(sessionRoomIdA, this.k)) {
            Map mapA = a(this.k);
            this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantsDeAnonimized(new CallActiveSessionRoomParticipantsListener.DeAnonParams(listListOf, mapA.values(), this.a));
        }
        this.b.getParticipantsListenerProxy().onCallParticipantsDeAnonimized(new CallParticipantsListener.DeAnonParams(sessionRoomIdA, listListOf));
        return y0VarA.a;
    }

    public final List getActiveParticipantsIds() {
        return new ArrayList(a(this.k).keySet());
    }

    public final SessionRoomId getActiveRoomId() {
        return this.k;
    }

    public final Set getActiveSessionRoomParticipantIds() {
        return a(this.k).keySet();
    }

    public final Collection getActiveSessionRoomParticipants() {
        return a(this.k).values();
    }

    public final CallParticipant getCurrentUserParticipant() {
        return this.a;
    }

    public final CallParticipant getParticipant(CallParticipant.ParticipantId participantId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        if (this.a.isIdEquals(participantId)) {
            return this.a;
        }
        SessionRoomId sessionRoomId = (SessionRoomId) this.g.get(participantId);
        if (sessionRoomId != null) {
            return (CallParticipant) a(sessionRoomId).get(participantId);
        }
        return null;
    }

    public final SessionRoomId getProposedRoomId() {
        return this.j;
    }

    public final Set getSessionRoomParticipantIds(SessionRoomId roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return a(roomId).keySet();
    }

    public final boolean has(CallParticipant callParticipant) {
        if (callParticipant == null) {
            return false;
        }
        CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
        return (participantId != null ? getParticipant(participantId) : null) != null;
    }

    public final void notifyCurrentParticipantChanged() {
        CallParticipant.ParticipantId participantId = this.a.getParticipantId();
        if (participantId == null) {
            return;
        }
        a(CollectionsKt.listOf(this.a), a(participantId));
    }

    public final void registerPeer(CallParticipant.ParticipantId participantId, Peer peer, String str, String str2) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        CallParticipant participant = getParticipant(participantId);
        if (participant == null || peer == null) {
            return;
        }
        boolean zIsEmpty = participant.d.isEmpty();
        participant.d.put(peer, new Pair(str, str2));
        if (CallParticipant.isPeerEquals(participant.i, peer)) {
            participant.k = str;
            participant.j = str2;
        }
        if (zIsEmpty && participant.i == null) {
            SessionRoomId sessionRoomId = (SessionRoomId) this.g.get(participantId);
            if (sessionRoomId == null) {
                sessionRoomId = this.k;
            }
            Intrinsics.checkNotNull(sessionRoomId);
            a(CollectionsKt.listOf(participant), sessionRoomId);
        }
    }

    public final void release() {
        this.e.clear();
        this.i = null;
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.c.clear();
    }

    public final CallParticipant remove(CallParticipant.ParticipantId participantId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        return (CallParticipant) CollectionsKt.firstOrNull(removeBatch$default(this, CollectionsKt.listOf(participantId), null, 2, null));
    }

    public final List removeBatch(List participantIds) {
        Intrinsics.checkNotNullParameter(participantIds, "participantIds");
        return removeBatch$default(this, participantIds, null, 2, null);
    }

    public final void setActiveRoomId(SessionRoomId value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SessionRoomId sessionRoomId = this.k;
        this.k = value;
        if (Intrinsics.areEqual(sessionRoomId, value)) {
            return;
        }
        this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantUpdated(new CallActiveSessionRoomParticipantsListener.UpdatedParams(a(sessionRoomId).values(), sessionRoomId, a(value).values(), value, value instanceof SessionRoomId.Room ? this.c.getSessionRoom((SessionRoomId.Room) value) : null, this.a));
    }

    public final void setConnectivityForBatch(Map participantToIsConnectedMap) {
        Intrinsics.checkNotNullParameter(participantToIsConnectedMap, "participantToIsConnectedMap");
        ArrayList arrayList = new ArrayList();
        for (CallParticipant callParticipant : participantToIsConnectedMap.keySet()) {
            Object obj = participantToIsConnectedMap.get(callParticipant);
            Intrinsics.checkNotNull(obj);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (has(callParticipant) && callParticipant.isConnected() != zBooleanValue) {
                callParticipant.setConnected(zBooleanValue);
                arrayList.add(callParticipant);
            }
        }
        a(arrayList, this.k);
    }

    public final void setMeTalking(boolean z) {
        boolean zIsTalkingWithAudioCheck = this.a.isTalkingWithAudioCheck();
        CallParticipant callParticipant = this.a;
        callParticipant.m = z;
        if (zIsTalkingWithAudioCheck != callParticipant.isTalkingWithAudioCheck()) {
            notifyCurrentParticipantChanged();
        }
    }

    public final void setNetworkStatus(Map networkStatus, BadNetworkIndicatorConfig badNetworkIndicatorConfig) {
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        Intrinsics.checkNotNullParameter(badNetworkIndicatorConfig, "badNetworkIndicatorConfig");
        ArrayList arrayList = new ArrayList();
        for (CallParticipant.ParticipantId participantId : networkStatus.keySet()) {
            CallParticipant participant = getParticipant(participantId);
            Float f = (Float) networkStatus.get(participantId);
            if (participant != null && f != null) {
                float fFloatValue = f.floatValue();
                badNetworkIndicatorConfig.getCalcNetworkStatusConfig();
                if (fFloatValue > 0.6f) {
                    participant.h = NetworkStatus.GOOD;
                } else if (fFloatValue > 0.3f) {
                    participant.h = NetworkStatus.MEDIUM;
                } else {
                    participant.h = NetworkStatus.BAD;
                }
                boolean z = fFloatValue != participant.g;
                participant.g = fFloatValue;
                if (z) {
                    arrayList.add(participant);
                }
            }
        }
        this.b.getNetworkStatusListenerProxy().onCallParticipantNetworkStatusChanged(arrayList);
    }

    public final void setPrimarySpeakerId(CallParticipant.ParticipantId participantId) {
        if (participantId == this.i) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        CallParticipant.ParticipantId participantId2 = this.i;
        CallParticipant participant = participantId2 != null ? getParticipant(participantId2) : null;
        if (participant != null) {
            boolean zIsPrimarySpeaker = participant.isPrimarySpeaker();
            participant.n = false;
            if (zIsPrimarySpeaker != participant.isPrimarySpeaker()) {
                arrayList.add(participant);
            }
        }
        CallParticipant participant2 = participantId != null ? getParticipant(participantId) : null;
        if (participant2 != null) {
            boolean zIsPrimarySpeaker2 = participant2.isPrimarySpeaker();
            participant2.n = true;
            if (zIsPrimarySpeaker2 != participant2.isPrimarySpeaker()) {
                arrayList.add(participant2);
            }
        }
        a(arrayList, this.k);
        this.i = participantId;
    }

    public final void setProposedRoomId(SessionRoomId value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SessionRoomId sessionRoomId = this.j;
        this.j = value;
        if (Intrinsics.areEqual(sessionRoomId, value)) {
            return;
        }
        this.b.getSessionRoomsListenerProxy().onCurrentParticipantInvitedToRoom(new CallSessionRoomsListener.InvitedParams(this.a, value, value instanceof SessionRoomId.Room ? this.c.getSessionRoom((SessionRoomId.Room) value) : null));
    }

    public final void setTalkingParticipants(List talkingParticipantIds) {
        Intrinsics.checkNotNullParameter(talkingParticipantIds, "talkingParticipantIds");
        a(this.e.setTalkingParticipants(talkingParticipantIds, a(this.k)).getChangedParticipants(), this.k);
    }

    public final int size() {
        return size(this.k);
    }

    public final CallParticipant addOrUpdate(ParticipantAddOrUpdateParams params, SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(params, "params");
        return (CallParticipant) CollectionsKt.first(addOrUpdateBatch(CollectionsKt.listOf(params), sessionRoomId));
    }

    public final List addOrUpdateBatch(List addOrUpdateParamsList, SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(addOrUpdateParamsList, "addOrUpdateParamsList");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = addOrUpdateParamsList.iterator();
        while (it.hasNext()) {
            ParticipantAddOrUpdateParams participantAddOrUpdateParams = (ParticipantAddOrUpdateParams) it.next();
            SessionRoomId sessionRoomIdA = sessionRoomId == null ? a(participantAddOrUpdateParams.getParticipantId()) : sessionRoomId;
            y0 y0VarA = a(participantAddOrUpdateParams, sessionRoomIdA);
            arrayList.add(y0VarA.a);
            if (y0VarA.b) {
                Object arrayList2 = linkedHashMap.get(sessionRoomIdA);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(sessionRoomIdA, arrayList2);
                }
                ((List) arrayList2).add(y0VarA.a);
            } else {
                Object arrayList3 = linkedHashMap2.get(sessionRoomIdA);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap2.put(sessionRoomIdA, arrayList3);
                }
                ((List) arrayList3).add(y0VarA.a);
            }
            SessionRoomId sessionRoomId2 = y0VarA.c;
            if (sessionRoomId2 != null && !Intrinsics.areEqual(sessionRoomId2, sessionRoomIdA)) {
                SessionRoomId sessionRoomId3 = y0VarA.c;
                Object arrayList4 = linkedHashMap3.get(sessionRoomId3);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap3.put(sessionRoomId3, arrayList4);
                }
                ((List) arrayList4).add(y0VarA.a);
            }
        }
        for (SessionRoomId sessionRoomId4 : linkedHashMap3.keySet()) {
            List listEmptyList = (List) linkedHashMap3.get(sessionRoomId4);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (Intrinsics.areEqual(sessionRoomId4, this.k)) {
                this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantsRemoved(new CallActiveSessionRoomParticipantsListener.RemovedParams(listEmptyList, a(this.k).values(), this.a));
            }
            this.b.getParticipantsListenerProxy().onCallParticipantsRemoved(new CallParticipantsListener.RemovedParams(sessionRoomId4, listEmptyList));
        }
        for (SessionRoomId sessionRoomId5 : linkedHashMap.keySet()) {
            List listEmptyList2 = (List) linkedHashMap.get(sessionRoomId5);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            if (Intrinsics.areEqual(sessionRoomId5, this.k)) {
                this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantsAdded(new CallActiveSessionRoomParticipantsListener.AddedParams(listEmptyList2, a(this.k).values(), this.a));
            }
            this.b.getParticipantsListenerProxy().onCallParticipantsAdded(new CallParticipantsListener.AddedParams(sessionRoomId5, listEmptyList2));
        }
        for (SessionRoomId sessionRoomId6 : linkedHashMap2.keySet()) {
            List listEmptyList3 = (List) linkedHashMap2.get(sessionRoomId6);
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            a(listEmptyList3, sessionRoomId6);
        }
        return arrayList;
    }

    public final List removeBatch(List participantIds, SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(participantIds, "participantIds");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = participantIds.iterator();
        while (it.hasNext()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) it.next();
            SessionRoomId sessionRoomIdA = sessionRoomId == null ? a(participantId) : sessionRoomId;
            CallParticipant callParticipantA = a(participantId, sessionRoomIdA);
            if (callParticipantA != null) {
                Object arrayList = linkedHashMap.get(sessionRoomIdA);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(sessionRoomIdA, arrayList);
                }
                ((List) arrayList).add(callParticipantA);
            }
        }
        for (SessionRoomId sessionRoomId2 : linkedHashMap.keySet()) {
            List listEmptyList = (List) linkedHashMap.get(sessionRoomId2);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (Intrinsics.areEqual(sessionRoomId2, this.k)) {
                this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantsRemoved(new CallActiveSessionRoomParticipantsListener.RemovedParams(listEmptyList, a(this.k).values(), this.a));
            }
            this.b.getParticipantsListenerProxy().onCallParticipantsRemoved(new CallParticipantsListener.RemovedParams(sessionRoomId2, listEmptyList));
        }
        return CollectionsKt.flatten(linkedHashMap.values());
    }

    public final int size(SessionRoomId room) {
        Intrinsics.checkNotNullParameter(room, "room");
        Map map = (Map) this.f.get(room);
        if (map != null) {
            return map.size();
        }
        return 0;
    }

    public final y0 a(ParticipantAddOrUpdateParams participantAddOrUpdateParams, SessionRoomId sessionRoomId) {
        boolean z;
        SessionRoomId sessionRoomId2;
        CallParticipant participant = getParticipant(participantAddOrUpdateParams.getParticipantId());
        if (participant == null) {
            participant = new CallParticipant(participantAddOrUpdateParams.getParticipantId(), (Peer) participantAddOrUpdateParams.getAcceptedCallPeerUpdate().getValueOrNull(), (MutableMediaOptions) participantAddOrUpdateParams.getMediaOptionsUpdate().getValueOrNull(), (MutableMediaSettings) participantAddOrUpdateParams.getMediaSettingsUpdate().getValueOrNull());
            CallParticipant.ParticipantId participantId = participant.getParticipantId();
            if (participantId != null) {
                HashMap map = this.f;
                Object linkedHashMap = map.get(sessionRoomId);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    map.put(sessionRoomId, linkedHashMap);
                }
                ((Map) linkedHashMap).put(participantId, participant);
                this.g.put(participantId, sessionRoomId);
                long j = participantId.id;
                Set linkedHashSet = (Set) this.h.get(j);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.h.put(j, linkedHashSet);
                }
                linkedHashSet.add(participantId);
            }
            sessionRoomId2 = null;
            z = true;
        } else {
            if (participantAddOrUpdateParams.getAcceptedCallPeerUpdate().hasUpdate()) {
                participant.setCallAccepted((Peer) participantAddOrUpdateParams.getAcceptedCallPeerUpdate().requireValue());
            }
            if (participantAddOrUpdateParams.getMediaOptionsUpdate().hasUpdate()) {
                MutableMediaOptions mutableMediaOptions = (MutableMediaOptions) participantAddOrUpdateParams.getMediaOptionsUpdate().requireValue();
                participant.mediaOptions.setAudioState(mutableMediaOptions.getAudioState());
                participant.mediaOptions.setVideoState(mutableMediaOptions.getVideoState());
                participant.mediaOptions.setScreenshareState(mutableMediaOptions.getScreenshareState());
                participant.mediaOptions.setMovieSharingState(mutableMediaOptions.getMovieSharingState());
            }
            if (participantAddOrUpdateParams.getMediaSettingsUpdate().hasUpdate()) {
                participant.mediaSettings.updateBy((MutableMediaSettings) participantAddOrUpdateParams.getMediaSettingsUpdate().requireValue());
            }
            SessionRoomId sessionRoomId3 = (SessionRoomId) this.g.get(participantAddOrUpdateParams.getParticipantId());
            if (sessionRoomId3 == null) {
                sessionRoomId3 = this.k;
            }
            z = !Intrinsics.areEqual(sessionRoomId3, sessionRoomId);
            if (!Intrinsics.areEqual(sessionRoomId3, sessionRoomId)) {
                a(participantAddOrUpdateParams.getParticipantId(), sessionRoomId3);
                CallParticipant.ParticipantId participantId2 = participant.getParticipantId();
                if (participantId2 != null) {
                    HashMap map2 = this.f;
                    Object linkedHashMap2 = map2.get(sessionRoomId);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        map2.put(sessionRoomId, linkedHashMap2);
                    }
                    ((Map) linkedHashMap2).put(participantId2, participant);
                    this.g.put(participantId2, sessionRoomId);
                    long j2 = participantId2.id;
                    Set linkedHashSet2 = (Set) this.h.get(j2);
                    if (linkedHashSet2 == null) {
                        linkedHashSet2 = new LinkedHashSet();
                        this.h.put(j2, linkedHashSet2);
                    }
                    linkedHashSet2.add(participantId2);
                }
            }
            sessionRoomId2 = sessionRoomId3;
        }
        if (participantAddOrUpdateParams.getParticipantId() == this.i) {
            participant.n = true;
        }
        if (participantAddOrUpdateParams.getRolesUpdate().hasUpdate()) {
            participant.setRoles((List) participantAddOrUpdateParams.getRolesUpdate().requireValue());
        }
        if (participantAddOrUpdateParams.getExternalIdUpdate().hasUpdate()) {
            participant.setExternalId((CallExternalId) participantAddOrUpdateParams.getExternalIdUpdate().requireValue());
        }
        if (participantAddOrUpdateParams.getMoviesUpdate().hasUpdate()) {
            participant.setMovies((List) participantAddOrUpdateParams.getMoviesUpdate().requireValue());
        }
        if (participantAddOrUpdateParams.getCapabilitiesUpdate().hasUpdate()) {
            participant.setCapabilities(((Number) participantAddOrUpdateParams.getCapabilitiesUpdate().requireValue()).intValue());
        }
        if (participantAddOrUpdateParams.getSessionStateUpdate().hasUpdate()) {
            participant.setSessionState((CallParticipant.SessionState) participantAddOrUpdateParams.getSessionStateUpdate().requireValue());
        }
        return new y0(participant, z, sessionRoomId2);
    }

    public final CallParticipant a(CallParticipant.ParticipantId participantId, SessionRoomId sessionRoomId) {
        SessionRoomId sessionRoomId2 = (SessionRoomId) this.g.get(participantId);
        if (sessionRoomId2 == null) {
            return null;
        }
        if (Intrinsics.areEqual(sessionRoomId2, sessionRoomId)) {
            long j = participantId.id;
            Set set = (Set) this.h.get(j);
            if (set != null) {
                set.remove(participantId);
                if (set.isEmpty()) {
                    this.h.remove(j);
                }
            }
            this.g.remove(participantId);
            HashMap map = this.f;
            Object linkedHashMap = map.get(sessionRoomId);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(sessionRoomId, linkedHashMap);
            }
            return (CallParticipant) ((Map) linkedHashMap).remove(participantId);
        }
        this.d.log("CallParticipants", "Tried to remove " + participantId + " from " + sessionRoomId + " but participant is in " + sessionRoomId2);
        return null;
    }

    public final Map a(SessionRoomId sessionRoomId) {
        HashMap map = this.f;
        Object linkedHashMap = map.get(sessionRoomId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(sessionRoomId, linkedHashMap);
        }
        return (Map) linkedHashMap;
    }

    public final void a(List list, SessionRoomId sessionRoomId) {
        if (Intrinsics.areEqual(sessionRoomId, this.k)) {
            Map mapA = a(this.k);
            this.b.getActiveSessionRoomParticipantsListenerProxy().onActiveParticipantsChanged(new CallActiveSessionRoomParticipantsListener.ChangedParams(list, mapA.values(), this.a));
        }
        this.b.getParticipantsListenerProxy().onCallParticipantsChanged(new CallParticipantsListener.ChangedParams(sessionRoomId, list));
    }
}

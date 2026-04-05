package ru.ok.android.webrtc.sessionroom;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.sessionroom.update.CallSessionRoomAddOrUpdateParams;
import ru.ok.android.webrtc.update.ParameterUpdate;

/* JADX INFO: loaded from: classes5.dex */
public final class CallSessionRooms {
    public final CallListenersProxy a;
    public final HashMap b;

    public CallSessionRooms(CallListenersProxy callListenersProxy) {
        Intrinsics.checkNotNullParameter(callListenersProxy, "callListenersProxy");
        this.a = callListenersProxy;
        this.b = new HashMap();
    }

    public final CallSessionRoom addOrUpdate(CallSessionRoomAddOrUpdateParams addOrUpdate) {
        CallSessionRoom callSessionRoom;
        Object objRequireValue;
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(addOrUpdate, "addOrUpdate");
        CallSessionRoom callSessionRoom2 = (CallSessionRoom) this.b.get(addOrUpdate.getId());
        if (callSessionRoom2 == null && addOrUpdate.isImplicitUpdate()) {
            callSessionRoom = null;
        } else {
            SessionRoomId.Room id = addOrUpdate.getId();
            ParameterUpdate name = addOrUpdate.getName();
            if (callSessionRoom2 == null || (objRequireValue = callSessionRoom2.getName()) == null) {
                objRequireValue = "";
            }
            if (name.hasUpdate()) {
                objRequireValue = name.requireValue();
            }
            String str = (String) objRequireValue;
            ParameterUpdate parameterUpdateIsActive = addOrUpdate.isActive();
            Object objValueOf = Boolean.valueOf(callSessionRoom2 != null ? callSessionRoom2.isActive() : false);
            if (parameterUpdateIsActive.hasUpdate()) {
                objValueOf = parameterUpdateIsActive.requireValue();
            }
            boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
            List participantIds = callSessionRoom2 != null ? callSessionRoom2.getParticipantIds() : null;
            List listPlus = (List) addOrUpdate.getParticipantIds().getValueOrNull();
            List listEmptyList = (List) addOrUpdate.getAddParticipantIds().getValueOrNull();
            List list = (List) addOrUpdate.getRemoveParticipantIds().getValueOrNull();
            if (listPlus == null) {
                if (list == null || (setEmptySet = CollectionsKt.toSet(list)) == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                listPlus = participantIds != null ? CollectionsKt.plus((Collection) CollectionsKt.minus(participantIds, setEmptySet), (Iterable) listEmptyList) : CollectionsKt.minus(listEmptyList, setEmptySet);
            }
            ParameterUpdate participantCount = addOrUpdate.getParticipantCount();
            Object objValueOf2 = Integer.valueOf(callSessionRoom2 != null ? callSessionRoom2.getParticipantCount() : 0);
            if (participantCount.hasUpdate()) {
                objValueOf2 = participantCount.requireValue();
            }
            int iIntValue = ((Number) objValueOf2).intValue();
            ParameterUpdate pinnedParticipantId = addOrUpdate.getPinnedParticipantId();
            Object pinnedParticipantId2 = callSessionRoom2 != null ? callSessionRoom2.getPinnedParticipantId() : null;
            if (pinnedParticipantId.hasUpdate()) {
                pinnedParticipantId2 = pinnedParticipantId.requireValue();
            }
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) pinnedParticipantId2;
            ParameterUpdate timeoutMs = addOrUpdate.getTimeoutMs();
            Object timeoutMs2 = callSessionRoom2 != null ? callSessionRoom2.getTimeoutMs() : null;
            if (timeoutMs.hasUpdate()) {
                timeoutMs2 = timeoutMs.requireValue();
            }
            callSessionRoom = new CallSessionRoom(id, str, zBooleanValue, listPlus, iIntValue, participantId, (Long) timeoutMs2);
            this.b.put(callSessionRoom.getId(), callSessionRoom);
        }
        if (callSessionRoom == null) {
            return null;
        }
        this.a.getSessionRoomsListenerProxy().onRoomUpdated(new CallSessionRoomsListener.UpdatedParams(callSessionRoom.getId(), CallSessionRoomKt.toSessionRoom(callSessionRoom)));
        return callSessionRoom;
    }

    public final void clear() {
        Set setKeySet = this.b.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List list = CollectionsKt.toList(setKeySet);
        this.b.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.a.getSessionRoomsListenerProxy().onRoomRemoved(new CallSessionRoomsListener.RemovedParams((SessionRoomId.Room) it.next()));
        }
    }

    public final SessionRoom getSessionRoom(SessionRoomId.Room id) {
        Intrinsics.checkNotNullParameter(id, "id");
        CallSessionRoom callSessionRoom = (CallSessionRoom) this.b.get(id);
        if (callSessionRoom != null) {
            return CallSessionRoomKt.toSessionRoom(callSessionRoom);
        }
        return null;
    }

    public final Set getSessionRoomIds() {
        Set setKeySet = this.b.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return CollectionsKt.toSet(setKeySet);
    }

    public final void remove(SessionRoomId.Room id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.b.remove(id);
        this.a.getSessionRoomsListenerProxy().onRoomRemoved(new CallSessionRoomsListener.RemovedParams(id));
    }
}

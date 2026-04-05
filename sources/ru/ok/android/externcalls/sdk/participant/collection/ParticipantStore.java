package ru.ok.android.externcalls.sdk.participant.collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.local.LocalParticipantId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoom;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: ParticipantStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantStore implements ParticipantCollection {
    private SessionRoom activeRoom;
    private SessionRoomId activeRoomId;
    private final LocalIdMappings localIdMappings;
    private final HashMap localIdToSessionRoomMap;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    private final ConversationParticipant f6me;
    private SessionRoom proposedRoom;
    private SessionRoomId proposedRoomId;
    private final HashMap roomToIdToParticipantMap;

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return CollectionToArray.toArray(this, array);
    }

    public ParticipantStore(ConversationParticipant initialMe, LocalIdMappings localIdMappings) {
        Intrinsics.checkNotNullParameter(initialMe, "initialMe");
        Intrinsics.checkNotNullParameter(localIdMappings, "localIdMappings");
        this.localIdMappings = localIdMappings;
        this.roomToIdToParticipantMap = new HashMap();
        this.localIdToSessionRoomMap = new HashMap();
        this.activeRoomId = SessionRoomId.MainCall.INSTANCE;
        this.f6me = initialMe;
        updateMe(initialMe);
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public final SessionRoom getActiveRoom() {
        return this.activeRoom;
    }

    public final SessionRoom getProposedRoom() {
        return this.proposedRoom;
    }

    public final SessionRoomId getActiveRoomId() {
        return this.activeRoomId;
    }

    private final void setActiveRoomId(SessionRoomId sessionRoomId) {
        if (Intrinsics.areEqual(this.activeRoomId, sessionRoomId)) {
            return;
        }
        SessionRoomId sessionRoomId2 = this.activeRoomId;
        this.activeRoomId = sessionRoomId;
        onActiveRoomChanged(sessionRoomId2, sessionRoomId);
    }

    public final SessionRoomId getProposedRoomId() {
        return this.proposedRoomId;
    }

    public Collection getParticipants() {
        return getParticipants(this.activeRoomId);
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public ConversationParticipant getMe() {
        return this.f6me;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return getParticipants().iterator();
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public ConversationParticipant getParticipantById(ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LocalParticipantId localId = this.localIdMappings.getLocalId(id);
        if (localId == null) {
            return null;
        }
        return getByLocal(localId);
    }

    public int getSize() {
        return getParticipants().size();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return getParticipants().isEmpty();
    }

    public final void updateMe(ConversationParticipant me2) {
        Intrinsics.checkNotNullParameter(me2, "me");
        add(me2, this.activeRoomId);
    }

    public final void addToActiveSessionRoom(ConversationParticipant participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        add(participant, this.activeRoomId);
    }

    public final void add(ConversationParticipant participant, SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
        this.localIdMappings.addMappings(participant);
        LinkedHashMap sessionRoomParticipantsMap = getSessionRoomParticipantsMap(sessionRoomId);
        LocalParticipantId localParticipantIdExt = ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant);
        Intrinsics.checkNotNullExpressionValue(localParticipantIdExt, "<get-localParticipantIdExt>(...)");
        sessionRoomParticipantsMap.put(localParticipantIdExt, participant);
        HashMap map = this.localIdToSessionRoomMap;
        LocalParticipantId localParticipantIdExt2 = ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant);
        Intrinsics.checkNotNullExpressionValue(localParticipantIdExt2, "<get-localParticipantIdExt>(...)");
        map.put(localParticipantIdExt2, sessionRoomId);
    }

    public ConversationParticipant getByInternal(CallParticipant.ParticipantId internalId) {
        Intrinsics.checkNotNullParameter(internalId, "internalId");
        LocalParticipantId localId = this.localIdMappings.getLocalId(internalId);
        if (localId == null) {
            return null;
        }
        return getByLocal(localId);
    }

    public final void removeByExternal(ParticipantId externalId) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        LocalParticipantId localId = this.localIdMappings.getLocalId(externalId);
        if (localId == null) {
            return;
        }
        removeByLocalId(localId);
    }

    public final void removeByInternal(CallParticipant.ParticipantId internalId) {
        Intrinsics.checkNotNullParameter(internalId, "internalId");
        LocalParticipantId localId = this.localIdMappings.getLocalId(internalId);
        if (localId == null) {
            return;
        }
        removeByLocalId(localId);
    }

    public final void removeByInternal(Collection internalIdsSet) {
        Intrinsics.checkNotNullParameter(internalIdsSet, "internalIdsSet");
        Iterator it = internalIdsSet.iterator();
        while (it.hasNext()) {
            removeByInternal((CallParticipant.ParticipantId) it.next());
        }
    }

    public final Collection getParticipants(SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
        Collection collectionValues = getSessionRoomParticipantsMap(sessionRoomId).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    public final Map getRoomToParticipantsMap() {
        return this.roomToIdToParticipantMap;
    }

    public final SessionRoomId getParticipantRoomId(ConversationParticipant participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        return (SessionRoomId) this.localIdToSessionRoomMap.get(ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant));
    }

    public final void setActiveSessionRoom(SessionRoomId id, SessionRoom sessionRoom) {
        Intrinsics.checkNotNullParameter(id, "id");
        setActiveRoomId(id);
        this.activeRoom = sessionRoom;
    }

    public final void setProposedSessionRoom(SessionRoomId id, SessionRoom sessionRoom) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.proposedRoomId = id;
        this.proposedRoom = sessionRoom;
    }

    public final void maybeUpdateRoom(SessionRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        if (Intrinsics.areEqual(this.activeRoomId, room.getId())) {
            this.activeRoom = room;
        }
        if (Intrinsics.areEqual(this.proposedRoomId, room.getId())) {
            this.proposedRoom = room;
        }
    }

    private final void onActiveRoomChanged(SessionRoomId sessionRoomId, SessionRoomId sessionRoomId2) {
        ConversationParticipant me2;
        if (Intrinsics.areEqual(sessionRoomId, sessionRoomId2) || (me2 = getMe()) == null) {
            return;
        }
        LocalParticipantId localParticipantIdExt = ConversationParticipantExtensionsKt.getLocalParticipantIdExt(me2);
        Intrinsics.checkNotNullExpressionValue(localParticipantIdExt, "<get-localParticipantIdExt>(...)");
        removeByLocalId(localParticipantIdExt);
        add(me2, sessionRoomId2);
    }

    private final ConversationParticipant getByLocal(LocalParticipantId localParticipantId) {
        LinkedHashMap linkedHashMap;
        SessionRoomId sessionRoomId = (SessionRoomId) this.localIdToSessionRoomMap.get(localParticipantId);
        if (sessionRoomId == null || (linkedHashMap = (LinkedHashMap) this.roomToIdToParticipantMap.get(sessionRoomId)) == null) {
            return null;
        }
        return (ConversationParticipant) linkedHashMap.get(localParticipantId);
    }

    private final void removeByLocalId(LocalParticipantId localParticipantId) {
        ConversationParticipant byLocal = getByLocal(localParticipantId);
        if (byLocal != null) {
            this.localIdMappings.removedMappings(byLocal);
        }
        SessionRoomId sessionRoomId = (SessionRoomId) this.localIdToSessionRoomMap.get(localParticipantId);
        if (sessionRoomId == null) {
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.roomToIdToParticipantMap.get(sessionRoomId);
        if (linkedHashMap != null) {
        }
        this.localIdToSessionRoomMap.remove(localParticipantId);
    }

    private final LinkedHashMap getSessionRoomParticipantsMap(SessionRoomId sessionRoomId) {
        HashMap map = this.roomToIdToParticipantMap;
        Object linkedHashMap = map.get(sessionRoomId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(sessionRoomId, linkedHashMap);
        }
        return (LinkedHashMap) linkedHashMap;
    }
}

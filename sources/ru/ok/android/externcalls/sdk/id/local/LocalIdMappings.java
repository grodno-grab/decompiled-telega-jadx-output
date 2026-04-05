package ru.ok.android.externcalls.sdk.id.local;

import android.util.LongSparseArray;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: LocalIdMappings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LocalIdMappings {
    private final HashMap internalToLocalIdMap = new HashMap();
    private final HashMap externalToLocalIdMap = new HashMap();
    private final LongSparseArray internalIdToLocalIdsMap = new LongSparseArray();
    private final HashMap externalIdToLocalIdsMap = new HashMap();

    public final LocalParticipantId getLocalId(CallParticipant.ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return (LocalParticipantId) this.internalToLocalIdMap.get(id);
    }

    public final LocalParticipantId getLocalId(ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return (LocalParticipantId) this.externalToLocalIdMap.get(id);
    }

    public final void addMappings(ConversationParticipant participant) {
        CallParticipant.ParticipantId participantId;
        Intrinsics.checkNotNullParameter(participant, "participant");
        LocalParticipantId localParticipantIdExt = ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant);
        CallParticipant callParticipant = participant.getCallParticipant();
        if (callParticipant != null && (participantId = callParticipant.getParticipantId()) != null) {
            HashMap map = this.internalToLocalIdMap;
            Intrinsics.checkNotNull(localParticipantIdExt);
            map.put(participantId, localParticipantIdExt);
            long j = participantId.id;
            Set linkedHashSet = (Set) this.internalIdToLocalIdsMap.get(j);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this.internalIdToLocalIdsMap.put(j, linkedHashSet);
            }
            linkedHashSet.add(localParticipantIdExt);
        }
        ParticipantId externalId = participant.getExternalId();
        if (externalId != null) {
            HashMap map2 = this.externalToLocalIdMap;
            Intrinsics.checkNotNull(localParticipantIdExt);
            map2.put(externalId, localParticipantIdExt);
            HashMap map3 = this.externalIdToLocalIdsMap;
            String id = externalId.id;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            Object linkedHashSet2 = map3.get(id);
            if (linkedHashSet2 == null) {
                linkedHashSet2 = new LinkedHashSet();
                map3.put(id, linkedHashSet2);
            }
            ((Set) linkedHashSet2).add(localParticipantIdExt);
        }
    }

    public final void removedMappings(ConversationParticipant participant) {
        CallParticipant.ParticipantId participantId;
        Intrinsics.checkNotNullParameter(participant, "participant");
        LocalParticipantId localParticipantIdExt = ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant);
        CallParticipant callParticipant = participant.getCallParticipant();
        if (callParticipant != null && (participantId = callParticipant.getParticipantId()) != null) {
            this.internalToLocalIdMap.remove(participantId);
            long j = participantId.id;
            Set set = (Set) this.internalIdToLocalIdsMap.get(j);
            if (set != null) {
                Intrinsics.checkNotNull(set);
                set.remove(localParticipantIdExt);
                if (set.isEmpty()) {
                    this.internalIdToLocalIdsMap.remove(j);
                }
            }
        }
        ParticipantId externalId = participant.getExternalId();
        if (externalId != null) {
            this.externalToLocalIdMap.remove(externalId);
            String id = externalId.id;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            Set set2 = (Set) this.externalIdToLocalIdsMap.get(id);
            if (set2 != null) {
                set2.remove(localParticipantIdExt);
                if (set2.isEmpty()) {
                    this.externalIdToLocalIdsMap.remove(id);
                }
            }
        }
    }

    public final void deAnonymizeMapping(ParticipantId oldExternalId, ConversationParticipant participant) {
        Intrinsics.checkNotNullParameter(oldExternalId, "oldExternalId");
        Intrinsics.checkNotNullParameter(participant, "participant");
        this.externalToLocalIdMap.remove(oldExternalId);
        this.externalIdToLocalIdsMap.remove(oldExternalId.id);
        addMappings(participant);
    }
}

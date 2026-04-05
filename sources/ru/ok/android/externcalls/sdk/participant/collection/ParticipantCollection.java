package ru.ok.android.externcalls.sdk.participant.collection;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* JADX INFO: compiled from: ParticipantCollection.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ParticipantCollection extends Collection, KMappedMarker {
    ConversationParticipant getMe();

    ConversationParticipant getParticipantById(ParticipantId participantId);

    @Override // java.util.Collection
    /* bridge */ default boolean contains(Object obj) {
        if (obj instanceof ConversationParticipant) {
            return contains((ConversationParticipant) obj);
        }
        return false;
    }

    default ConversationParticipant getByExternal(ParticipantId externalId) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        return getParticipantById(externalId);
    }

    default ConversationParticipant get(ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return getParticipantById(id);
    }

    default boolean contains(ParticipantId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return getParticipantById(id) != null;
    }

    default boolean contains(ConversationParticipant element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ParticipantId externalId = element.getExternalId();
        Intrinsics.checkNotNullExpressionValue(externalId, "getExternalId(...)");
        return contains(externalId);
    }

    @Override // java.util.Collection
    default boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ParticipantId externalId = ((ConversationParticipant) it.next()).getExternalId();
            Intrinsics.checkNotNullExpressionValue(externalId, "getExternalId(...)");
            if (!contains(externalId)) {
                return false;
            }
        }
        return true;
    }
}

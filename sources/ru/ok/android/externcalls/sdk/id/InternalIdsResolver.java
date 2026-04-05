package ru.ok.android.externcalls.sdk.id;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.mapping.IdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.MappingContext;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public class InternalIdsResolver {
    private final IdMappingWrapper idMappingWrapper;
    private final LocalIdMappings localIdMappings;
    private final IdsMapper mapper;
    private final ParticipantPrivateStateModifier stateModifier;
    private final ParticipantStore store;

    public interface ParticipantPrivateStateModifier {
        void setInternalId(ConversationParticipant conversationParticipant, CallParticipant.ParticipantId participantId);
    }

    public InternalIdsResolver(ParticipantStore participantStore, IdMappingWrapper idMappingWrapper, ParticipantPrivateStateModifier participantPrivateStateModifier, LocalIdMappings localIdMappings, IdsMapper idsMapper) {
        this.idMappingWrapper = idMappingWrapper;
        this.store = participantStore;
        this.stateModifier = participantPrivateStateModifier;
        this.localIdMappings = localIdMappings;
        this.mapper = idsMapper;
    }

    public Single resolveIdsAndGetFailed(final MappingContext mappingContext) {
        return Single.fromCallable(new Callable() { // from class: ru.ok.android.externcalls.sdk.id.InternalIdsResolver$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$resolveIdsAndGetFailed$0(mappingContext);
            }
        }).subscribeOn(Schedulers.io());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Set lambda$resolveIdsAndGetFailed$0(MappingContext mappingContext) {
        List resolutionCandidates = getResolutionCandidates();
        if (resolutionCandidates.isEmpty()) {
            return Collections.emptySet();
        }
        applyInternalIds(this.mapper.map(resolutionCandidates, mappingContext));
        HashSet hashSet = new HashSet(getResolutionCandidates());
        HashSet hashSet2 = new HashSet(resolutionCandidates);
        hashSet2.retainAll(hashSet);
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            this.store.removeByExternal((ParticipantId) it.next());
        }
        return hashSet2;
    }

    private List getResolutionCandidates() {
        ArrayList arrayList = new ArrayList();
        for (ConversationParticipant conversationParticipant : this.store) {
            if (ConversationParticipantExtensionsKt.getInternalIdExt(conversationParticipant) == null) {
                arrayList.add(conversationParticipant.getExternalId());
            }
        }
        return arrayList;
    }

    private void applyInternalIds(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getValue();
            ParticipantId participantId2 = (ParticipantId) entry.getKey();
            ConversationParticipant byExternal = this.store.getByExternal(participantId2);
            this.idMappingWrapper.addMapping(participantId2, participantId);
            if (byExternal != null) {
                this.stateModifier.setInternalId(byExternal, participantId);
                this.localIdMappings.addMappings(byExternal);
            }
        }
    }
}

package ru.ok.android.externcalls.sdk.id;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.functions.Action;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.mapping.IdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.MappingContext;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public class ExternalIdsResolver {
    private final ExtraResolver extraResolver;
    private final IdMappingWrapper idMappingWrapper;
    private final IdsMapper idsMapper;
    private final LocalIdMappings localIdMappings;
    private final ParticipantPrivateStateModifier participantPrivateStateModifier;
    private final ParticipantStore store;

    public interface ExtraResolver {
        ParticipantId onExternalByInternalResolution(ConversationParticipant conversationParticipant);
    }

    public interface ParticipantPrivateStateModifier {
        void setExternalId(ConversationParticipant conversationParticipant, ParticipantId participantId);
    }

    public ExternalIdsResolver(ParticipantStore participantStore, IdMappingWrapper idMappingWrapper, ExtraResolver extraResolver, ParticipantPrivateStateModifier participantPrivateStateModifier, LocalIdMappings localIdMappings, IdsMapper idsMapper) {
        this.store = participantStore;
        this.idMappingWrapper = idMappingWrapper;
        this.extraResolver = extraResolver;
        this.participantPrivateStateModifier = participantPrivateStateModifier;
        this.localIdMappings = localIdMappings;
        this.idsMapper = idsMapper;
    }

    public Completable resolveIds(final List list, final MappingContext mappingContext) {
        if (list.isEmpty()) {
            return Completable.complete();
        }
        return Completable.fromAction(new Action() { // from class: ru.ok.android.externcalls.sdk.id.ExternalIdsResolver$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.functions.Action
            public final void run() {
                this.f$0.lambda$resolveIds$0(list, mappingContext);
            }
        }).subscribeOn(Schedulers.io());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveIds$0(List list, MappingContext mappingContext) {
        applyExternals(this.idsMapper.map(list, mappingContext));
    }

    public List collectExternalIdResolutionCandidates() {
        ArrayList arrayList = new ArrayList();
        Map roomToParticipantsMap = this.store.getRoomToParticipantsMap();
        Iterator it = roomToParticipantsMap.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) roomToParticipantsMap.get((SessionRoomId) it.next());
            if (map != null) {
                collectExternalIdResolutionCandidatesForSessionRoom(arrayList, map);
            }
        }
        return arrayList;
    }

    private void applyExternals(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getKey();
            ParticipantId participantId2 = (ParticipantId) entry.getValue();
            ConversationParticipant byInternal = this.store.getByInternal(participantId);
            this.idMappingWrapper.addMapping(participantId2, participantId);
            if (byInternal != null) {
                this.localIdMappings.addMappings(byInternal);
                this.participantPrivateStateModifier.setExternalId(byInternal, participantId2);
            }
        }
    }

    private void collectExternalIdResolutionCandidatesForSessionRoom(List list, Map map) {
        for (ConversationParticipant conversationParticipant : map.values()) {
            if (conversationParticipant.getExternalId() == null) {
                ParticipantId participantIdOnExternalByInternalResolution = this.extraResolver.onExternalByInternalResolution(conversationParticipant);
                if (participantIdOnExternalByInternalResolution == null) {
                    list.add(ConversationParticipantExtensionsKt.getInternalIdExt(conversationParticipant));
                } else {
                    this.participantPrivateStateModifier.setExternalId(conversationParticipant, participantIdOnExternalByInternalResolution);
                    this.idMappingWrapper.addMapping(participantIdOnExternalByInternalResolution, ConversationParticipantExtensionsKt.getInternalIdExt(conversationParticipant));
                    this.localIdMappings.addMappings(conversationParticipant);
                }
            }
        }
    }
}

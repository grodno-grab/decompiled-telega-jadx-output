package ru.ok.android.externcalls.sdk;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.local.LocalParticipantId;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: ConversationParticipantExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ConversationParticipantExtensionsKt {
    public static final LocalParticipantId getLocalParticipantIdExt(ConversationParticipant conversationParticipant) {
        Intrinsics.checkNotNullParameter(conversationParticipant, "<this>");
        return conversationParticipant.getLocalParticipantId();
    }

    public static final ConversationParticipant createConversationParticipantFromInternal(CallParticipant.ParticipantId id, IdMappingWrapper idMappingWrapper) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        ConversationParticipant conversationParticipantFromInternal = ConversationParticipant.fromInternal(id, idMappingWrapper);
        Intrinsics.checkNotNullExpressionValue(conversationParticipantFromInternal, "fromInternal(...)");
        return conversationParticipantFromInternal;
    }

    public static final void setCallParticipantExt(ConversationParticipant conversationParticipant, CallParticipant callParticipant, LocalIdMappings localIdMappings) {
        Intrinsics.checkNotNullParameter(conversationParticipant, "<this>");
        Intrinsics.checkNotNullParameter(callParticipant, "callParticipant");
        Intrinsics.checkNotNullParameter(localIdMappings, "localIdMappings");
        conversationParticipant.setCallParticipant(callParticipant, localIdMappings);
    }

    public static final void deAnonymizeExt(ConversationParticipant conversationParticipant, CallParticipant callParticipant, ParticipantId oldParticipantId, ParticipantId deAnonymizeParticipantId, LocalIdMappings localIdMappings) {
        Intrinsics.checkNotNullParameter(conversationParticipant, "<this>");
        Intrinsics.checkNotNullParameter(callParticipant, "callParticipant");
        Intrinsics.checkNotNullParameter(oldParticipantId, "oldParticipantId");
        Intrinsics.checkNotNullParameter(deAnonymizeParticipantId, "deAnonymizeParticipantId");
        Intrinsics.checkNotNullParameter(localIdMappings, "localIdMappings");
        conversationParticipant.deAnonymize(callParticipant, oldParticipantId, deAnonymizeParticipantId, localIdMappings);
    }

    public static final boolean isReportedExt(ConversationParticipant conversationParticipant) {
        Intrinsics.checkNotNullParameter(conversationParticipant, "<this>");
        return conversationParticipant.isReported();
    }

    public static final CallParticipant.ParticipantId getInternalIdExt(ConversationParticipant conversationParticipant) {
        Intrinsics.checkNotNullParameter(conversationParticipant, "<this>");
        return conversationParticipant.getInternalId();
    }
}

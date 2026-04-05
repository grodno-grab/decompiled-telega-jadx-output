package ru.ok.android.externcalls.sdk.chat.message;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;

/* JADX INFO: compiled from: InboundMessageMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InboundMessageMapper {
    public static final InboundMessageMapper INSTANCE = new InboundMessageMapper();

    private InboundMessageMapper() {
    }

    public final InboundMessage fromInternal(ru.ok.android.webrtc.chat.message.InboundMessage inboundMessageInternal, ParticipantStore participantStore) {
        Intrinsics.checkNotNullParameter(inboundMessageInternal, "inboundMessageInternal");
        Intrinsics.checkNotNullParameter(participantStore, "participantStore");
        ConversationParticipant byInternal = participantStore.getByInternal(inboundMessageInternal.getSenderId());
        return new InboundMessage(byInternal != null ? byInternal.getExternalId() : null, inboundMessageInternal.getText(), inboundMessageInternal.isDirect());
    }
}

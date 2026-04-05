package ru.ok.android.externcalls.sdk.chat.message;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* JADX INFO: compiled from: InboundMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InboundMessage {
    private final boolean isDirect;
    private final ParticipantId senderId;
    private final String text;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InboundMessage)) {
            return false;
        }
        InboundMessage inboundMessage = (InboundMessage) obj;
        return Intrinsics.areEqual(this.senderId, inboundMessage.senderId) && Intrinsics.areEqual(this.text, inboundMessage.text) && this.isDirect == inboundMessage.isDirect;
    }

    public int hashCode() {
        ParticipantId participantId = this.senderId;
        return ((((participantId == null ? 0 : participantId.hashCode()) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.isDirect);
    }

    public String toString() {
        return "InboundMessage(senderId=" + this.senderId + ", text=" + this.text + ", isDirect=" + this.isDirect + ")";
    }

    public InboundMessage(ParticipantId participantId, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.senderId = participantId;
        this.text = text;
        this.isDirect = z;
    }
}

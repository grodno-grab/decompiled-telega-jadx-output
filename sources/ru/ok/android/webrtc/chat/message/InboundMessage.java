package ru.ok.android.webrtc.chat.message;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class InboundMessage {
    public final CallParticipant.ParticipantId a;
    public final String b;
    public final boolean c;

    public InboundMessage(CallParticipant.ParticipantId senderId, String text, boolean z) {
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = senderId;
        this.b = text;
        this.c = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InboundMessage)) {
            return false;
        }
        InboundMessage inboundMessage = (InboundMessage) obj;
        return Intrinsics.areEqual(this.a, inboundMessage.a) && Intrinsics.areEqual(this.b, inboundMessage.b) && this.c == inboundMessage.c;
    }

    public final CallParticipant.ParticipantId getSenderId() {
        return this.a;
    }

    public final String getText() {
        return this.b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final boolean isDirect() {
        return this.c;
    }

    public String toString() {
        return "InboundMessage(senderId=" + this.a + ", text=" + this.b + ", isDirect=" + this.c + ")";
    }
}

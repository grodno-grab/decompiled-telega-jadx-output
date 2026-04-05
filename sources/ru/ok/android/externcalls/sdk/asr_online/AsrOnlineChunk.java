package ru.ok.android.externcalls.sdk.asr_online;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.asr_online.data_channels.AsrRecvDataPackage;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: AsrOnlineChunk.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrOnlineChunk {
    public static final Companion Companion = new Companion(null);
    private final ParticipantId participantId;
    private final String text;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrOnlineChunk)) {
            return false;
        }
        AsrOnlineChunk asrOnlineChunk = (AsrOnlineChunk) obj;
        return Intrinsics.areEqual(this.participantId, asrOnlineChunk.participantId) && Intrinsics.areEqual(this.text, asrOnlineChunk.text);
    }

    public int hashCode() {
        ParticipantId participantId = this.participantId;
        return ((participantId == null ? 0 : participantId.hashCode()) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "AsrOnlineChunk(participantId=" + this.participantId + ", text=" + this.text + ")";
    }

    public AsrOnlineChunk(ParticipantId participantId, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.participantId = participantId;
        this.text = text;
    }

    /* JADX INFO: compiled from: AsrOnlineChunk.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AsrOnlineChunk chunkFromPackage$calls_sdk_release(ParticipantStore store, AsrRecvDataPackage asrRecvDataPackage) {
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(asrRecvDataPackage, "asrRecvDataPackage");
            CallParticipant.ParticipantId participantId = asrRecvDataPackage.getParticipantId();
            ConversationParticipant byInternal = participantId != null ? store.getByInternal(participantId) : null;
            return new AsrOnlineChunk(byInternal != null ? byInternal.getExternalId() : null, asrRecvDataPackage.getText());
        }
    }
}

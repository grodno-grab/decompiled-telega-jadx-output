package ru.ok.android.webrtc.signaling.urlsharing;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingUrlSharingInfo {
    public final CallParticipant.ParticipantId a;
    public final String b;

    public SignalingUrlSharingInfo(CallParticipant.ParticipantId initiator, String url) {
        Intrinsics.checkNotNullParameter(initiator, "initiator");
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = initiator;
        this.b = url;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignalingUrlSharingInfo)) {
            return false;
        }
        SignalingUrlSharingInfo signalingUrlSharingInfo = (SignalingUrlSharingInfo) obj;
        return Intrinsics.areEqual(this.a, signalingUrlSharingInfo.a) && Intrinsics.areEqual(this.b, signalingUrlSharingInfo.b);
    }

    public final CallParticipant.ParticipantId getInitiator() {
        return this.a;
    }

    public final String getUrl() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return "SignalingUrlSharingInfo(initiator=" + this.a + ", url=" + this.b + ")";
    }
}

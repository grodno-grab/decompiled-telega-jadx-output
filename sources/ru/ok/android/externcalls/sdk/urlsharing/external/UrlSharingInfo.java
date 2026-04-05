package ru.ok.android.externcalls.sdk.urlsharing.external;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* JADX INFO: compiled from: UrlSharingInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingInfo {
    private final ParticipantId initiatorId;
    private final String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlSharingInfo)) {
            return false;
        }
        UrlSharingInfo urlSharingInfo = (UrlSharingInfo) obj;
        return Intrinsics.areEqual(this.url, urlSharingInfo.url) && Intrinsics.areEqual(this.initiatorId, urlSharingInfo.initiatorId);
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        ParticipantId participantId = this.initiatorId;
        return iHashCode + (participantId == null ? 0 : participantId.hashCode());
    }

    public String toString() {
        return "UrlSharingInfo(url=" + this.url + ", initiatorId=" + this.initiatorId + ")";
    }

    public UrlSharingInfo(String url, ParticipantId participantId) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.initiatorId = participantId;
    }
}

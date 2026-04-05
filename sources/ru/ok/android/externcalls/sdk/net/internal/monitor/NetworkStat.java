package ru.ok.android.externcalls.sdk.net.internal.monitor;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NetworkStat {
    private final String activeCandidateType;
    private final Float audioLoss;
    private final Integer rttMs;
    private final Float videoLoss;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkStat)) {
            return false;
        }
        NetworkStat networkStat = (NetworkStat) obj;
        return Intrinsics.areEqual(this.rttMs, networkStat.rttMs) && Intrinsics.areEqual(this.audioLoss, networkStat.audioLoss) && Intrinsics.areEqual(this.videoLoss, networkStat.videoLoss) && Intrinsics.areEqual(this.activeCandidateType, networkStat.activeCandidateType);
    }

    public int hashCode() {
        Integer num = this.rttMs;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.audioLoss;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.videoLoss;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.activeCandidateType;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "NetworkStat(rttMs=" + this.rttMs + ", audioLoss=" + this.audioLoss + ", videoLoss=" + this.videoLoss + ", activeCandidateType=" + this.activeCandidateType + ")";
    }

    public NetworkStat(Integer num, Float f, Float f2, String str) {
        this.rttMs = num;
        this.audioLoss = f;
        this.videoLoss = f2;
        this.activeCandidateType = str;
    }

    public /* synthetic */ NetworkStat(Integer num, Float f, Float f2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : f, (i & 4) != 0 ? null : f2, (i & 8) != 0 ? null : str);
    }

    public final Integer getRttMs() {
        return this.rttMs;
    }

    public final Float getAudioLoss() {
        return this.audioLoss;
    }

    public final Float getVideoLoss() {
        return this.videoLoss;
    }

    public final String getActiveCandidateType() {
        return this.activeCandidateType;
    }
}

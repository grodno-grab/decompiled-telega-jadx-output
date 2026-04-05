package ru.ok.android.externcalls.sdk.stat.p2prelay;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: P2PRelayRequestReason.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class P2PRelayRequestReason {
    private final long threshold;
    private final String trigger;
    private final int violationsCount;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P2PRelayRequestReason)) {
            return false;
        }
        P2PRelayRequestReason p2PRelayRequestReason = (P2PRelayRequestReason) obj;
        return Intrinsics.areEqual(this.trigger, p2PRelayRequestReason.trigger) && this.threshold == p2PRelayRequestReason.threshold && this.violationsCount == p2PRelayRequestReason.violationsCount;
    }

    public int hashCode() {
        return (((this.trigger.hashCode() * 31) + Long.hashCode(this.threshold)) * 31) + Integer.hashCode(this.violationsCount);
    }

    public String toString() {
        return "P2PRelayRequestReason(trigger=" + this.trigger + ", threshold=" + this.threshold + ", violationsCount=" + this.violationsCount + ")";
    }

    public P2PRelayRequestReason(String trigger, long j, int i) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.trigger = trigger;
        this.threshold = j;
        this.violationsCount = i;
    }

    public final String asStatString() {
        return this.trigger + "_" + this.threshold + "_" + this.violationsCount;
    }
}

package ru.ok.android.externcalls.sdk.p2prelay;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: P2PRelaySwitchConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class P2PRelaySwitchConfig {
    private final Long rttMs;
    private final int rttViolationCount;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P2PRelaySwitchConfig)) {
            return false;
        }
        P2PRelaySwitchConfig p2PRelaySwitchConfig = (P2PRelaySwitchConfig) obj;
        return Intrinsics.areEqual(this.rttMs, p2PRelaySwitchConfig.rttMs) && this.rttViolationCount == p2PRelaySwitchConfig.rttViolationCount;
    }

    public int hashCode() {
        Long l = this.rttMs;
        return ((l == null ? 0 : l.hashCode()) * 31) + Integer.hashCode(this.rttViolationCount);
    }

    public String toString() {
        return "P2PRelaySwitchConfig(rttMs=" + this.rttMs + ", rttViolationCount=" + this.rttViolationCount + ")";
    }

    public P2PRelaySwitchConfig(Long l, int i) {
        this.rttMs = l;
        this.rttViolationCount = i;
    }

    public /* synthetic */ P2PRelaySwitchConfig(Long l, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? 1 : i);
    }

    public final Long getRttMs() {
        return this.rttMs;
    }

    public final int getRttViolationCount() {
        return this.rttViolationCount;
    }
}

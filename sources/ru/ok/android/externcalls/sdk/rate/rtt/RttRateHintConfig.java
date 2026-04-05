package ru.ok.android.externcalls.sdk.rate.rtt;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RttRateHintConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RttRateHintConfig {
    public static final Companion Companion = new Companion(null);
    private final int highRttCount;
    private final Long rttMs;

    /* JADX WARN: Multi-variable type inference failed */
    public RttRateHintConfig() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RttRateHintConfig)) {
            return false;
        }
        RttRateHintConfig rttRateHintConfig = (RttRateHintConfig) obj;
        return Intrinsics.areEqual(this.rttMs, rttRateHintConfig.rttMs) && this.highRttCount == rttRateHintConfig.highRttCount;
    }

    public int hashCode() {
        Long l = this.rttMs;
        return ((l == null ? 0 : l.hashCode()) * 31) + Integer.hashCode(this.highRttCount);
    }

    public String toString() {
        return "RttRateHintConfig(rttMs=" + this.rttMs + ", highRttCount=" + this.highRttCount + ")";
    }

    public RttRateHintConfig(Long l, int i) {
        this.rttMs = l;
        this.highRttCount = i;
    }

    public /* synthetic */ RttRateHintConfig(Long l, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? 1 : i);
    }

    public final Long getRttMs() {
        return this.rttMs;
    }

    public final int getHighRttCount() {
        return this.highRttCount;
    }

    public final boolean isNotEmpty() {
        return this.rttMs != null;
    }

    /* JADX INFO: compiled from: RttRateHintConfig.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

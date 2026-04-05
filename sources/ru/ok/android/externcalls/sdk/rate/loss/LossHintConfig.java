package ru.ok.android.externcalls.sdk.rate.loss;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LossHintConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LossHintConfig {
    public static final Companion Companion = new Companion(null);
    private final Long audioLoss;
    private final int audioLossCount;
    private final Long videoLoss;
    private final int videoLossCount;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LossHintConfig)) {
            return false;
        }
        LossHintConfig lossHintConfig = (LossHintConfig) obj;
        return Intrinsics.areEqual(this.audioLoss, lossHintConfig.audioLoss) && Intrinsics.areEqual(this.videoLoss, lossHintConfig.videoLoss) && this.audioLossCount == lossHintConfig.audioLossCount && this.videoLossCount == lossHintConfig.videoLossCount;
    }

    public int hashCode() {
        Long l = this.audioLoss;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.videoLoss;
        return ((((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31) + Integer.hashCode(this.audioLossCount)) * 31) + Integer.hashCode(this.videoLossCount);
    }

    public String toString() {
        return "LossHintConfig(audioLoss=" + this.audioLoss + ", videoLoss=" + this.videoLoss + ", audioLossCount=" + this.audioLossCount + ", videoLossCount=" + this.videoLossCount + ")";
    }

    public LossHintConfig(Long l, Long l2, int i, int i2) {
        this.audioLoss = l;
        this.videoLoss = l2;
        this.audioLossCount = i;
        this.videoLossCount = i2;
    }

    public /* synthetic */ LossHintConfig(Long l, Long l2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : l, (i3 & 2) != 0 ? null : l2, (i3 & 4) != 0 ? 1 : i, (i3 & 8) != 0 ? 1 : i2);
    }

    public final Long getAudioLoss() {
        return this.audioLoss;
    }

    public final Long getVideoLoss() {
        return this.videoLoss;
    }

    public final int getAudioLossCount() {
        return this.audioLossCount;
    }

    public final int getVideoLossCount() {
        return this.videoLossCount;
    }

    public final boolean isNotEmpty() {
        return (this.audioLoss == null && this.videoLoss == null) ? false : true;
    }

    /* JADX INFO: compiled from: LossHintConfig.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

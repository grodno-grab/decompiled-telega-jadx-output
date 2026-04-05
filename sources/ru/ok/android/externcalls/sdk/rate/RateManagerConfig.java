package ru.ok.android.externcalls.sdk.rate;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.rate.connection.CandidateTypeHintConfig;
import ru.ok.android.externcalls.sdk.rate.loss.LossHintConfig;
import ru.ok.android.externcalls.sdk.rate.rtt.RttRateHintConfig;

/* JADX INFO: compiled from: RateManagerConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RateManagerConfig {
    private final CandidateTypeHintConfig directCandidateTypeHintConfig;
    private final LossHintConfig lossHintConfig;
    private final RttRateHintConfig rttRateHintConfig;
    private final CandidateTypeHintConfig serverCandidateTypeHintConfig;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateManagerConfig)) {
            return false;
        }
        RateManagerConfig rateManagerConfig = (RateManagerConfig) obj;
        return Intrinsics.areEqual(this.rttRateHintConfig, rateManagerConfig.rttRateHintConfig) && Intrinsics.areEqual(this.lossHintConfig, rateManagerConfig.lossHintConfig) && Intrinsics.areEqual(this.directCandidateTypeHintConfig, rateManagerConfig.directCandidateTypeHintConfig) && Intrinsics.areEqual(this.serverCandidateTypeHintConfig, rateManagerConfig.serverCandidateTypeHintConfig);
    }

    public int hashCode() {
        return (((((this.rttRateHintConfig.hashCode() * 31) + this.lossHintConfig.hashCode()) * 31) + this.directCandidateTypeHintConfig.hashCode()) * 31) + this.serverCandidateTypeHintConfig.hashCode();
    }

    public String toString() {
        return "RateManagerConfig(rttRateHintConfig=" + this.rttRateHintConfig + ", lossHintConfig=" + this.lossHintConfig + ", directCandidateTypeHintConfig=" + this.directCandidateTypeHintConfig + ", serverCandidateTypeHintConfig=" + this.serverCandidateTypeHintConfig + ")";
    }

    public RateManagerConfig(RttRateHintConfig rttRateHintConfig, LossHintConfig lossHintConfig, CandidateTypeHintConfig directCandidateTypeHintConfig, CandidateTypeHintConfig serverCandidateTypeHintConfig) {
        Intrinsics.checkNotNullParameter(rttRateHintConfig, "rttRateHintConfig");
        Intrinsics.checkNotNullParameter(lossHintConfig, "lossHintConfig");
        Intrinsics.checkNotNullParameter(directCandidateTypeHintConfig, "directCandidateTypeHintConfig");
        Intrinsics.checkNotNullParameter(serverCandidateTypeHintConfig, "serverCandidateTypeHintConfig");
        this.rttRateHintConfig = rttRateHintConfig;
        this.lossHintConfig = lossHintConfig;
        this.directCandidateTypeHintConfig = directCandidateTypeHintConfig;
        this.serverCandidateTypeHintConfig = serverCandidateTypeHintConfig;
    }

    public /* synthetic */ RateManagerConfig(RttRateHintConfig rttRateHintConfig, LossHintConfig lossHintConfig, CandidateTypeHintConfig candidateTypeHintConfig, CandidateTypeHintConfig candidateTypeHintConfig2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new RttRateHintConfig(null, 0, 3, null) : rttRateHintConfig, (i & 2) != 0 ? new LossHintConfig(null, null, 0, 0, 15, null) : lossHintConfig, (i & 4) != 0 ? new CandidateTypeHintConfig(null, 1, null) : candidateTypeHintConfig, (i & 8) != 0 ? new CandidateTypeHintConfig(null, 1, null) : candidateTypeHintConfig2);
    }

    public final RttRateHintConfig getRttRateHintConfig() {
        return this.rttRateHintConfig;
    }

    public final LossHintConfig getLossHintConfig() {
        return this.lossHintConfig;
    }

    public final CandidateTypeHintConfig getDirectCandidateTypeHintConfig() {
        return this.directCandidateTypeHintConfig;
    }

    public final CandidateTypeHintConfig getServerCandidateTypeHintConfig() {
        return this.serverCandidateTypeHintConfig;
    }
}

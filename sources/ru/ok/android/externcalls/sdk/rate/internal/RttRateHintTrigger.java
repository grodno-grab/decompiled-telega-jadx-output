package ru.ok.android.externcalls.sdk.rate.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.net.internal.monitor.NetworkStat;
import ru.ok.android.externcalls.sdk.rate.RateHint;
import ru.ok.android.externcalls.sdk.rate.rtt.RttRateHintConfig;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: RttRateHintTrigger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RttRateHintTrigger {
    private static final Companion Companion = new Companion(null);
    private final RateHintCollection collection;
    private final RttRateHintConfig config;
    private int highRttCount;
    private final RTCLog log;
    private boolean wasReported;

    public RttRateHintTrigger(RTCLog log, RttRateHintConfig config, RateHintCollection collection) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.log = log;
        this.config = config;
        this.collection = collection;
    }

    public void onNetworkStat(NetworkStat stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        Integer rttMs = stat.getRttMs();
        int iIntValue = rttMs != null ? rttMs.intValue() : 0;
        if (this.wasReported || this.config.getRttMs() == null) {
            return;
        }
        this.log.log("RateManager", "measured rtt: " + iIntValue);
        if (iIntValue >= this.config.getRttMs().longValue()) {
            this.highRttCount++;
        } else {
            this.highRttCount = 0;
        }
        if (this.highRttCount >= this.config.getHighRttCount()) {
            this.collection.addRateHint(new RateHint("rtt_" + this.config.getRttMs()));
            this.wasReported = true;
        }
    }

    /* JADX INFO: compiled from: RttRateHintTrigger.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

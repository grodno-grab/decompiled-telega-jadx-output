package ru.ok.android.externcalls.sdk.rate.internal;

import android.os.SystemClock;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.net.internal.monitor.NetworkStat;
import ru.ok.android.externcalls.sdk.rate.RateHint;
import ru.ok.android.externcalls.sdk.rate.connection.CandidateTypeHintConfig;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: CandidateTypeHintTrigger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CandidateTypeHintTrigger {
    private static final Companion Companion = new Companion(null);
    private final RateHintCollection collection;
    private final CandidateTypeHintConfig config;
    private String currentCandidateType;
    private long firstMetCurrentCandidateType;
    private final RTCLog log;
    private final String topology;
    private final Set wasReported;

    public CandidateTypeHintTrigger(RTCLog log, CandidateTypeHintConfig config, RateHintCollection collection, String topology) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(topology, "topology");
        this.log = log;
        this.config = config;
        this.collection = collection;
        this.topology = topology;
        this.wasReported = new LinkedHashSet();
    }

    public void onNetworkStat(NetworkStat stat) {
        Long l;
        Intrinsics.checkNotNullParameter(stat, "stat");
        String activeCandidateType = stat.getActiveCandidateType();
        if (activeCandidateType == null || this.config.isEmpty() || this.wasReported.contains(activeCandidateType) || (l = (Long) this.config.getLimits().get(activeCandidateType)) == null) {
            return;
        }
        long jLongValue = l.longValue();
        String str = this.currentCandidateType;
        if (str != null && Intrinsics.areEqual(str, activeCandidateType)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.firstMetCurrentCandidateType;
            this.log.log("RateManager", "measured candidate: " + activeCandidateType + ", time: " + jElapsedRealtime + "ms");
            if (jElapsedRealtime >= TimeUnit.SECONDS.toMillis(jLongValue)) {
                this.collection.addRateHint(new RateHint("ct" + this.topology + "_" + activeCandidateType + "_" + jLongValue));
                this.wasReported.add(activeCandidateType);
                return;
            }
            return;
        }
        this.firstMetCurrentCandidateType = SystemClock.elapsedRealtime();
        this.currentCandidateType = activeCandidateType;
    }

    /* JADX INFO: compiled from: CandidateTypeHintTrigger.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

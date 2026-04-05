package ru.ok.android.webrtc.topology;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RTCStatsReport;

/* JADX INFO: loaded from: classes5.dex */
public interface StatsCallback {

    public static final class Stats {
        public final RTCStatsReport a;

        public Stats(RTCStatsReport report) {
            Intrinsics.checkNotNullParameter(report, "report");
            this.a = report;
        }

        public final RTCStatsReport getReport() {
            return this.a;
        }
    }

    void onStatsReady(Stats stats);
}

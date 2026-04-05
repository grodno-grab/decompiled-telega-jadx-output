package ru.ok.android.webrtc.stat.call.methods.call_stat;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectionStatistics {
    public final void addStats(EventItemsMap map, CandidatePair activeConnection) {
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(activeConnection, "activeConnection");
        map.set("local_connection_type", activeConnection.localCandidateType);
        map.set("remote_connection_type", activeConnection.remoteCandidateType);
        map.set("local_address", activeConnection.localAddress);
        map.set("remote_address", activeConnection.remoteAddress);
        String key = CallStatMetric.RTT.getKey();
        String str = activeConnection.rtt;
        map.set(key, (str == null || (floatOrNull = StringsKt.toFloatOrNull(str)) == null) ? null : Integer.valueOf(RangesKt.coerceIn((int) floatOrNull.floatValue(), 0, 60000)));
        map.set("transport", activeConnection.transport);
    }
}

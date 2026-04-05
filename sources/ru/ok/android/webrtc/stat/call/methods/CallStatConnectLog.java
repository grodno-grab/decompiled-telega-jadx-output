package ru.ok.android.webrtc.stat.call.methods;

import android.net.ConnectivityManager;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.RTCDeprecatedStat;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.StatsObserver;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class CallStatConnectLog {
    public final CallAnalytics a;
    public final ConnectivityManager b;
    public final TelephonyManager c;
    public final RTCLog d;

    public CallStatConnectLog(CallAnalytics analytics, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, RTCLog exceptionHandler) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        this.a = analytics;
        this.b = connectivityManager;
        this.c = telephonyManager;
        this.d = exceptionHandler;
    }

    public final StatsObserver a(final long j) {
        return new StatsObserver() { // from class: ru.ok.android.webrtc.stat.call.methods.CallStatConnectLog$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.topology.StatsObserver
            public final void onComplete(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, StatsObserver.MediaTrackMapping[] mediaTrackMappingArr, Map map, CallTopology callTopology) {
                CallStatConnectLog.a(this.f$0, j, statsReportArr, statsReportArr2, mediaTrackMappingArr, map, callTopology);
            }
        };
    }

    public final void log(CallTopology topology) {
        Intrinsics.checkNotNullParameter(topology, "topology");
        long iceGatheringStartTime = topology.getIceGatheringStartTime();
        if (iceGatheringStartTime == -1) {
            return;
        }
        topology.getStats(a(SystemClock.elapsedRealtime() - iceGatheringStartTime));
    }

    public static final void a(CallStatConnectLog this$0, long j, StatsReport[] statsReportArr, StatsReport[] statsReportArr2, StatsObserver.MediaTrackMapping[] mediaTrackMappingArr, Map map, CallTopology callTopology) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callTopology, "<anonymous parameter 4>");
        RTCDeprecatedStat rTCDeprecatedStat = new RTCDeprecatedStat(this$0.d, statsReportArr);
        HashMap map2 = new HashMap();
        String conversationId = this$0.a.getStat().conversationId;
        Intrinsics.checkNotNullExpressionValue(conversationId, "conversationId");
        map2.put("vcid", conversationId);
        String str = rTCDeprecatedStat.googCandidatePair_googLocalCandidateType;
        if (str == null) {
            str = "";
        }
        map2.put("local_connection_type", str);
        String str2 = rTCDeprecatedStat.googCandidatePair_googRemoteCandidateType;
        if (str2 == null) {
            str2 = "";
        }
        map2.put("remote_connection_type", str2);
        String str3 = rTCDeprecatedStat.googCandidatePair_googLocalAddress;
        if (str3 == null) {
            str3 = "";
        }
        map2.put("local_address", str3);
        String str4 = rTCDeprecatedStat.googCandidatePair_googRemoteAddress;
        map2.put("remote_address", str4 != null ? str4 : "");
        String networkType = MiscHelper.getNetworkType(this$0.b, this$0.c);
        Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(...)");
        map2.put("network_type", networkType);
        map2.put("stat_time_delta", String.valueOf(j));
        this$0.a.getStat().log(RTCStatistics.COLLECTOR_WEBRTC, "callStatConnect", map2);
    }
}

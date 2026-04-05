package ru.ok.android.webrtc.stat.call.methods;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.analytics.events.SdkIntervalStatEvent;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConnectionStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConversationInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.HardwareUsageStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.IncomingAudioStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.IncomingScreenshareStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.IncomingVideoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.NetworkInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.OutgoingAudioStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.OutgoingVideoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.TopologyStatistics;
import ru.ok.android.webrtc.stat.call.time.CallStatTimeDelta;
import ru.ok.android.webrtc.stat.call.time.TimeDelta;
import ru.ok.android.webrtc.stat.cpu.CpuInfo;
import ru.ok.android.webrtc.stat.cpu.ram.MemoryInfo;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.SsrcUtils;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallStatLog {
    public static final Set o;
    public final CallAnalytics a;
    public final RTCLog b;
    public final TopologyStatistics c;
    public final ConnectionStatistics d;
    public final ConversationInfoStatistics e;
    public final NetworkInfoStatistics f;
    public final TimeProvider g;
    public final TimeDelta h;
    public final IncomingAudioStatistics i;
    public final IncomingVideoStatistics j;
    public final OutgoingVideoStatistics k;
    public final OutgoingAudioStatistics l;
    public final IncomingScreenshareStatistics m;
    public final HardwareUsageStatistics n;

    static {
        CallStatMetric[] callStatMetricArrValues = CallStatMetric.values();
        ArrayList arrayList = new ArrayList(callStatMetricArrValues.length);
        for (CallStatMetric callStatMetric : callStatMetricArrValues) {
            arrayList.add(callStatMetric.getKey());
        }
        o = CollectionsKt.toSet(arrayList);
    }

    public CallStatLog(CallAnalytics analytics, RTCLog logger, TopologyStatistics topologyStatistics, ConnectionStatistics connectionStatistics, ConversationInfoStatistics conversationInfoStatistics, NetworkInfoStatistics networkInfoStatistics, TimeProvider serverTimeProvider) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(topologyStatistics, "topologyStatistics");
        Intrinsics.checkNotNullParameter(connectionStatistics, "connectionStatistics");
        Intrinsics.checkNotNullParameter(conversationInfoStatistics, "conversationInfoStatistics");
        Intrinsics.checkNotNullParameter(networkInfoStatistics, "networkInfoStatistics");
        Intrinsics.checkNotNullParameter(serverTimeProvider, "serverTimeProvider");
        this.a = analytics;
        this.b = logger;
        this.c = topologyStatistics;
        this.d = connectionStatistics;
        this.e = conversationInfoStatistics;
        this.f = networkInfoStatistics;
        this.g = serverTimeProvider;
        this.h = new TimeDelta();
        this.i = new IncomingAudioStatistics();
        this.j = new IncomingVideoStatistics(logger);
        this.k = new OutgoingVideoStatistics();
        this.l = new OutgoingAudioStatistics();
        this.m = new IncomingScreenshareStatistics();
        this.n = new HardwareUsageStatistics();
    }

    public final void logStatReport(RTCStat rtcStat, Map map, boolean z, boolean z2, CpuInfo cpuInfo, MemoryInfo memoryInfo) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        Intrinsics.checkNotNullParameter(cpuInfo, "cpuInfo");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        Long timeDeltaMs = this.h.getTimeDeltaMs();
        if (timeDeltaMs != null) {
            long jLongValue = timeDeltaMs.longValue();
            if (!CallStatTimeDelta.INSTANCE.checkMeasuredTimeInRange(jLongValue)) {
                reset();
                return;
            }
            EventItemsMap eventItemsMap = new EventItemsMap();
            this.e.addStats(eventItemsMap);
            this.f.addStats(eventItemsMap);
            eventItemsMap.set("stat_time_delta", String.valueOf(jLongValue));
            CandidatePair candidatePairFirstActiveConnection = rtcStat.firstActiveConnection();
            if (candidatePairFirstActiveConnection != null) {
                this.d.addStats(eventItemsMap, candidatePairFirstActiveConnection);
                Ssrc.Pack packSplit = SsrcUtils.split(SsrcUtils.ssrcForConnection(rtcStat.ssrcs, candidatePairFirstActiveConnection));
                Intrinsics.checkNotNullExpressionValue(packSplit, "split(...)");
                OutgoingVideoStatistics outgoingVideoStatistics = this.k;
                List outgoingVideo = packSplit.outgoingVideo;
                Intrinsics.checkNotNullExpressionValue(outgoingVideo, "outgoingVideo");
                outgoingVideoStatistics.addOutgoingVideoStatisticsForCallStat(rtcStat, outgoingVideo, z2, eventItemsMap);
                IncomingVideoStatistics incomingVideoStatistics = this.j;
                List incomingVideo = packSplit.incomingVideo;
                Intrinsics.checkNotNullExpressionValue(incomingVideo, "incomingVideo");
                incomingVideoStatistics.addIncomingVideoStatisticsForCallStat(incomingVideo, eventItemsMap);
                OutgoingAudioStatistics outgoingAudioStatistics = this.l;
                List outgoingAudio = packSplit.outgoingAudio;
                Intrinsics.checkNotNullExpressionValue(outgoingAudio, "outgoingAudio");
                outgoingAudioStatistics.addOutgoingAudioStatsForCallStat(z, outgoingAudio, eventItemsMap);
                IncomingAudioStatistics incomingAudioStatistics = this.i;
                List incomingAudio = packSplit.incomingAudio;
                Intrinsics.checkNotNullExpressionValue(incomingAudio, "incomingAudio");
                incomingAudioStatistics.addIncomingAudioStatsForCallStat(incomingAudio, eventItemsMap);
            }
            this.c.addStats(eventItemsMap);
            this.m.addIncomingScreenshareStatisticsForCallStat(map, eventItemsMap);
            this.n.addStats(cpuInfo, memoryInfo, eventItemsMap);
            Long serverTimeMs = this.g.getServerTimeMs();
            if (serverTimeMs != null) {
                eventItemsMap.set("timestamp", serverTimeMs);
                Set setKeySet = eventItemsMap.getItems().keySet();
                if (setKeySet == null || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (o.contains((String) it.next())) {
                            SdkIntervalStatEvent.Builder builder = new SdkIntervalStatEvent.Builder();
                            builder.addAll(eventItemsMap);
                            SdkIntervalStatEvent sdkIntervalStatEventBuild = builder.build();
                            this.b.log("CallStatLog", "callStat: " + sdkIntervalStatEventBuild.getItems());
                            this.a.getAnalyticsSender().send(sdkIntervalStatEventBuild);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void reset() {
        this.i.reset();
        this.j.reset();
        this.l.reset();
        this.k.reset();
        this.m.reset();
    }
}

package ru.ok.android.webrtc.stat.call;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.call.internal.ConnectivityTracker;
import ru.ok.android.webrtc.stat.call.methods.CallParticipantLog;
import ru.ok.android.webrtc.stat.call.methods.CallStatConnectLog;
import ru.ok.android.webrtc.stat.call.methods.CallStatLog;
import ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSender;
import ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSenderImpl;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConnectionStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConversationInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.NetworkInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.TopologyStatistics;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSenderImpl;
import ru.ok.android.webrtc.stat.codec.ActiveEncodersStats;
import ru.ok.android.webrtc.stat.cpu.HardwareInfoPeriodicRetriever;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.topology.CallTopology;

/* JADX INFO: loaded from: classes5.dex */
public final class CallStatisticsLogger implements TopologyChangedListener {
    public static final Companion Companion = new Companion(null);
    public final CallAnalytics a;
    public final TopologyStatistics b;
    public final ConnectionStatistics c;
    public final ConversationInfoStatistics d;
    public final NetworkInfoStatistics e;
    public final CallStatConnectLog f;
    public final CallParticipantLog g;
    public final CallStatLog h;
    public final HardwareInfoPeriodicRetriever i;
    public final CallEventualStatSenderImpl j;
    public final ConnectivityTracker k;
    public final CallBatteryStatSenderImpl l;
    public final ActiveEncodersStats m;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public CallStatisticsLogger(CallAnalytics analytics, TopologyStatistics topologyStatistics, ConnectionStatistics connectionStatistics, ConversationInfoStatistics conversationInfoStatistics, NetworkInfoStatistics networkInfoStatistics, CallStatConnectLog callStatConnectLog, CallParticipantLog callParticipantLog, CallStatLog callStatLog, HardwareInfoPeriodicRetriever hardwareInfoPeriodicRetriever, CallEventualStatSenderImpl callEventualStatSenderAdapter, ConnectivityTracker connectivityTracker, CallBatteryStatSenderImpl callBatteryStatSenderImpl, ActiveEncodersStats activeEncodersStats) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(topologyStatistics, "topologyStatistics");
        Intrinsics.checkNotNullParameter(connectionStatistics, "connectionStatistics");
        Intrinsics.checkNotNullParameter(conversationInfoStatistics, "conversationInfoStatistics");
        Intrinsics.checkNotNullParameter(networkInfoStatistics, "networkInfoStatistics");
        Intrinsics.checkNotNullParameter(callStatConnectLog, "callStatConnectLog");
        Intrinsics.checkNotNullParameter(callParticipantLog, "callParticipantLog");
        Intrinsics.checkNotNullParameter(callStatLog, "callStatLog");
        Intrinsics.checkNotNullParameter(hardwareInfoPeriodicRetriever, "hardwareInfoPeriodicRetriever");
        Intrinsics.checkNotNullParameter(callEventualStatSenderAdapter, "callEventualStatSenderAdapter");
        Intrinsics.checkNotNullParameter(connectivityTracker, "connectivityTracker");
        Intrinsics.checkNotNullParameter(callBatteryStatSenderImpl, "callBatteryStatSenderImpl");
        Intrinsics.checkNotNullParameter(activeEncodersStats, "activeEncodersStats");
        this.a = analytics;
        this.b = topologyStatistics;
        this.c = connectionStatistics;
        this.d = conversationInfoStatistics;
        this.e = networkInfoStatistics;
        this.f = callStatConnectLog;
        this.g = callParticipantLog;
        this.h = callStatLog;
        this.i = hardwareInfoPeriodicRetriever;
        this.j = callEventualStatSenderAdapter;
        this.k = connectivityTracker;
        this.l = callBatteryStatSenderImpl;
        this.m = activeEncodersStats;
        hardwareInfoPeriodicRetriever.start(5000L, 1000L);
    }

    public final ActiveEncodersStats getActiveEncodersStats() {
        return this.m;
    }

    public final CallBatteryStatSender getCallBatteryStatSender() {
        return this.l;
    }

    public final CallEventualStatSender getCallEventualStatSender() {
        return this.j;
    }

    public final void logConnection(CallTopology topology) {
        Intrinsics.checkNotNullParameter(topology, "topology");
        this.f.log(topology);
    }

    public final void logRemoveParticipant(CallParticipant.ParticipantId participantId, CallParticipant callParticipant) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        this.g.logRemoveParticipant(participantId, callParticipant);
    }

    public final void logStatReport(RTCStat rtcStat, Map map, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        if (this.k.isPeerConnectionConnected()) {
            this.h.logStatReport(rtcStat, map, z, z2, this.i.getCpuInfo(), this.i.getMemoryInfo());
        }
    }

    public final void onPeerConnectionConnected(boolean z) {
        this.k.onPeerConnectionConnectedChange(z);
    }

    public final void onRtcStats(RTCStat rtcStat) {
        EventItemsMap eventItemsMap;
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        CandidatePair candidatePairFirstActiveConnection = rtcStat.firstActiveConnection();
        if (candidatePairFirstActiveConnection == null) {
            eventItemsMap = null;
        } else {
            EventItemsMap eventItemsMap2 = new EventItemsMap();
            this.c.addStats(eventItemsMap2, candidatePairFirstActiveConnection);
            this.b.addStats(eventItemsMap2);
            this.d.addStats(eventItemsMap2);
            this.e.addStats(eventItemsMap2);
            eventItemsMap = eventItemsMap2;
        }
        if (eventItemsMap == null) {
            return;
        }
        this.l.onRtcStats(eventItemsMap);
        this.j.onRtcStats(eventItemsMap);
        this.m.onRTCStat(rtcStat);
        this.k.onRtcStats(rtcStat);
    }

    public final void onSignalingConnected(boolean z) {
        this.k.onSignalingConnectedChange(z);
    }

    @Override // ru.ok.android.external.sdk.TopologyChangedListener
    public void onTopologyUpdated(Topology oldTopology, Topology newTopology) {
        Intrinsics.checkNotNullParameter(oldTopology, "oldTopology");
        Intrinsics.checkNotNullParameter(newTopology, "newTopology");
        this.j.onTopologyUpdated(oldTopology, newTopology);
    }

    public final void release() {
        this.a.release();
        this.i.stop();
        getCallEventualStatSender().notifyCallEnded();
    }

    public final void reset() {
        this.h.reset();
        this.g.reset();
    }
}

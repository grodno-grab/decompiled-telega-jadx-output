package ru.ok.android.webrtc.stat.call.methods.eventual;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.m;
import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.analytics.events.SdkMetricStatEvent;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConversationInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.NetworkInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.TopologyStatistics;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallEventualStatSenderImpl implements CallEventualStatSender, TopologyChangedListener {
    public static final List j = CollectionsKt.listOf(CallStatMetric.RTT.getKey());
    public final CallAnalyticsSender a;
    public final TimeProvider b;
    public final TopologyStatistics c;
    public final ConversationInfoStatistics d;
    public final NetworkInfoStatistics e;
    public final RTCLog f;
    public final boolean g;
    public EventItemsMap h;
    public final ArrayList i;

    public CallEventualStatSenderImpl(CallAnalyticsSender analyticsSender, TimeProvider timeProvider, TopologyStatistics topologyStatistics, ConversationInfoStatistics conversationInfoStatistics, NetworkInfoStatistics networkInfoStatistics, RTCLog logger, boolean z) {
        Intrinsics.checkNotNullParameter(analyticsSender, "analyticsSender");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(topologyStatistics, "topologyStatistics");
        Intrinsics.checkNotNullParameter(conversationInfoStatistics, "conversationInfoStatistics");
        Intrinsics.checkNotNullParameter(networkInfoStatistics, "networkInfoStatistics");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = analyticsSender;
        this.b = timeProvider;
        this.c = topologyStatistics;
        this.d = conversationInfoStatistics;
        this.e = networkInfoStatistics;
        this.f = logger;
        this.g = z;
        this.i = new ArrayList();
    }

    public final void a(EventItemsMap eventItemsMap) {
        List<m> list;
        synchronized (this.i) {
            list = CollectionsKt.toList(this.i);
            this.i.clear();
        }
        for (m mVar : list) {
            EventItemsMap eventItemsMap2 = mVar.c;
            eventItemsMap2.addAll(eventItemsMap);
            Long serverTimeMs = mVar.d;
            this.a.send(new SdkMetricStatEvent.Builder(mVar.a, mVar.b).addAll(eventItemsMap2.getItems()).set("timestamp", Long.valueOf((serverTimeMs == null && (serverTimeMs = this.b.getServerTimeMs()) == null) ? this.b.localTimeMs() : serverTimeMs.longValue())).build());
        }
    }

    @Override // ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender
    public void notifyCallEnded() {
        if (this.g) {
            EventItemsMap eventItemsMap = new EventItemsMap();
            this.c.addStats(eventItemsMap);
            this.d.addStats(eventItemsMap);
            this.e.addStats(eventItemsMap);
            a(eventItemsMap);
        }
    }

    public final void onRtcStats(EventItemsMap rtcStat) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        Map mutableMap = MapsKt.toMutableMap(rtcStat.getItems());
        Iterator it = j.iterator();
        while (it.hasNext()) {
            mutableMap.remove((String) it.next());
        }
        EventItemsMap eventItemsMap = new EventItemsMap(mutableMap);
        this.h = eventItemsMap;
        a(eventItemsMap);
    }

    @Override // ru.ok.android.external.sdk.TopologyChangedListener
    public void onTopologyUpdated(Topology oldTopology, Topology newTopology) {
        Intrinsics.checkNotNullParameter(oldTopology, "oldTopology");
        Intrinsics.checkNotNullParameter(newTopology, "newTopology");
        if (this.h == null) {
            EventItemsMap eventItemsMap = new EventItemsMap();
            this.c.addStats(eventItemsMap);
            this.d.addStats(eventItemsMap);
            this.e.addStats(eventItemsMap);
            a(eventItemsMap);
            this.h = eventItemsMap;
        }
    }

    @Override // ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender
    public void send(String name, EventItemValue eventItemValue, EventItemsMap additionalParams) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        this.f.log("CallEventualStatSenderImpl", "Event saved " + name + ", value " + eventItemValue + ", additional " + additionalParams);
        Long serverTimeMs = this.b.getServerTimeMs();
        m mVar = new m(name, eventItemValue, additionalParams, serverTimeMs);
        EventItemsMap eventItemsMap = this.h;
        if (eventItemsMap == null) {
            synchronized (this.i) {
                this.i.add(mVar);
            }
            return;
        }
        additionalParams.addAll(eventItemsMap);
        if (serverTimeMs != null) {
            jLongValue = serverTimeMs.longValue();
        } else {
            Long serverTimeMs2 = this.b.getServerTimeMs();
            jLongValue = serverTimeMs2 != null ? serverTimeMs2.longValue() : this.b.localTimeMs();
        }
        this.a.send(new SdkMetricStatEvent.Builder(name, eventItemValue).addAll(additionalParams.getItems()).set("timestamp", Long.valueOf(jLongValue)).build());
    }
}

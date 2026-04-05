package ru.ok.android.webrtc.stat.listener;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.RTCStatsObserver;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.StatsObserver;

/* JADX INFO: loaded from: classes5.dex */
public final class StatListenerManager$statsReportRunnable$1 implements Runnable {
    public final StatListenerManager$statsReportRunnable$1$statsObserver$1 a;
    public long b;
    public final /* synthetic */ StatListenerManager c;

    /* JADX WARN: Type inference failed for: r0v0, types: [ru.ok.android.webrtc.stat.listener.StatListenerManager$statsReportRunnable$1$statsObserver$1] */
    public StatListenerManager$statsReportRunnable$1(final StatListenerManager statListenerManager) {
        this.c = statListenerManager;
        this.a = new StatsObserver() { // from class: ru.ok.android.webrtc.stat.listener.StatListenerManager$statsReportRunnable$1$statsObserver$1
            public final ArrayList a = new ArrayList();

            @Override // ru.ok.android.webrtc.topology.StatsObserver
            public void onComplete(StatsReport[] reports, StatsReport[] mediaReports, StatsObserver.MediaTrackMapping[] mediaTrackMappings, Map screenshareRecvStatMap, CallTopology topology) {
                Intrinsics.checkNotNullParameter(reports, "reports");
                Intrinsics.checkNotNullParameter(mediaReports, "mediaReports");
                Intrinsics.checkNotNullParameter(mediaTrackMappings, "mediaTrackMappings");
                Intrinsics.checkNotNullParameter(screenshareRecvStatMap, "screenshareRecvStatMap");
                Intrinsics.checkNotNullParameter(topology, "topology");
                StatListenerManager.ExtendedStatsObserver extendedStatsObserver = statListenerManager.e;
                Topology identity = topology.getIdentity();
                Intrinsics.checkNotNullExpressionValue(identity, "getIdentity(...)");
                extendedStatsObserver.handleStatReports(reports, mediaReports, mediaTrackMappings, screenshareRecvStatMap, identity);
                for (RTCStatsObserver rTCStatsObserver : statListenerManager.h) {
                    if (this.b % rTCStatsObserver.shouldCall == 0) {
                        this.a.add(rTCStatsObserver);
                    }
                }
                if (this.a.isEmpty()) {
                    return;
                }
                RTCStat rTCStatFrom = RTCStat.from(reports, statListenerManager.a);
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((RTCStatsObserver) obj).onNewStat(rTCStatFrom, this.b, topology);
                }
                this.a.clear();
            }
        };
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.c.invoke(this.a);
        this.c.g.removeCallbacks(this);
        this.c.g.postDelayed(this, 1000L);
        this.b++;
    }
}

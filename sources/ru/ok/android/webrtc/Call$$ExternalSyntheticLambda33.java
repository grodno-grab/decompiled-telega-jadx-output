package ru.ok.android.webrtc;

import java.util.Map;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;
import ru.ok.android.webrtc.topology.StatsObserver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Call$$ExternalSyntheticLambda33 implements StatListenerManager.ExtendedStatsObserver {
    public final /* synthetic */ Call f$0;

    public /* synthetic */ Call$$ExternalSyntheticLambda33(Call call) {
        this.f$0 = call;
    }

    @Override // ru.ok.android.webrtc.stat.listener.StatListenerManager.ExtendedStatsObserver
    public final void handleStatReports(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, StatsObserver.MediaTrackMapping[] mediaTrackMappingArr, Map map, Topology topology) {
        this.f$0.a(statsReportArr, statsReportArr2, mediaTrackMappingArr, map, topology);
    }
}

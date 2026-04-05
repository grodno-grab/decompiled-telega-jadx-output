package ru.ok.android.webrtc;

import ru.ok.android.webrtc.stat.listener.StatisticsListener;
import ru.ok.android.webrtc.stat.rtc.RTCStat;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements StatisticsListener {
    public final /* synthetic */ Call a;

    public h(Call call) {
        this.a = call;
    }

    @Override // ru.ok.android.webrtc.stat.listener.StatisticsListener
    public final void onStatistics(RTCStat rTCStat) {
        this.a.G0.logStatReport(rTCStat, this.a.g0.getScreenshareRecvStats(), !r1.isMuted(), this.a.isVideoEnabled());
        this.a.G0.onRtcStats(rTCStat);
        this.a.K0.getRtcStatsListenerProxy().onRtcStats(rTCStat);
    }
}

package ru.ok.android.webrtc;

import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.topology.CallTopology;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RTCStatsObserver {
    public final long shouldCall;

    public RTCStatsObserver(long j) {
        this.shouldCall = j;
    }

    public abstract void onNewStat(RTCStat rTCStat, long j, CallTopology callTopology);
}

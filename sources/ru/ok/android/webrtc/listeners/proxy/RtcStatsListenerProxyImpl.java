package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallRtcStatsListener;
import ru.ok.android.webrtc.listeners.collection.RtcStatsListenersCollection;
import ru.ok.android.webrtc.stat.rtc.RTCStat;

/* JADX INFO: loaded from: classes5.dex */
public final class RtcStatsListenerProxyImpl implements RtcStatsListenersCollection, RtcStatsListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.RtcStatsListenersCollection
    public void addRtcStatsListener(CallRtcStatsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallRtcStatsListener
    public void onRtcStats(RTCStat rtcStat) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallRtcStatsListener) it.next()).onRtcStats(rtcStat);
        }
    }
}

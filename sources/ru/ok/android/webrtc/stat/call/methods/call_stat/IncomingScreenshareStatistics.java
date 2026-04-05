package ru.ok.android.webrtc.stat.call.methods.call_stat;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.t1;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.protocol.screenshare.recv.ScreenshareRecvStat;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.stat.utils.LongDeltaStatExt;

/* JADX INFO: loaded from: classes5.dex */
public final class IncomingScreenshareStatistics {
    public final LongDeltaStatExt a = new LongDeltaStatExt();
    public final LongDeltaStatExt b = new LongDeltaStatExt();
    public Set c = SetsKt.emptySet();

    public final void addIncomingScreenshareStatisticsForCallStat(Map map, EventItemsMap map2) {
        t1 t1Var;
        Intrinsics.checkNotNullParameter(map2, "map");
        if (map == null || map.isEmpty()) {
            reset();
            t1Var = null;
        } else {
            Set setKeySet = map.keySet();
            if (!Intrinsics.areEqual(this.c, setKeySet)) {
                reset();
                this.c = setKeySet;
            }
            Iterator it = map.values().iterator();
            int freezeCount = 0;
            while (it.hasNext()) {
                freezeCount += ((ScreenshareRecvStat) it.next()).freeze.getFreezeCount();
            }
            long j = freezeCount;
            Iterator it2 = map.values().iterator();
            long totalFreezeDuration = 0;
            while (it2.hasNext()) {
                totalFreezeDuration += ((ScreenshareRecvStat) it2.next()).freeze.getTotalFreezeDuration();
            }
            t1Var = new t1(this.a.update(Long.valueOf(j)), this.b.update(Long.valueOf(totalFreezeDuration)));
        }
        if (t1Var == null) {
            return;
        }
        map2.set(CallStatMetric.ScreenShareFreezeCount.getKey(), t1Var.a);
        Long l = t1Var.b;
        if (l != null && l.longValue() == 0) {
            return;
        }
        map2.set(CallStatMetric.ScreenShareFreezeDuration.getKey(), t1Var.b);
    }

    public final void reset() {
        this.a.reset();
        this.b.reset();
    }
}

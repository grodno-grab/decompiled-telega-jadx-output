package ru.ok.android.webrtc.stat.call.methods.call_stat;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.utils.LongDeltaStatExt;

/* JADX INFO: loaded from: classes5.dex */
public final class IncomingVideoStatistics {
    public final RTCLog a;
    public final LongDeltaStatExt b;
    public final LongDeltaStatExt c;
    public final LongDeltaStatExt d;
    public final LongDeltaStatExt e;
    public final LongDeltaStatExt f;
    public final HashMap g;
    public final LongDeltaStatExt h;
    public final LongDeltaStatExt i;
    public final LongDeltaStatExt j;
    public final LongDeltaStatExt k;
    public final SsrcsReset l;

    public IncomingVideoStatistics(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
        this.b = new LongDeltaStatExt();
        this.c = new LongDeltaStatExt();
        this.d = new LongDeltaStatExt();
        this.e = new LongDeltaStatExt();
        this.f = new LongDeltaStatExt();
        this.g = new HashMap();
        this.h = new LongDeltaStatExt();
        this.i = new LongDeltaStatExt();
        this.j = new LongDeltaStatExt();
        this.k = new LongDeltaStatExt();
        this.l = new SsrcsReset();
    }

    public static long a(ArrayList arrayList, Function1 function1) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l = (Long) function1.invoke((Ssrc.VideoRecv) obj);
            if (l != null) {
                arrayList2.add(l);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (((Number) obj2).longValue() != -1) {
                arrayList3.add(obj2);
            }
        }
        return CollectionsKt.sumOfLong(arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addIncomingVideoStatisticsForCallStat(java.util.List r20, ru.ok.android.externcalls.analytics.events.EventItemsMap r21) {
        /*
            Method dump skipped, instruction units count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.stat.call.methods.call_stat.IncomingVideoStatistics.addIncomingVideoStatisticsForCallStat(java.util.List, ru.ok.android.externcalls.analytics.events.EventItemsMap):void");
    }

    public final void reset() {
        this.b.reset();
        this.c.reset();
        this.d.reset();
        this.e.reset();
        this.f.reset();
        this.g.clear();
        this.h.reset();
        this.i.reset();
        this.k.reset();
        this.j.reset();
    }
}

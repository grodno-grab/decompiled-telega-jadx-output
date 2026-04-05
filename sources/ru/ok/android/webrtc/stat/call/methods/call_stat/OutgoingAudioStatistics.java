package ru.ok.android.webrtc.stat.call.methods.call_stat;

import ru.ok.android.webrtc.stat.call.methods.loss.LossStat;

/* JADX INFO: loaded from: classes5.dex */
public final class OutgoingAudioStatistics {
    public final LossStat a = new LossStat();
    public final SsrcsReset b = new SsrcsReset();
    public final LossStat c = new LossStat();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addOutgoingAudioStatsForCallStat(boolean r3, java.util.List r4, ru.ok.android.externcalls.analytics.events.EventItemsMap r5) {
        /*
            r2 = this;
            java.lang.String r0 = "outgoingAudios"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            if (r3 != 0) goto L12
            r2.reset()
        L10:
            r4 = r0
            goto L3f
        L12:
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L1c
            r2.reset()
            goto L10
        L1c:
            ru.ok.android.webrtc.stat.call.methods.call_stat.SsrcsReset r3 = r2.b
            boolean r3 = r3.shouldReset(r4)
            if (r3 == 0) goto L27
            r2.reset()
        L27:
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            ru.ok.android.webrtc.stat.rtc.Ssrc$AudioSend r3 = (ru.ok.android.webrtc.stat.rtc.Ssrc.AudioSend) r3
            if (r3 != 0) goto L30
            goto L10
        L30:
            ru.ok.android.webrtc.stat.call.methods.loss.LossStat r4 = r2.a
            java.math.BigInteger r1 = r3.packetsLost
            java.math.BigInteger r3 = r3.packetsSent
            java.lang.Integer r3 = r4.getLoss(r3, r1)
            okcalls.j2 r4 = new okcalls.j2
            r4.<init>(r3)
        L3f:
            ru.ok.android.webrtc.stat.scheme.CallStatMetric r3 = ru.ok.android.webrtc.stat.scheme.CallStatMetric.AudioLoss
            java.lang.String r3 = r3.getKey()
            if (r4 == 0) goto L49
            java.lang.Integer r0 = r4.a
        L49:
            r5.set(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.stat.call.methods.call_stat.OutgoingAudioStatistics.addOutgoingAudioStatsForCallStat(boolean, java.util.List, ru.ok.android.externcalls.analytics.events.EventItemsMap):void");
    }

    public final void reset() {
        this.c.reset();
    }
}

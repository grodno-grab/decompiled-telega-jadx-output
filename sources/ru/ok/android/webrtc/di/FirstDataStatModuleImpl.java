package ru.ok.android.webrtc.di;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okcalls.l1;
import okcalls.m1;
import okcalls.n1;
import okcalls.o1;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.data.FirstDataStat;
import ru.ok.android.webrtc.stat.data.FirstDataStatCallParticipantsListener;
import ru.ok.android.webrtc.stat.data.FirstDataStatProxy;
import ru.ok.android.webrtc.stat.data.IncomingP2PFirstDataStat;
import ru.ok.android.webrtc.stat.data.JoinP2PFirstDataStat;
import ru.ok.android.webrtc.stat.data.OutgoingP2PFirstDataStat;
import ru.ok.android.webrtc.stat.data.ServerTopologyFirstDataStat;
import ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper;
import ru.ok.android.webrtc.utils.TopologyProvider;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class FirstDataStatModuleImpl implements FirstDataStatModule {
    public final TopologyProvider a;
    public final FirstDataStatProxy b;
    public final FirstDataStatCallParticipantsListener c;

    public FirstDataStatModuleImpl(CallEventualStatSender eventualStatSender, WebRTCToInternalStatsMapper webRTCToInternalStatsMapper, TimeProvider timeProvider, boolean z, boolean z2, boolean z3, Function0 meInternalId, TopologyProvider topologyProvider, Function0 getOtherParticipantCount, RTCLog logger) {
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(webRTCToInternalStatsMapper, "webRTCToInternalStatsMapper");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(meInternalId, "meInternalId");
        Intrinsics.checkNotNullParameter(topologyProvider, "topologyProvider");
        Intrinsics.checkNotNullParameter(getOtherParticipantCount, "getOtherParticipantCount");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = topologyProvider;
        this.b = new FirstDataStatProxy(CollectionsKt.listOf((Object[]) new FirstDataStat[]{new ServerTopologyFirstDataStat(z, getOtherParticipantCount, new o1(this), timeProvider, eventualStatSender, logger), new IncomingP2PFirstDataStat(new l1(this), z, z2, timeProvider, eventualStatSender, logger), new OutgoingP2PFirstDataStat(new n1(this), z, z2, timeProvider, eventualStatSender, logger), new JoinP2PFirstDataStat(new m1(this), z, z2, z3, timeProvider, eventualStatSender, logger)}), webRTCToInternalStatsMapper);
        this.c = new FirstDataStatCallParticipantsListener(meInternalId, getFirstDataStat());
    }

    public static final boolean access$isServerTopology(FirstDataStatModuleImpl firstDataStatModuleImpl) {
        return firstDataStatModuleImpl.a.getIdentity() == Topology.SERVER;
    }

    @Override // ru.ok.android.webrtc.di.FirstDataStatModule
    public FirstDataStat getFirstDataStat() {
        return this.b;
    }

    @Override // ru.ok.android.webrtc.di.FirstDataStatModule
    public FirstDataStatCallParticipantsListener getFirstDataStatCallParticipantsListener() {
        return this.c;
    }
}

package ru.ok.android.webrtc.stat.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.scheme.FirstMediaCallType;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ServerTopologyFirstDataStat extends FirstDataStatComponent {
    public final boolean h;
    public final Function0 i;
    public final Function0 j;
    public final String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerTopologyFirstDataStat(boolean z, Function0 getOtherParticipantCount, Function0 isServerTopology, TimeProvider timeProvider, CallEventualStatSender eventualStatSender, RTCLog logger) {
        super(timeProvider, eventualStatSender, logger);
        Intrinsics.checkNotNullParameter(getOtherParticipantCount, "getOtherParticipantCount");
        Intrinsics.checkNotNullParameter(isServerTopology, "isServerTopology");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.h = z;
        this.i = getOtherParticipantCount;
        this.j = isServerTopology;
        this.k = "ServerTopologyFirstDataStat";
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStatComponent
    public String getLogTag() {
        return this.k;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onAnyOtherAccept() {
        if (this.h) {
            trackStart();
            setCallType(FirstMediaCallType.SERVER_CHANGE_TOPOLOGY);
        }
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStatComponent, ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onFirstData(StatsCallback.Stats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        if (((Boolean) this.j.invoke()).booleanValue()) {
            if (((Number) this.i.invoke()).intValue() == 0) {
                setReported(true);
            } else {
                super.onFirstData(stats);
            }
        }
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onMeAccepted() {
        if (this.h) {
            return;
        }
        trackStart();
        setCallType(FirstMediaCallType.SERVER_INCOMING);
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onSignalingConnected() {
        trackStart();
        setCallType(FirstMediaCallType.SERVER_JOIN);
    }
}

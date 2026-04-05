package ru.ok.android.webrtc.stat.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.scheme.FirstMediaCallType;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class OutgoingP2PFirstDataStat extends FirstDataStatComponent {
    public static final Companion Companion = new Companion(null);
    public final Function0 h;
    public final boolean i;
    public final boolean j;
    public final String k;
    public FirstMediaCallType l;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutgoingP2PFirstDataStat(Function0 isServerTopology, boolean z, boolean z2, TimeProvider timeProvider, CallEventualStatSender eventualStatSender, RTCLog logger) {
        super(timeProvider, eventualStatSender, logger);
        Intrinsics.checkNotNullParameter(isServerTopology, "isServerTopology");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.h = isServerTopology;
        this.i = z;
        this.j = z2;
        this.k = "OutgoingP2PFirstDataStat";
        this.l = FirstMediaCallType.DIRECT_OUTGOING;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStatComponent
    public FirstMediaCallType getCallType() {
        return this.l;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStatComponent
    public String getLogTag() {
        return this.k;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onAnyOtherAccept() {
        trackStart();
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStatComponent, ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onFirstData(StatsCallback.Stats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        if (((Boolean) this.h.invoke()).booleanValue() || !this.i || this.j) {
            return;
        }
        super.onFirstData(stats);
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStatComponent
    public void setCallType(FirstMediaCallType firstMediaCallType) {
        Intrinsics.checkNotNullParameter(firstMediaCallType, "<set-?>");
        this.l = firstMediaCallType;
    }
}

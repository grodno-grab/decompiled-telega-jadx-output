package ru.ok.android.externcalls.sdk.net.internal.monitor;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.SsrcUtils;
import ru.ok.android.webrtc.stat.utils.LossCalc;

/* JADX INFO: compiled from: StatMonitorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StatMonitorImpl implements StatMonitor {
    public static final Companion Companion = new Companion(null);
    private final LossCalculator audioLossCalculator;
    private final RTCLog logger;
    private final BehaviorSubject statSubject;
    private final LossCalculator videoLossCalculator;

    public StatMonitorImpl(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.statSubject = behaviorSubjectCreate;
        this.audioLossCalculator = new LossCalculator();
        this.videoLossCalculator = new LossCalculator();
    }

    @Override // ru.ok.android.externcalls.sdk.net.internal.monitor.StatMonitor
    public Observable observeStat() {
        Observable observableHide = this.statSubject.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // ru.ok.android.webrtc.listeners.CallRtcStatsListener
    public void onRtcStats(RTCStat rtcStat) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        NetworkStat networkStatMapToMonitoringStat = mapToMonitoringStat(rtcStat);
        if (networkStatMapToMonitoringStat != null) {
            this.statSubject.onNext(networkStatMapToMonitoringStat);
        }
    }

    private final NetworkStat mapToMonitoringStat(RTCStat rTCStat) {
        Object next;
        Object next2;
        Float floatOrNull;
        CandidatePair candidatePairFirstActiveConnection = rTCStat.firstActiveConnection();
        if (candidatePairFirstActiveConnection == null) {
            return new NetworkStat(null, null, null, null, 15, null);
        }
        String str = candidatePairFirstActiveConnection.rtt;
        Integer numValueOf = (str == null || (floatOrNull = StringsKt.toFloatOrNull(str)) == null) ? null : Integer.valueOf((int) floatOrNull.floatValue());
        List listSsrcForConnection = SsrcUtils.ssrcForConnection(rTCStat.ssrcs, candidatePairFirstActiveConnection);
        Intrinsics.checkNotNullExpressionValue(listSsrcForConnection, "ssrcForConnection(...)");
        LossCalculator lossCalculator = this.audioLossCalculator;
        List list = listSsrcForConnection;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Ssrc ssrc = (Ssrc) next;
            if ((ssrc instanceof Ssrc.AudioSend) && Intrinsics.areEqual(((Ssrc.Send) ssrc).isMediaShare, Boolean.FALSE)) {
                break;
            }
        }
        if (!(next instanceof Ssrc.AudioSend)) {
            next = null;
        }
        Ssrc.AudioSend audioSend = (Ssrc.AudioSend) next;
        Float fCalculateLoss = audioSend == null ? null : lossCalculator.calculateLoss(audioSend.packetsLost, audioSend.packetsSent);
        LossCalculator lossCalculator2 = this.videoLossCalculator;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            Ssrc ssrc2 = (Ssrc) next2;
            if ((ssrc2 instanceof Ssrc.VideoSend) && Intrinsics.areEqual(((Ssrc.Send) ssrc2).isMediaShare, Boolean.FALSE)) {
                break;
            }
        }
        if (!(next2 instanceof Ssrc.VideoSend)) {
            next2 = null;
        }
        Ssrc.VideoSend videoSend = (Ssrc.VideoSend) next2;
        NetworkStat networkStat = new NetworkStat(numValueOf, fCalculateLoss, videoSend != null ? lossCalculator2.calculateLoss(videoSend.packetsLost, videoSend.packetsSent) : null, candidatePairFirstActiveConnection.localCandidateType);
        this.logger.log("StatMonitorImpl", "measured stat: " + networkStat);
        return networkStat;
    }

    /* JADX INFO: compiled from: StatMonitorImpl.kt */
    private static final class LossCalculator {
        private final LossCalc lossCalc = new LossCalc();

        /* JADX INFO: Access modifiers changed from: private */
        public final Float calculateLoss(BigInteger bigInteger, BigInteger bigInteger2) {
            if (bigInteger2 == null || bigInteger == null) {
                return null;
            }
            return Float.valueOf(round(RangesKt.coerceIn((float) this.lossCalc.update(bigInteger.longValue(), bigInteger2.longValue()), 0.0f, 1.0f)));
        }

        private final float round(float f) {
            return MathKt.roundToInt(f * 100.0f) / 100.0f;
        }
    }

    /* JADX INFO: compiled from: StatMonitorImpl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

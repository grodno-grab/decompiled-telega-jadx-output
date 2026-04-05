package ru.ok.android.webrtc.mediaadaptation;

import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.call.methods.call_stat.SsrcsReset;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;
import ru.ok.android.webrtc.stat.listener.StatisticsListener;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.SsrcUtils;
import ru.ok.android.webrtc.stat.utils.LossCalc;
import ru.ok.android.webrtc.utils.Ema;

/* JADX INFO: loaded from: classes5.dex */
public final class StatBasedNetworkStateProvider implements NetworkStateProvider, StatisticsListener {
    public final StatListenerManager a;
    public final RTCLog b;
    public final boolean c;
    public Ema d;
    public double e;
    public final LossCalc f;
    public BigInteger g;
    public BigInteger h;
    public final SsrcsReset i;
    public final CopyOnWriteArrayList j;

    public StatBasedNetworkStateProvider(StatListenerManager statListenerManager, RTCLog logger, boolean z) {
        Intrinsics.checkNotNullParameter(statListenerManager, "statListenerManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = statListenerManager;
        this.b = logger;
        this.c = z;
        this.f = new LossCalc();
        BigInteger bigInteger = BigInteger.ZERO;
        this.g = bigInteger;
        this.h = bigInteger;
        this.i = new SsrcsReset();
        this.j = new CopyOnWriteArrayList();
        statListenerManager.addStatisticsListener(this, 5L, TimeUnit.SECONDS);
    }

    public final void a(Ssrc.VideoSend videoSend) {
        BigInteger bigInteger;
        BigInteger bigInteger2 = videoSend.packetsSent;
        double dDoubleValue = 0.0d;
        if (bigInteger2 == null || (bigInteger = videoSend.packetsLost) == null) {
            this.e = 0.0d;
            this.b.log("MediaAdaptation", "No packets were sent yet. Reset lost to 0");
            return;
        }
        if (this.c) {
            this.e = this.f.update(bigInteger.longValue(), videoSend.packetsSent.longValue());
            long sentDiff = this.f.getSentDiff();
            long lostDiff = this.f.getLostDiff();
            this.b.log("MediaAdaptation", "Sent stats: sent=" + sentDiff + " (total=" + videoSend.packetsSent + "), lost=" + lostDiff + " (total=" + videoSend.packetsLost + ")");
            RTCLog rTCLog = this.b;
            double d = this.e;
            StringBuilder sb = new StringBuilder();
            sb.append("Lost packets fraction updated to ");
            sb.append(d);
            rTCLog.log("MediaAdaptation", sb.toString());
            return;
        }
        if (bigInteger2.compareTo(this.g) < 0) {
            this.g = videoSend.packetsSent;
        }
        if (videoSend.packetsLost.compareTo(this.h) < 0) {
            this.h = videoSend.packetsLost;
        }
        BigInteger packetsLost = videoSend.packetsLost;
        Intrinsics.checkNotNullExpressionValue(packetsLost, "packetsLost");
        BigInteger lastKnownPacketsLost = this.h;
        Intrinsics.checkNotNullExpressionValue(lastKnownPacketsLost, "lastKnownPacketsLost");
        BigInteger bigIntegerSubtract = packetsLost.subtract(lastKnownPacketsLost);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        BigInteger packetsSent = videoSend.packetsSent;
        Intrinsics.checkNotNullExpressionValue(packetsSent, "packetsSent");
        BigInteger lastKnownPacketsSent = this.g;
        Intrinsics.checkNotNullExpressionValue(lastKnownPacketsSent, "lastKnownPacketsSent");
        BigInteger bigIntegerSubtract2 = packetsSent.subtract(lastKnownPacketsSent);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        this.b.log("MediaAdaptation", "Sent stats: sent=" + bigIntegerSubtract2 + " (total=" + videoSend.packetsSent + "), lost=" + bigIntegerSubtract + " (total=" + videoSend.packetsLost + ")");
        BigInteger bigInteger3 = BigInteger.ZERO;
        if (bigIntegerSubtract2.compareTo(bigInteger3) > 0 && bigIntegerSubtract.compareTo(bigInteger3) > 0) {
            dDoubleValue = bigIntegerSubtract.doubleValue() / bigIntegerSubtract2.doubleValue();
        }
        this.e = dDoubleValue;
        this.b.log("MediaAdaptation", "Lost packets fraction updated to " + dDoubleValue);
        this.g = videoSend.packetsSent;
        this.h = videoSend.packetsLost;
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkStateProvider
    public void addListener(NetworkStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.j.contains(listener)) {
            return;
        }
        this.j.add(listener);
    }

    @Override // ru.ok.android.webrtc.stat.listener.StatisticsListener
    public void onStatistics(RTCStat stats) {
        String str;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(stats, "stats");
        SsrcsReset ssrcsReset = this.i;
        List ssrcs = stats.ssrcs;
        Intrinsics.checkNotNullExpressionValue(ssrcs, "ssrcs");
        if (ssrcsReset.shouldReset(ssrcs)) {
            this.d = null;
            this.e = 0.0d;
            BigInteger bigInteger = BigInteger.ZERO;
            this.g = bigInteger;
            this.h = bigInteger;
            this.f.reset();
        }
        CandidatePair candidatePairFirstActiveConnection = stats.firstActiveConnection();
        if (candidatePairFirstActiveConnection != null && (str = candidatePairFirstActiveConnection.rtt) != null && (doubleOrNull = StringsKt.toDoubleOrNull(str)) != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            Ema ema = this.d;
            if (ema != null) {
                ema.submit(dDoubleValue);
            } else {
                this.d = new Ema(0.5d, dDoubleValue);
            }
        }
        List listOutgoingVideo = SsrcUtils.outgoingVideo(stats.ssrcs);
        Intrinsics.checkNotNullExpressionValue(listOutgoingVideo, "outgoingVideo(...)");
        Ssrc.VideoSend videoSend = (Ssrc.VideoSend) CollectionsKt.firstOrNull(listOutgoingVideo);
        if (videoSend != null) {
            a(videoSend);
        }
        if (this.j.isEmpty()) {
            this.b.log("MediaAdaptation", "Ignore network state update because there are no listeners");
            return;
        }
        Ema ema2 = this.d;
        MediaAdaptation$NetworkState mediaAdaptation$NetworkState = new MediaAdaptation$NetworkState(ema2 != null ? ema2.get() : 0.0d, this.e);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((NetworkStateListener) it.next()).onNetworkStateChanged(mediaAdaptation$NetworkState);
        }
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkStateProvider
    public void release() {
        this.a.removeStatisticsListener(this);
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkStateProvider
    public void removeListener(NetworkStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j.remove(listener);
    }
}

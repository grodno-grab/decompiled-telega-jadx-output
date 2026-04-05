package ru.ok.android.webrtc.stat.call.methods.call_stat;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.call.methods.loss.LossStat;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.VideoBWE;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.stat.utils.LongDeltaStatExt;

/* JADX INFO: loaded from: classes5.dex */
public final class OutgoingVideoStatistics {
    public final LossStat a = new LossStat();
    public final LongDeltaStatExt b = new LongDeltaStatExt();
    public final LongDeltaStatExt c = new LongDeltaStatExt();
    public final LongDeltaStatExt d = new LongDeltaStatExt();
    public final LongDeltaStatExt e = new LongDeltaStatExt();
    public final LongDeltaStatExt f = new LongDeltaStatExt();
    public final SsrcsReset g = new SsrcsReset();

    public final void addOutgoingVideoStatisticsForCallStat(RTCStat rtcStat, List outgoingVideos, boolean z, EventItemsMap map) {
        Object next;
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        Intrinsics.checkNotNullParameter(outgoingVideos, "outgoingVideos");
        Intrinsics.checkNotNullParameter(map, "map");
        if (!z) {
            reset();
            return;
        }
        if (outgoingVideos.isEmpty()) {
            reset();
            return;
        }
        if (this.g.shouldReset(outgoingVideos)) {
            reset();
        }
        Iterator it = outgoingVideos.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((Ssrc.VideoSend) next).isMediaShare, Boolean.FALSE)) {
                    break;
                }
            }
        }
        Ssrc.VideoSend videoSend = (Ssrc.VideoSend) next;
        if (videoSend == null) {
            Unit unit = Unit.INSTANCE;
            reset();
            return;
        }
        map.set(CallStatMetric.VideoLoss.getKey(), this.a.getLoss(videoSend.packetsSent, videoSend.packetsLost));
        if (videoSend.nacksReceived != -1) {
            map.set(CallStatMetric.VideoNackReceived.getKey(), this.b.update(Long.valueOf(videoSend.nacksReceived)));
        }
        if (videoSend.pliReceived != -1) {
            map.set(CallStatMetric.VideoPliReceived.getKey(), this.c.update(Long.valueOf(videoSend.pliReceived)));
        }
        if (videoSend.firReceived != -1) {
            map.set(CallStatMetric.VideoFirReceived.getKey(), this.d.update(Long.valueOf(videoSend.firReceived)));
        }
        if (videoSend.adaptationChanges != -1) {
            map.set(CallStatMetric.VideoAdaptationChanges.getKey(), Long.valueOf(videoSend.adaptationChanges));
        }
        if (videoSend.framesEncoded != -1) {
            map.set(CallStatMetric.VideoFramesEncoded.getKey(), this.f.update(Long.valueOf(videoSend.framesEncoded)));
        }
        VideoBWE videoBWE = rtcStat.bweForVideo;
        if (videoBWE != null) {
            if (videoBWE.actualEncBitrate != -1) {
                map.set(CallStatMetric.VideoBrEncode.getKey(), Long.valueOf(videoBWE.actualEncBitrate));
            }
            if (videoBWE.transmitBitrate != -1) {
                map.set(CallStatMetric.VideoBrTransmit.getKey(), Long.valueOf(videoBWE.transmitBitrate / ((long) 1024)));
            }
            if (videoBWE.retransmitBitrate != -1) {
                map.set(CallStatMetric.VideoBrRetransmit.getKey(), Long.valueOf(videoBWE.retransmitBitrate / ((long) 1024)));
            }
        }
    }

    public final void reset() {
        this.b.reset();
        this.c.reset();
        this.d.reset();
        this.e.reset();
    }
}

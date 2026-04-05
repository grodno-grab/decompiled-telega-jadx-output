package ru.ok.android.webrtc.stat.data;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.SsrcUtils;
import ru.ok.android.webrtc.topology.StatsCallback;

/* JADX INFO: loaded from: classes5.dex */
public final class FirstDataStatProxy implements FirstDataStat {
    public final List a;
    public final WebRTCToInternalStatsMapper b;

    public FirstDataStatProxy(List firstDataStats, WebRTCToInternalStatsMapper webRTCToInternalStatsMapper) {
        Intrinsics.checkNotNullParameter(firstDataStats, "firstDataStats");
        Intrinsics.checkNotNullParameter(webRTCToInternalStatsMapper, "webRTCToInternalStatsMapper");
        this.a = firstDataStats;
        this.b = webRTCToInternalStatsMapper;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public boolean isReported() {
        List list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((FirstDataStat) it.next()).isReported()) {
                return true;
            }
        }
        return false;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onAnyOtherAccept() {
        if (isReported()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((FirstDataStat) it.next()).onAnyOtherAccept();
        }
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onFirstData(StatsCallback.Stats stats) {
        boolean z;
        Intrinsics.checkNotNullParameter(stats, "stats");
        RTCStat rTCStatTransform = this.b.transform(stats);
        CandidatePair candidatePairFirstActiveConnection = rTCStatTransform.firstActiveConnection();
        if (candidatePairFirstActiveConnection == null) {
            return;
        }
        Ssrc.Pack packSplit = SsrcUtils.split(SsrcUtils.ssrcForConnection(rTCStatTransform.getSsrcs(), candidatePairFirstActiveConnection));
        Intrinsics.checkNotNullExpressionValue(packSplit, "split(...)");
        List incomingAudio = packSplit.getIncomingAudio();
        Intrinsics.checkNotNullExpressionValue(incomingAudio, "getIncomingAudio(...)");
        boolean z2 = false;
        if ((incomingAudio instanceof Collection) && incomingAudio.isEmpty()) {
            z = false;
        } else {
            Iterator it = incomingAudio.iterator();
            while (it.hasNext()) {
                BigInteger bytesReceived = ((Ssrc.AudioRecv) it.next()).getBytesReceived();
                if (bytesReceived != null && bytesReceived.compareTo(BigInteger.ZERO) > 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        List incomingVideo = packSplit.getIncomingVideo();
        Intrinsics.checkNotNullExpressionValue(incomingVideo, "getIncomingVideo(...)");
        if (!(incomingVideo instanceof Collection) || !incomingVideo.isEmpty()) {
            Iterator it2 = incomingVideo.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                BigInteger bytesReceived2 = ((Ssrc.VideoRecv) it2.next()).getBytesReceived();
                if (bytesReceived2 != null && bytesReceived2.compareTo(BigInteger.ZERO) > 0) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z || z2) {
            Iterator it3 = this.a.iterator();
            while (it3.hasNext()) {
                ((FirstDataStat) it3.next()).onFirstData(stats);
            }
        }
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onMeAccepted() {
        if (isReported()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((FirstDataStat) it.next()).onMeAccepted();
        }
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onSignalingConnected() {
        if (isReported()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((FirstDataStat) it.next()).onSignalingConnected();
        }
    }
}

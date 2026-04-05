package ru.ok.android.webrtc.stat.listener.mapper;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.s3;
import org.webrtc.RTCStats;
import org.webrtc.RTCStatsReport;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.screenshare.StatsTrackIdClassifier;
import ru.ok.android.webrtc.topology.StatsCallback;

/* JADX INFO: loaded from: classes5.dex */
public final class WebRTCToInternalStatsMapper {
    public final RTCLog a;
    public StatsTrackIdClassifier b;

    public WebRTCToInternalStatsMapper(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ru.ok.android.webrtc.stat.rtc.Ssrc.CodecInfo a(org.webrtc.RTCStats r8, org.webrtc.RTCStatsReport r9) {
        /*
            org.webrtc.RTCStats r9 = ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt.getCodecInfo(r8, r9)
            java.lang.String r0 = ""
            if (r9 == 0) goto L30
            java.lang.String r1 = ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt.getMimeType(r9)
            if (r1 == 0) goto L30
            int r2 = kotlin.text.StringsKt.getLastIndex(r1)
        L12:
            r3 = -1
            if (r3 >= r2) goto L2b
            char r3 = r1.charAt(r2)
            r4 = 47
            if (r3 == r4) goto L20
            int r2 = r2 + (-1)
            goto L12
        L20:
            int r2 = r2 + 1
            java.lang.String r1 = r1.substring(r2)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        L2b:
            if (r1 != 0) goto L2e
            goto L30
        L2e:
            r3 = r1
            goto L31
        L30:
            r3 = r0
        L31:
            java.lang.String r1 = ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt.getEncoderImplementation(r8)
            if (r1 != 0) goto L41
            java.lang.String r8 = ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt.getDecoderImplementation(r8)
            if (r8 != 0) goto L3f
            r4 = r0
            goto L42
        L3f:
            r4 = r8
            goto L42
        L41:
            r4 = r1
        L42:
            if (r9 == 0) goto L4d
            java.lang.String r8 = ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt.getSdpFmtpLine(r9)
            if (r8 != 0) goto L4b
            goto L4d
        L4b:
            r5 = r8
            goto L4e
        L4d:
            r5 = r0
        L4e:
            if (r9 == 0) goto L5c
            java.lang.Long r8 = ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt.getPayloadType(r9)
            if (r8 == 0) goto L5c
            long r8 = r8.longValue()
        L5a:
            r6 = r8
            goto L5f
        L5c:
            r8 = 0
            goto L5a
        L5f:
            ru.ok.android.webrtc.stat.rtc.Ssrc$CodecInfo r8 = new ru.ok.android.webrtc.stat.rtc.Ssrc$CodecInfo
            r2 = r8
            r2.<init>(r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper.a(org.webrtc.RTCStats, org.webrtc.RTCStatsReport):ru.ok.android.webrtc.stat.rtc.Ssrc$CodecInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList b(org.webrtc.RTCStatsReport r55) {
        /*
            Method dump skipped, instruction units count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper.b(org.webrtc.RTCStatsReport):java.util.ArrayList");
    }

    public final void setStatsTrackIdClassifier(StatsTrackIdClassifier statsTrackIdClassifier) {
        this.b = statsTrackIdClassifier;
    }

    public final RTCStat transform(StatsCallback.Stats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        RTCStatsReport report = stats.getReport();
        return new RTCStat(TimeUnit.MICROSECONDS.toMillis((long) report.getTimestampUs()), null, CollectionsKt.emptyList(), b(report), a(report));
    }

    public final ArrayList a(RTCStatsReport rTCStatsReport) {
        RTCStats remoteCandidate;
        boolean z;
        String addressWithPort;
        String address;
        String protocol;
        String addressWithPort2;
        String address2;
        String protocol2;
        Map<String, RTCStats> statsMap = rTCStatsReport.getStatsMap();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(statsMap);
        Iterator<Map.Entry<String, RTCStats>> it = statsMap.entrySet().iterator();
        while (it.hasNext()) {
            RTCStats value = it.next().getValue();
            if (Intrinsics.areEqual(value.getType(), "candidate-pair")) {
                Intrinsics.checkNotNull(value);
                RTCStats localCandidate = RTCStatsExtensionsKt.getLocalCandidate(value, rTCStatsReport);
                CandidatePair candidatePair = null;
                if (localCandidate != null && (remoteCandidate = RTCStatsExtensionsKt.getRemoteCandidate(value, rTCStatsReport)) != null) {
                    String candidateType = RTCStatsExtensionsKt.getCandidateType(localCandidate);
                    s3 s3Var = (candidateType == null || (addressWithPort2 = RTCStatsExtensionsKt.getAddressWithPort(localCandidate)) == null || (address2 = RTCStatsExtensionsKt.getAddress(localCandidate)) == null || (protocol2 = RTCStatsExtensionsKt.getProtocol(localCandidate)) == null) ? null : new s3(candidateType, addressWithPort2, address2, protocol2);
                    if (s3Var != null) {
                        String candidateType2 = RTCStatsExtensionsKt.getCandidateType(remoteCandidate);
                        s3 s3Var2 = (candidateType2 == null || (addressWithPort = RTCStatsExtensionsKt.getAddressWithPort(remoteCandidate)) == null || (address = RTCStatsExtensionsKt.getAddress(remoteCandidate)) == null || (protocol = RTCStatsExtensionsKt.getProtocol(remoteCandidate)) == null) ? null : new s3(candidateType2, addressWithPort, address, protocol);
                        if (s3Var2 != null) {
                            Double currentRoundTripTime = RTCStatsExtensionsKt.getCurrentRoundTripTime(value);
                            Double dValueOf = currentRoundTripTime != null ? Double.valueOf(currentRoundTripTime.doubleValue() * TimeUnit.SECONDS.toMillis(1L)) : null;
                            String str = s3Var.d;
                            String transportId = RTCStatsExtensionsKt.getTransportId(value);
                            if (transportId != null) {
                                Map<String, RTCStats> statsMap2 = rTCStatsReport.getStatsMap();
                                Intrinsics.checkNotNullExpressionValue(statsMap2, "getStatsMap(...)");
                                ArrayList arrayList2 = new ArrayList(statsMap2.size());
                                Iterator<Map.Entry<String, RTCStats>> it2 = statsMap2.entrySet().iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(it2.next().getValue());
                                }
                                ArrayList arrayList3 = new ArrayList();
                                int size = arrayList2.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList2.get(i);
                                    i++;
                                    if (Intrinsics.areEqual(((RTCStats) obj).getType(), "transport")) {
                                        arrayList3.add(obj);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    int size2 = arrayList3.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj2 = arrayList3.get(i2);
                                        i2++;
                                        if (Intrinsics.areEqual(RTCStatsExtensionsKt.getSelectedCandidatePairId((RTCStats) obj2), value.getId())) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    z = false;
                                    candidatePair = new CandidatePair(value.getId(), s3Var.a, s3Var.b, s3Var.c, s3Var2.a, s3Var2.b, s3Var2.c, String.valueOf(dValueOf), str, transportId, z);
                                } else {
                                    z = false;
                                    candidatePair = new CandidatePair(value.getId(), s3Var.a, s3Var.b, s3Var.c, s3Var2.a, s3Var2.b, s3Var2.c, String.valueOf(dValueOf), str, transportId, z);
                                }
                            }
                        }
                    }
                }
                if (candidatePair != null) {
                    arrayList.add(candidatePair);
                }
            }
        }
        this.a.log("WebRTCToInternalStatsMapper", arrayList.size() + " candidatePairs parsed");
        return arrayList;
    }
}

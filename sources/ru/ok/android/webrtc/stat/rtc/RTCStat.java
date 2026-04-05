package ru.ok.android.webrtc.stat.rtc;

import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class RTCStat {
    public final VideoBWE bweForVideo;
    public final List candidatePairs;
    public final List googTrackIds;
    public final List ssrcs;
    public final long timestamp;
    public final Map unknown = new HashMap();

    public RTCStat(long j, VideoBWE videoBWE, List list, List list2, List list3) {
        this.timestamp = j;
        this.bweForVideo = videoBWE;
        this.googTrackIds = Collections.unmodifiableList(list);
        this.ssrcs = Collections.unmodifiableList(list2);
        this.candidatePairs = Collections.unmodifiableList(list3);
    }

    public static BigInteger a(String str, RTCLog rTCLog) {
        if (str == null) {
            return null;
        }
        try {
            return new BigInteger(str);
        } catch (NumberFormatException e) {
            rTCLog.logException("RTCStat", "stat.parse", e);
            return null;
        }
    }

    public static long b(String str, RTCLog rTCLog) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            rTCLog.logException("RTCStat", "stat.parse", e);
            return -1L;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e7, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f4, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0201, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x020e, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ac, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b1, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c0, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cd, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01da, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015a A[LOOP:1: B:74:0x0158->B:75:0x015a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae A[PHI: r21
      0x01ae: PHI (r21v15 org.webrtc.StatsReport$Value[]) = 
      (r21v6 org.webrtc.StatsReport$Value[])
      (r21v7 org.webrtc.StatsReport$Value[])
      (r21v8 org.webrtc.StatsReport$Value[])
      (r21v9 org.webrtc.StatsReport$Value[])
      (r21v10 org.webrtc.StatsReport$Value[])
      (r21v11 org.webrtc.StatsReport$Value[])
      (r21v12 org.webrtc.StatsReport$Value[])
      (r21v13 org.webrtc.StatsReport$Value[])
      (r21v16 org.webrtc.StatsReport$Value[])
     binds: [B:114:0x0216, B:110:0x0209, B:106:0x01fc, B:102:0x01ef, B:98:0x01e2, B:94:0x01d5, B:90:0x01c8, B:86:0x01b9, B:83:0x01ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ru.ok.android.webrtc.stat.rtc.RTCStat from(org.webrtc.StatsReport[] r74, ru.ok.android.webrtc.RTCLog r75) {
        /*
            Method dump skipped, instruction units count: 1718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.stat.rtc.RTCStat.from(org.webrtc.StatsReport[], ru.ok.android.webrtc.RTCLog):ru.ok.android.webrtc.stat.rtc.RTCStat");
    }

    public CandidatePair firstActiveConnection() {
        for (CandidatePair candidatePair : this.candidatePairs) {
            if (candidatePair.activeConnection) {
                return candidatePair;
            }
        }
        return null;
    }

    public List getSsrcs() {
        return this.ssrcs;
    }
}

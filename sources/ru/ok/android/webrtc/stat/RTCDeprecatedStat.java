package ru.ok.android.webrtc.stat;

import java.lang.reflect.Field;
import java.util.HashMap;
import org.webrtc.StatsReport;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public class RTCDeprecatedStat {
    public long VideoBwe_googActualEncBitrate;
    public long VideoBwe_googRetransmitBitrate;
    public long VideoBwe_googTargetEncBitrate;
    public long VideoBwe_googTransmitBitrate;
    public final RTCLog a;
    public long audio_googJitterBufferMs;
    public String googCandidatePair_googLocalAddress;
    public String googCandidatePair_googLocalCandidateType;
    public String googCandidatePair_googRemoteAddress;
    public String googCandidatePair_googRemoteCandidateType;
    public String googCandidatePair_rtt;
    public String googCandidatePair_transport;
    public long send_audio_bytesSent;
    public long send_audio_packetsLost;
    public long send_audio_packetsSent;
    public long send_video_bytesSent;
    public String send_video_googAdaptationChanges;
    public String send_video_googAvgEncodeMs;
    public long send_video_googFrameHeightSent;
    public long send_video_googFrameWidthSent;
    public long send_video_packetsLost;
    public long send_video_packetsSent;
    public final StatsReport[] stat;
    public long video_framesDecoded;
    public long video_framesEncoded;
    public long video_framesReceived;
    public long video_googFirReceived;
    public long video_googFirSent;
    public long video_googJitterBufferMs;
    public long video_googNacksReceived;
    public long video_googNacksSent;
    public long video_googPliReceived;
    public long video_googPliSent;

    public RTCDeprecatedStat(RTCLog rTCLog, StatsReport[] statsReportArr) {
        int i;
        this.VideoBwe_googTargetEncBitrate = -1L;
        this.VideoBwe_googTransmitBitrate = -1L;
        this.VideoBwe_googRetransmitBitrate = -1L;
        this.VideoBwe_googActualEncBitrate = -1L;
        this.send_video_googAvgEncodeMs = null;
        this.send_video_googAdaptationChanges = null;
        this.send_video_googFrameHeightSent = -1L;
        this.send_video_googFrameWidthSent = -1L;
        this.send_video_packetsSent = -1L;
        this.send_video_packetsLost = -1L;
        this.send_video_bytesSent = -1L;
        this.send_audio_packetsSent = -1L;
        this.send_audio_packetsLost = -1L;
        this.send_audio_bytesSent = -1L;
        this.googCandidatePair_rtt = null;
        this.googCandidatePair_transport = null;
        this.googCandidatePair_googRemoteCandidateType = null;
        this.video_googNacksReceived = -1L;
        this.video_googNacksSent = -1L;
        this.video_googPliSent = -1L;
        this.video_googPliReceived = -1L;
        this.video_googFirSent = -1L;
        this.video_googFirReceived = -1L;
        this.video_googJitterBufferMs = -1L;
        this.audio_googJitterBufferMs = -1L;
        this.video_framesDecoded = -1L;
        this.video_framesReceived = -1L;
        this.video_framesEncoded = -1L;
        this.stat = statsReportArr;
        this.a = rTCLog;
        int length = statsReportArr.length;
        for (int i2 = 0; i2 < length; i2 = i + 1) {
            StatsReport statsReport = statsReportArr[i2];
            if (statsReport.type.equals("VideoBwe")) {
                for (StatsReport.Value value : statsReport.values) {
                    try {
                        String str = value.name;
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1709278787) {
                            if (iHashCode != -1197172950) {
                                if (iHashCode != 1074688577) {
                                    if (iHashCode == 1093751428 && str.equals("googTargetEncBitrate")) {
                                        this.VideoBwe_googTargetEncBitrate = Long.valueOf(value.value).longValue();
                                    }
                                } else if (str.equals("googActualEncBitrate")) {
                                    this.VideoBwe_googActualEncBitrate = Long.valueOf(value.value).longValue();
                                }
                            } else if (str.equals("googRetransmitBitrate")) {
                                this.VideoBwe_googRetransmitBitrate = Long.valueOf(value.value).longValue();
                            }
                        } else if (str.equals("googTransmitBitrate")) {
                            this.VideoBwe_googTransmitBitrate = Long.valueOf(value.value).longValue();
                        }
                    } catch (NumberFormatException e) {
                        rTCLog.logException("RTCDeprecatedStat", "stat.parse", e);
                    }
                }
            }
            HashMap map = new HashMap();
            for (StatsReport.Value value2 : statsReport.values) {
                map.put(value2.name, value2.value);
            }
            if (!statsReport.type.equals("ssrc") || !statsReport.id.contains("recv")) {
                i = i2;
            } else if ("video".equals((String) map.get("mediaType"))) {
                i = i2;
                this.video_googNacksSent = a((String) map.get("googNacksSent"));
                this.video_googPliSent = a((String) map.get("googPlisSent"));
                this.video_googFirSent = a((String) map.get("googFirsSent"));
                this.video_googJitterBufferMs = a((String) map.get("googJitterBufferMs"));
                this.video_framesDecoded = a((String) map.get("framesDecoded")) + this.video_framesDecoded;
                this.video_framesReceived = a((String) map.get("framesReceived")) + this.video_framesReceived;
            } else {
                i = i2;
                this.audio_googJitterBufferMs = a((String) map.get("googJitterBufferMs"));
            }
            if (statsReport.type.equals("ssrc") && statsReport.id.contains(Tracker.InviteAnalyticsConstants.ACTION_TYPE_SEND)) {
                boolean zEquals = "video".equals((String) map.get("mediaType"));
                if (zEquals) {
                    this.video_framesEncoded = a((String) map.get("framesEncoded"));
                    this.video_googNacksReceived = a((String) map.get("googNacksReceived"));
                    this.video_googPliReceived = a((String) map.get("googPlisReceived"));
                    this.video_googFirReceived = a((String) map.get("googFirsReceived"));
                    this.send_video_googAvgEncodeMs = (String) map.get("googAvgEncodeMs");
                    this.send_video_googAdaptationChanges = (String) map.get("googAdaptationChanges");
                    String str2 = (String) map.get("googFrameWidthSent");
                    String str3 = (String) map.get("googFrameHeightSent");
                    if (str2 != null && str3 != null) {
                        try {
                            int i3 = Integer.parseInt(str2);
                            int i4 = Integer.parseInt(str3);
                            this.send_video_googFrameWidthSent = Math.min(i3, i4);
                            this.send_video_googFrameHeightSent = Math.max(i3, i4);
                        } catch (NumberFormatException e2) {
                            rTCLog.logException("RTCDeprecatedStat", "stat.parse", e2);
                        }
                    }
                }
                long jA = a((String) map.get("bytesSent"));
                if (zEquals) {
                    this.send_video_bytesSent = jA;
                } else {
                    this.send_audio_bytesSent = jA;
                }
                String str4 = (String) map.get("packetsLost");
                String str5 = (String) map.get("packetsSent");
                if (str5 != null && str4 != null) {
                    try {
                        long j = Long.parseLong(str4);
                        long j2 = Long.parseLong(str5);
                        if (zEquals) {
                            this.send_video_packetsSent = j2;
                            this.send_video_packetsLost = j;
                        } else {
                            this.send_audio_packetsSent = j2;
                            this.send_audio_packetsLost = j;
                        }
                    } catch (NumberFormatException e3) {
                        rTCLog.logException("RTCDeprecatedStat", "stat.parse", e3);
                    }
                }
            }
            if (statsReport.type.equals("googCandidatePair")) {
                if ("true".equals((String) map.get("googActiveConnection"))) {
                    this.googCandidatePair_rtt = (String) map.get("googRtt");
                    this.googCandidatePair_transport = (String) map.get("googTransportType");
                    this.googCandidatePair_googRemoteCandidateType = (String) map.get("googRemoteCandidateType");
                    this.googCandidatePair_googLocalCandidateType = (String) map.get("googLocalCandidateType");
                }
                this.googCandidatePair_googLocalAddress = (String) map.get("googLocalAddress");
                this.googCandidatePair_googRemoteAddress = (String) map.get("googRemoteAddress");
            }
        }
    }

    public final long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            this.a.logException("RTCDeprecatedStat", "stat.parse", e);
            return -1L;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('\n');
        for (Field field : getClass().getDeclaredFields()) {
            try {
                sb.append(field.getName());
                sb.append('=');
                sb.append(field.get(this));
                sb.append('\n');
            } catch (IllegalAccessException e) {
                sb.append("\nCaught ");
                sb.append(e.getMessage());
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

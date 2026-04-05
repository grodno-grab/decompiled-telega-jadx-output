package ru.ok.android.webrtc.stat;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.protocol.screenshare.recv.ScreenshareRecvStat;
import ru.ok.android.webrtc.topology.StatsObserver;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class StatsReportHandler {
    public final Hashtable a = new Hashtable();
    public final MediaStat b = new MediaStat();
    public final CallParams c;
    public final RTCStatistics d;
    public final RTCLog e;
    public final CallParticipant f;
    public boolean g;
    public boolean h;
    public boolean i;

    public StatsReportHandler(CallParams callParams, RTCLog rTCLog, RTCStatistics rTCStatistics, CallParticipant callParticipant) {
        this.c = callParams;
        this.d = rTCStatistics;
        this.e = rTCLog;
        this.f = callParticipant;
    }

    public void exclude(CallParticipant callParticipant) {
        if (callParticipant != null) {
            this.a.remove(callParticipant);
        }
    }

    public MediaStat getMediaStat(CallParticipant callParticipant) {
        if (callParticipant != null) {
            return (MediaStat) this.a.get(callParticipant);
        }
        return null;
    }

    public Long getTimeSinceBytesReceivedMs(boolean z) {
        if (z) {
            MediaStat mediaStat = this.b;
            mediaStat.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(mediaStat.c.c, mediaStat.b.c);
            if (jMax == 0) {
                return null;
            }
            return Long.valueOf(jElapsedRealtime - jMax);
        }
        long jMin = Long.MAX_VALUE;
        for (CallParticipant callParticipant : this.a.keySet()) {
            if (!callParticipant.equals(this.f)) {
                MediaStat mediaStat2 = (MediaStat) this.a.get(callParticipant);
                mediaStat2.getClass();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long jMax2 = Math.max(mediaStat2.c.c, mediaStat2.b.c);
                Long lValueOf = jMax2 == 0 ? null : Long.valueOf(jElapsedRealtime2 - jMax2);
                if (lValueOf != null) {
                    jMin = Math.min(lValueOf.longValue(), jMin);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(jMin);
    }

    public void handle(StatsReport[] statsReportArr, StatsObserver.MediaTrackMapping[] mediaTrackMappingArr) {
        int i;
        MediaStat mediaStat;
        String str;
        StatsReport[] statsReportArr2 = statsReportArr;
        int i2 = 0;
        while (i2 < statsReportArr2.length) {
            StatsObserver.MediaTrackMapping mediaTrackMapping = mediaTrackMappingArr[i2];
            if (mediaTrackMapping.getCallParticipant() != null || mediaTrackMapping.isAudioMixTrack()) {
                String str2 = null;
                i = i2;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                long j = Long.MIN_VALUE;
                long j2 = Long.MIN_VALUE;
                long j3 = Long.MIN_VALUE;
                long j4 = Long.MIN_VALUE;
                long j5 = Long.MIN_VALUE;
                long j6 = Long.MIN_VALUE;
                for (StatsReport.Value value : statsReportArr2[i2].values) {
                    if ("bytesSent".equals(value.name)) {
                        try {
                            j3 = Long.parseLong(value.value);
                        } catch (Exception unused) {
                        }
                    } else if ("bytesReceived".equals(value.name)) {
                        j2 = Long.parseLong(value.value);
                    } else if ("audioOutputLevel".equals(value.name)) {
                        j = Long.parseLong(value.value);
                    } else if ("mediaType".equals(value.name)) {
                        str2 = value.value;
                    } else if ("ssrc".equalsIgnoreCase(value.name)) {
                        str5 = value.value;
                    } else if ("googCodecName".equals(value.name)) {
                        str3 = value.value;
                    } else if ("codecImplementationName".equals(value.name)) {
                        str4 = value.value;
                    } else if ("packetsLost".equals(value.name)) {
                        j4 = Long.parseLong(value.value);
                    } else if ("googRtt".equals(value.name)) {
                        j6 = Long.parseLong(value.value);
                    } else if ("packetsSent".equals(value.name)) {
                        j5 = Long.parseLong(value.value);
                    }
                }
                if (mediaTrackMapping.isAudioMixTrack()) {
                    mediaStat = this.b;
                } else {
                    CallParticipant callParticipant = mediaTrackMapping.getCallParticipant();
                    MediaStat mediaStat2 = (MediaStat) this.a.get(callParticipant);
                    if (mediaStat2 == null) {
                        Hashtable hashtable = this.a;
                        MediaStat mediaStat3 = new MediaStat();
                        hashtable.put(callParticipant, mediaStat3);
                        mediaStat = mediaStat3;
                    } else {
                        mediaStat = mediaStat2;
                    }
                }
                BadNetworkIndicatorConfig.DebugLoggingConfig debugLoggingConfig = this.c.getBadNetworkIndicatorConfig().getDebugLoggingConfig();
                if ("audio".equals(str2)) {
                    if (j != Long.MIN_VALUE && mediaStat.audioProcessor.getLastAudioLevel() != j) {
                        mediaStat.audioProcessor.appendAudioLevel(j);
                        mediaStat.a = SystemClock.elapsedRealtime();
                    }
                    long j7 = j2;
                    if (j7 != Long.MIN_VALUE) {
                        debugLoggingConfig.logV(this.e, "StatsReportHandler", "setAudioBytesReceived: " + j7);
                        mediaStat.c.a.a(j7);
                    }
                    long j8 = j3;
                    if (j8 != Long.MIN_VALUE) {
                        debugLoggingConfig.logV(this.e, "StatsReportHandler", "setAudioBytesSent: " + j8);
                        mediaStat.b.a.a(j8);
                    }
                    long j9 = j4;
                    if (j9 != Long.MIN_VALUE) {
                        debugLoggingConfig.logV(this.e, "StatsReportHandler", "setAudioPacketsLost: " + j9);
                        mediaStat.e = j9;
                    }
                    long j10 = j5;
                    if (j10 != Long.MIN_VALUE) {
                        debugLoggingConfig.logV(this.e, "StatsReportHandler", "setAudioPacketsSent: " + j10);
                        mediaStat.setAudioPacketsSent(j10);
                    }
                    mediaStat.j = str3;
                    mediaStat.h = str5;
                    mediaStat.setAudioRtt(j6);
                } else {
                    String str6 = str4;
                    long j11 = j2;
                    long j12 = j3;
                    long j13 = j4;
                    long j14 = j6;
                    String str7 = str5;
                    long j15 = j5;
                    if ("video".equals(str2)) {
                        if (j11 != Long.MIN_VALUE) {
                            str = str6;
                            debugLoggingConfig.logV(this.e, "StatsReportHandler", "setVideoBytesReceived: " + j11);
                            mediaStat.c.b.a(j11);
                        } else {
                            str = str6;
                        }
                        if (j12 != Long.MIN_VALUE) {
                            debugLoggingConfig.logV(this.e, "StatsReportHandler", "setVideoBytesSent: " + j12);
                            mediaStat.b.b.a(j12);
                        }
                        if (j13 != Long.MIN_VALUE) {
                            debugLoggingConfig.logV(this.e, "StatsReportHandler", "setVideoPacketsLost: " + j13);
                            mediaStat.d = j13;
                        }
                        if (j15 != Long.MIN_VALUE) {
                            debugLoggingConfig.logV(this.e, "StatsReportHandler", "setVideoPacketsSent: " + j15);
                            mediaStat.setVideoPacketsSent(j15);
                        }
                        mediaStat.setVideoCodecName(str3);
                        mediaStat.l = str;
                        mediaStat.i = str7;
                        mediaStat.setVideoRtt(j14);
                    }
                }
            } else {
                this.e.log("StatsReportHandler", "incorrect mapping skipped " + statsReportArr2[i2].id);
                i = i2;
            }
            i2 = i + 1;
            statsReportArr2 = statsReportArr;
        }
    }

    public void handleScreenshareRecv(CallParticipants callParticipants, Map map) {
        CallParticipant participant;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            ScreenshareRecvStat screenshareRecvStat = (ScreenshareRecvStat) entry.getValue();
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getKey();
            if (screenshareRecvStat != null && participantId != null && (participant = callParticipants.getParticipant(participantId)) != null) {
                MediaStat mediaStat = (MediaStat) this.a.get(participant);
                if (mediaStat == null) {
                    Hashtable hashtable = this.a;
                    MediaStat mediaStat2 = new MediaStat();
                    hashtable.put(participant, mediaStat2);
                    mediaStat = mediaStat2;
                }
                mediaStat.setScreenshareRecvStat(screenshareRecvStat);
            }
        }
    }

    public void updateConnectivity(CallParticipants callParticipants, boolean z, boolean z2, List list, boolean z3) {
        HashMap map;
        if (z2) {
            map = new HashMap();
            MediaStat mediaStat = this.b;
            mediaStat.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - Math.max(mediaStat.c.c, mediaStat.b.c);
            long mediaReceivingTimeoutMs = this.c.getTimeouts().getMediaReceivingTimeoutMs();
            if (mediaReceivingTimeoutMs <= 1000) {
                mediaReceivingTimeoutMs = 3000;
            }
            boolean z4 = jElapsedRealtime < mediaReceivingTimeoutMs;
            if (this.i != z4) {
                RTCLog rTCLog = this.e;
                StringBuilder sb = new StringBuilder("audio-mix track isConnected ");
                sb.append(z4);
                sb.append(" timeout ms ");
                MediaStat mediaStat2 = this.b;
                mediaStat2.getClass();
                sb.append(SystemClock.elapsedRealtime() - Math.max(mediaStat2.c.c, mediaStat2.b.c));
                rTCLog.log("StatsReportHandler", sb.toString());
            }
            this.i = z4;
            if (z4) {
                for (CallParticipant callParticipant : callParticipants.getActiveSessionRoomParticipants()) {
                    map.put(callParticipant, Boolean.valueOf(callParticipant.isCallAccepted()));
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        CallParticipant participant = callParticipants.getParticipant((CallParticipant.ParticipantId) it.next());
                        if (participant != null) {
                            map.put(participant, Boolean.FALSE);
                        }
                    }
                }
                if (z3) {
                    for (Map.Entry entry : map.entrySet()) {
                        CallParticipant callParticipant2 = (CallParticipant) entry.getKey();
                        map.put(callParticipant2, Boolean.valueOf(((Boolean) entry.getValue()).booleanValue() && callParticipant2.getSessionState().isConnected().booleanValue()));
                    }
                }
            } else {
                Iterator it2 = callParticipants.getActiveSessionRoomParticipants().iterator();
                while (it2.hasNext()) {
                    map.put((CallParticipant) it2.next(), Boolean.FALSE);
                }
            }
        } else {
            Iterator it3 = this.a.entrySet().iterator();
            map = new HashMap();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                CallParticipant callParticipant3 = (CallParticipant) entry2.getKey();
                MediaStat mediaStat3 = (MediaStat) entry2.getValue();
                if (callParticipants.has(callParticipant3) || callParticipant3.equals(this.f)) {
                    mediaStat3.getClass();
                    HashMap map2 = map;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - Math.max(mediaStat3.c.c, mediaStat3.b.c);
                    long mediaReceivingTimeoutMs2 = this.c.getTimeouts().getMediaReceivingTimeoutMs();
                    if (mediaReceivingTimeoutMs2 <= 1000) {
                        mediaReceivingTimeoutMs2 = 3000;
                    }
                    map2.put(callParticipant3, Boolean.valueOf(jElapsedRealtime2 < mediaReceivingTimeoutMs2));
                    if (!this.h && z) {
                        mediaStat3.a = SystemClock.elapsedRealtime();
                        this.h = true;
                    }
                    if (z && !this.g && this.c.getTimeouts().getNoSoundTimeoutMs() > 0 && callParticipant3.isCallAccepted() && callParticipant3.isAudioEnabled() && SystemClock.elapsedRealtime() - mediaStat3.a >= this.c.getTimeouts().getNoSoundTimeoutMs()) {
                        MiscHelper.logCallSpecError(this.d, "DIRECT_VOLUME_TIMEOUT", callParticipant3.getAcceptedCallClientType(), callParticipant3.getAcceptedCallPlatform());
                        this.g = true;
                    }
                    map = map2;
                } else {
                    it3.remove();
                }
            }
        }
        callParticipants.setConnectivityForBatch(map);
        for (CallParticipant callParticipant4 : callParticipants.getActiveSessionRoomParticipants()) {
            if (callParticipant4.isConnected()) {
                this.e.log("StatsReportHandler", "CONNECTED: " + callParticipant4);
            } else {
                this.e.log("StatsReportHandler", "DISCONNECTED: " + callParticipant4 + " isCallAccepted" + callParticipant4.isCallAccepted());
            }
        }
    }
}

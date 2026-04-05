package ru.ok.android.webrtc.stat.listener.mapper;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.math.BigInteger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import okcalls.w2;
import org.webrtc.RTCStats;
import org.webrtc.RTCStatsReport;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RTCStatsExtensionsKt {
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(RTCStatsExtensionsKt.class, "mimeType", "getMimeType(Lorg/webrtc/RTCStats;)Ljava/lang/String;", 1)), Reflection.property1(new PropertyReference1Impl(RTCStatsExtensionsKt.class, "decoderImplementation", "getDecoderImplementation(Lorg/webrtc/RTCStats;)Ljava/lang/String;", 1)), Reflection.property1(new PropertyReference1Impl(RTCStatsExtensionsKt.class, "encoderImplementation", "getEncoderImplementation(Lorg/webrtc/RTCStats;)Ljava/lang/String;", 1)), Reflection.property1(new PropertyReference1Impl(RTCStatsExtensionsKt.class, "sdpFmtpLine", "getSdpFmtpLine(Lorg/webrtc/RTCStats;)Ljava/lang/String;", 1)), Reflection.property1(new PropertyReference1Impl(RTCStatsExtensionsKt.class, "payloadType", "getPayloadType(Lorg/webrtc/RTCStats;)Ljava/lang/Long;", 1)), Reflection.property1(new PropertyReference1Impl(RTCStatsExtensionsKt.class, "channels", "getChannels(Lorg/webrtc/RTCStats;)Ljava/lang/Long;", 1))};
    public static final ReadOnlyProperty b = b("mimeType");
    public static final ReadOnlyProperty c = b("decoderImplementation");
    public static final ReadOnlyProperty d = b("encoderImplementation");
    public static final ReadOnlyProperty e = b("sdpFmtpLine");
    public static final ReadOnlyProperty f = a("payloadType");
    public static final ReadOnlyProperty g = a("channels");

    public static final BigInteger a(Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number == null) {
            return null;
        }
        if (number instanceof BigInteger) {
            return (BigInteger) number;
        }
        if (number instanceof Long) {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(number.longValue());
            Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
            return bigIntegerValueOf;
        }
        if (number instanceof Integer) {
            BigInteger bigIntegerValueOf2 = BigInteger.valueOf(number.intValue());
            Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf2, "valueOf(...)");
            return bigIntegerValueOf2;
        }
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(number.longValue());
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf3, "valueOf(...)");
        return bigIntegerValueOf3;
    }

    public static final Double b(Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    public static final Long c(Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return Long.valueOf(number.longValue());
        }
        return null;
    }

    public static final String getAddress(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "address");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final String getAddressWithPort(RTCStats rTCStats) {
        Integer port;
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        String address = getAddress(rTCStats);
        if (address == null || (port = getPort(rTCStats)) == null) {
            return null;
        }
        return address + StringUtils.PROCESS_POSTFIX_DELIMITER + port.intValue();
    }

    public static final Double getAudioLevel(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "audioLevel");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final BigInteger getBytesReceived(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "bytesReceived");
        if (objA != null) {
            return a(objA);
        }
        return null;
    }

    public static final BigInteger getBytesSent(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "bytesSent");
        if (objA != null) {
            return a(objA);
        }
        return null;
    }

    public static final String getCandidateType(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "candidateType");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final RTCStats getCodecInfo(RTCStats rTCStats, RTCStatsReport report) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        Intrinsics.checkNotNullParameter(report, "report");
        Map<String, RTCStats> statsMap = report.getStatsMap();
        Intrinsics.checkNotNullExpressionValue(statsMap, "getStatsMap(...)");
        return statsMap.get(rTCStats.getMembers().get("codecId"));
    }

    public static final Long getConcealedSamples(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "concealedSamples");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getConcealmentEvents(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "concealmentEvents");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Double getCurrentRoundTripTime(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "currentRoundTripTime");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final String getDecoderImplementation(RTCStats rTCStats) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        return (String) c.getValue(rTCStats, a[1]);
    }

    public static final String getEncoderImplementation(RTCStats rTCStats) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        return (String) d.getValue(rTCStats, a[2]);
    }

    public static final Long getFirCount(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "firCount");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFramesDecoded(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "framesDecoded");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFramesDropped(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "framesDropped");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFramesEncoded(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "framesEncoded");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFramesHeight(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "frameHeight");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFramesReceived(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "framesReceived");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFramesWidth(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "frameWidth");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getFreezeCount(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "freezeCount");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getInsertedSamplesForDeceleration(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "insertedSamplesForDeceleration");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Double getJitterInSeconds(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "jitter");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final String getKind(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "kind");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final RTCStats getLocalCandidate(RTCStats rTCStats, RTCStatsReport report) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        Intrinsics.checkNotNullParameter(report, "report");
        Map<String, RTCStats> statsMap = report.getStatsMap();
        Intrinsics.checkNotNullExpressionValue(statsMap, "getStatsMap(...)");
        return statsMap.get(rTCStats.getMembers().get("localCandidateId"));
    }

    public static final RTCStats getMediaSource(RTCStats rTCStats, RTCStatsReport report) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        Intrinsics.checkNotNullParameter(report, "report");
        Map<String, RTCStats> statsMap = report.getStatsMap();
        Intrinsics.checkNotNullExpressionValue(statsMap, "getStatsMap(...)");
        return statsMap.get(rTCStats.getMembers().get("mediaSourceId"));
    }

    public static final String getMimeType(RTCStats rTCStats) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        return (String) b.getValue(rTCStats, a[0]);
    }

    public static final Long getNackCount(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "nackCount");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final BigInteger getPacketsDiscarded(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "packetsDiscarded");
        if (objA != null) {
            return a(objA);
        }
        return null;
    }

    public static final BigInteger getPacketsLost(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "packetsLost");
        if (objA != null) {
            return a(objA);
        }
        return null;
    }

    public static final BigInteger getPacketsReceived(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "packetsReceived");
        if (objA != null) {
            return a(objA);
        }
        return null;
    }

    public static final BigInteger getPacketsSent(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "packetsSent");
        if (objA != null) {
            return a(objA);
        }
        return null;
    }

    public static final Long getPayloadType(RTCStats rTCStats) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        return (Long) f.getValue(rTCStats, a[4]);
    }

    public static final Long getPliCount(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "pliCount");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Integer getPort(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "port");
        if (objA != null) {
            Number number = objA instanceof Number ? (Number) objA : null;
            if (number != null) {
                return Integer.valueOf(number.intValue());
            }
        }
        return null;
    }

    public static final String getProtocol(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "protocol");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final RTCStats getRemoteCandidate(RTCStats rTCStats, RTCStatsReport report) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        Intrinsics.checkNotNullParameter(report, "report");
        Map<String, RTCStats> statsMap = report.getStatsMap();
        Intrinsics.checkNotNullExpressionValue(statsMap, "getStatsMap(...)");
        return statsMap.get(rTCStats.getMembers().get("remoteCandidateId"));
    }

    public static final RTCStats getRemoteInboundForLocalOutbound(RTCStats rTCStats, RTCStatsReport report) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        Intrinsics.checkNotNullParameter(report, "report");
        Map<String, RTCStats> statsMap = report.getStatsMap();
        Intrinsics.checkNotNullExpressionValue(statsMap, "getStatsMap(...)");
        return statsMap.get(rTCStats.getMembers().get("remoteId"));
    }

    public static final Long getRemovedSamplesForAcceleration(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "removedSamplesForAcceleration");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final String getSdpFmtpLine(RTCStats rTCStats) {
        Intrinsics.checkNotNullParameter(rTCStats, "<this>");
        return (String) e.getValue(rTCStats, a[3]);
    }

    public static final String getSelectedCandidatePairId(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "selectedCandidatePairId");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final Long getSilentConcealedSamples(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "silentConcealedSamples");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getSsrc(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "ssrc");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Long getTargetBitrate(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "targetBitrate");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Double getTotalAudioEnergy(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "totalAudioEnergy");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final Double getTotalFreezesDurationSec(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "totalFreezesDuration");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final Double getTotalInterFrameDelay(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "totalInterFrameDelay");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final Long getTotalSamplesReceived(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "totalSamplesReceived");
        if (objA != null) {
            return c(objA);
        }
        return null;
    }

    public static final Double getTotalSquaredInterFrameDelay(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "totalSquaredInterFrameDelay");
        if (objA != null) {
            return b(objA);
        }
        return null;
    }

    public static final String getTrackIdentifier(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "trackIdentifier");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final String getTransportId(RTCStats rTCStats) {
        Object objA = w2.a(rTCStats, "<this>", "transportId");
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final ReadOnlyProperty b(final String str) {
        return new ReadOnlyProperty() { // from class: ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt$$ExternalSyntheticLambda1
            @Override // kotlin.properties.ReadOnlyProperty
            public final Object getValue(Object obj, KProperty kProperty) {
                return RTCStatsExtensionsKt.b(str, (RTCStats) obj, kProperty);
            }
        };
    }

    public static final String b(String key, RTCStats thisRef, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(kProperty, "<anonymous parameter 1>");
        Object obj = thisRef.getMembers().get(key);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public static final ReadOnlyProperty a(final String str) {
        return new ReadOnlyProperty() { // from class: ru.ok.android.webrtc.stat.listener.mapper.RTCStatsExtensionsKt$$ExternalSyntheticLambda0
            @Override // kotlin.properties.ReadOnlyProperty
            public final Object getValue(Object obj, KProperty kProperty) {
                return RTCStatsExtensionsKt.a(str, (RTCStats) obj, kProperty);
            }
        };
    }

    public static final Long a(String key, RTCStats thisRef, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(kProperty, "<anonymous parameter 1>");
        Object obj = thisRef.getMembers().get(key);
        if (obj != null) {
            return c(obj);
        }
        return null;
    }
}

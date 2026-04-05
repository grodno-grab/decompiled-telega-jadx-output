package ru.ok.android.webrtc.rtp;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.webrtc.RtpParameters;
import org.webrtc.RtpSender;
import ru.dahl.messenger.dc.DCAuthHelper;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class RtpSenderHelper {
    public final CallParams.AudioAdaptationParams a;
    public final RTCLog b;

    public RtpSenderHelper(CallParams.AudioAdaptationParams audioAdaptationParams, RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = audioAdaptationParams;
        this.b = log;
    }

    public final void a(RtpSender rtpSender, String str, boolean z, Integer num, Integer num2, Integer num3, RtpParameters.DegradationPreference degradationPreference) {
        try {
            b(rtpSender, str, z, num, num2, num3, degradationPreference);
        } catch (Throwable th) {
            this.b.reportException("RtpSenderHelper", "Error on update of sender " + str, th);
        }
    }

    public final void b(RtpSender rtpSender, String str, boolean z, Integer num, Integer num2, Integer num3, RtpParameters.DegradationPreference degradationPreference) {
        if (rtpSender == null) {
            return;
        }
        RtpParameters parameters = rtpSender.getParameters();
        if (parameters.encodings.isEmpty()) {
            this.b.log("RtpSenderHelper", str + ": RtpParameters are not ready yet");
            return;
        }
        for (RtpParameters.Encoding encoding : parameters.encodings) {
            if (!Intrinsics.areEqual(encoding.maxBitrateBps, num)) {
                encoding.maxBitrateBps = num;
                z = true;
            }
            if (!Intrinsics.areEqual(encoding.numTemporalLayers, num2)) {
                encoding.numTemporalLayers = num2;
                z = true;
            }
            if (!Intrinsics.areEqual(encoding.maxFramerate, num3)) {
                encoding.maxFramerate = num3;
                z = true;
            }
        }
        if (parameters.degradationPreference != degradationPreference) {
            parameters.degradationPreference = degradationPreference;
            z = true;
        }
        if (!z) {
            this.b.log("RtpSenderHelper", "No " + str + " change detected. Ignore update");
            return;
        }
        if (rtpSender.setParameters(parameters)) {
            this.b.log("RtpSenderHelper", "Sender parameters for " + str + ": maxBitrate=" + num + ", numTemporalLayers=" + num2 + ", maxFramerate=" + num3 + ", degradationPreference=" + degradationPreference);
            return;
        }
        this.b.log("RtpSenderHelper", "Failed to set sender parameters for " + str + ": maxBitrate=" + num + ", numTemporalLayers=" + num2 + ", maxFramerate=" + num3 + ", degradationPreference=" + degradationPreference);
    }

    public final int getAudioMinBitrate() {
        return 6000;
    }

    public final int getSenderMaxBitrate(RtpSender rtpSender) {
        List<RtpParameters.Encoding> list;
        RtpParameters.Encoding encoding;
        if (rtpSender == null) {
            return 0;
        }
        try {
            RtpParameters parameters = rtpSender.getParameters();
            Integer num = (parameters == null || (list = parameters.encodings) == null || (encoding = (RtpParameters.Encoding) CollectionsKt.firstOrNull((List) list)) == null) ? null : encoding.maxBitrateBps;
            if (num == null) {
                return 0;
            }
            return num.intValue();
        } catch (Throwable th) {
            this.b.reportException("RtpSenderHelper", "Unable to get sender max bitrate", th);
            return 0;
        }
    }

    public final RtpSender setUpAudioSender(RtpSender sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        return a(sender, "audio");
    }

    public final RtpSender setUpAudioShareSender(RtpSender sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        return a(sender, "audio-share");
    }

    public final RtpSender setUpScreenShareSender(RtpSender sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        a(sender, "screen-share", DCAuthHelper.LOAD_AND_APPLY_TIMEOUT_MS, 2048000, null, false);
        return sender;
    }

    public final RtpSender setUpVideoSender(RtpSender sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        a(sender, "video", DCAuthHelper.LOAD_AND_APPLY_TIMEOUT_MS, 2048000, null, false);
        return sender;
    }

    public final void updateVideoSender(RtpSender rtpSender, boolean z, boolean z2, Integer num, Integer num2, Integer num3, RtpParameters.DegradationPreference degradationPreference) {
        Intrinsics.checkNotNullParameter(degradationPreference, "degradationPreference");
        a(rtpSender, z ? "screen-share" : "video", z2, num, num2, num3, degradationPreference);
    }

    public final RtpSender a(RtpSender rtpSender, String str) {
        Double bitratePriority;
        Integer maxBitrateConstraintBps;
        Integer minBitrateConstraintBps;
        CallParams.AudioAdaptationParams audioAdaptationParams = this.a;
        int iCoerceIn = (audioAdaptationParams == null || (minBitrateConstraintBps = audioAdaptationParams.getMinBitrateConstraintBps()) == null) ? 6000 : RangesKt.coerceIn(minBitrateConstraintBps.intValue(), 6000, 64000);
        CallParams.AudioAdaptationParams audioAdaptationParams2 = this.a;
        int iCoerceIn2 = (audioAdaptationParams2 == null || (maxBitrateConstraintBps = audioAdaptationParams2.getMaxBitrateConstraintBps()) == null) ? 48000 : RangesKt.coerceIn(maxBitrateConstraintBps.intValue(), 6000, 64000);
        CallParams.AudioAdaptationParams audioAdaptationParams3 = this.a;
        double dDoubleValue = (audioAdaptationParams3 == null || (bitratePriority = audioAdaptationParams3.getBitratePriority()) == null) ? 1.0d : bitratePriority.doubleValue();
        this.b.log("RtpSenderHelper", "set audio bitrate range to " + iCoerceIn + "-" + iCoerceIn2 + ", priority=" + dDoubleValue);
        a(rtpSender, str, iCoerceIn, iCoerceIn2, Double.valueOf(dDoubleValue), true);
        return rtpSender;
    }

    public final void a(RtpSender rtpSender, String str, int i, int i2, Double d, boolean z) {
        try {
            b(rtpSender, str, i, i2, d, z);
        } catch (Throwable th) {
            this.b.reportException("RtpSenderHelper", "Failed to set bitrate of " + str, th);
        }
    }

    public final void b(RtpSender rtpSender, String str, int i, int i2, Double d, boolean z) {
        if (rtpSender == null) {
            this.b.log("RtpSenderHelper", str + ": no sender");
            return;
        }
        RtpParameters parameters = rtpSender.getParameters();
        if (parameters.encodings.isEmpty()) {
            this.b.log("RtpSenderHelper", str + ": RtpParameters are not ready yet");
            return;
        }
        boolean z2 = false;
        for (RtpParameters.Encoding encoding : parameters.encodings) {
            Integer num = encoding.maxBitrateBps;
            if (num == null || num.intValue() != i2) {
                encoding.maxBitrateBps = Integer.valueOf(i2);
                z2 = true;
            }
            Integer num2 = encoding.minBitrateBps;
            if (num2 == null || num2.intValue() != i) {
                encoding.minBitrateBps = Integer.valueOf(i);
                z2 = true;
            }
            if (d != null && !Intrinsics.areEqual(encoding.bitratePriority, d)) {
                encoding.bitratePriority = d.doubleValue();
                z2 = true;
            }
            if (encoding.adaptiveAudioPacketTime != z) {
                encoding.adaptiveAudioPacketTime = z;
                z2 = true;
            }
        }
        if (!z2) {
            this.b.log("RtpSenderHelper", str + " encodings update not needed. bitrate=[" + i + "-" + i2 + "](bps),priority=" + d + ",adaptiveAudioPTime=" + z);
            return;
        }
        if (rtpSender.setParameters(parameters)) {
            this.b.log("RtpSenderHelper", str + " encodings update done. bitrate=[" + i + "-" + i2 + "](bps),priority=" + d + ",adaptiveAudioPTime=" + z);
            return;
        }
        this.b.log("RtpSenderHelper", str + " encodings update failed. bitrate=[" + i + "-" + i2 + "](bps),priority=" + d + ",adaptiveAudioPTime=" + z);
    }
}

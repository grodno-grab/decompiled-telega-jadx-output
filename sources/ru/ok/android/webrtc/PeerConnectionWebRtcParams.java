package ru.ok.android.webrtc;

import android.text.TextUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.CallParams;

/* JADX INFO: loaded from: classes5.dex */
public final class PeerConnectionWebRtcParams {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;
    public final Integer e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final String l;

    public static final class Builder {
        public String c;
        public String d;
        public Integer e;
        public String f;
        public boolean g;
        public boolean h;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean a = true;
        public boolean b = true;
        public boolean i = true;

        public final PeerConnectionWebRtcParams build() {
            return new PeerConnectionWebRtcParams(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.i, this.j, this.k, this.l, this.f, null);
        }

        public final Builder setAudioPipelineOffOnMuteEnabled(boolean z) {
            this.k = z;
            return this;
        }

        public final Builder setBonusFieldTrials(String str) {
            this.f = str;
            return this;
        }

        public final Builder setEarlyAudioPlayoutEnabled(boolean z) {
            this.g = z;
            return this;
        }

        public final Builder setEarlyAudioRecordingEnabled(boolean z) {
            this.h = z;
            return this;
        }

        public final Builder setOpusDREDEnabledP2p(boolean z) {
            this.i = z;
            return this;
        }

        public final Builder setOpusDREDEnabledServer(boolean z) {
            this.j = z;
            return this;
        }

        public final Builder setP2PREDEnabled(boolean z) {
            this.a = z;
            return this;
        }

        public final Builder setRttMultCapsMs(Integer num) {
            this.e = num;
            return this;
        }

        public final Builder setServerREDEnabled(boolean z) {
            this.b = z;
            return this;
        }

        public final Builder setSharedSocketDisabledForICE(boolean z) {
            this.l = z;
            return this;
        }

        public final Builder setTcpMarker(String str) {
            this.d = str;
            return this;
        }

        public final Builder setUdpMarker(String str) {
            this.c = str;
            return this;
        }
    }

    public PeerConnectionWebRtcParams(boolean z, boolean z2, String str, String str2, Integer num, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = num;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = z7;
        this.k = z8;
        this.l = str3;
    }

    public final String getFieldTrialsAsString(CallParams.AudioRedundancyParams audioRedundancyParams, CallParams.AudioAdaptationParams audioAdaptationParams, String str) {
        String str2 = ((Object) "WebRTC-IntelVP8/Enabled/") + "WebRTC-Audio-SendSideBwe/Enabled/WebRTC-SendSideBwe-WithOverhead/Enabled/WebRTC-FeedbackTimeout/Enabled/WebRTC-Bwe-SafeResetOnRouteChange/Enabled/";
        String str3 = ((Object) (((Object) str2) + ((this.a || this.b) ? "WebRTC-Audio-Red-For-Opus/Enabled-2/" : "WebRTC-Audio-Red-For-Opus/Disabled/"))) + "WebRTC-SpsPpsIdrIsH264Keyframe/Enabled/";
        if (!TextUtils.isEmpty(this.c)) {
            str3 = ((Object) str3) + "WebRTC-OK-StunCustomAttr/Enabled-" + this.c + "/";
        }
        if (!TextUtils.isEmpty(this.d)) {
            str3 = ((Object) str3) + "WebRTC-OK-TurnChannelDataMark/" + this.d + "/";
        }
        Integer num = this.e;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue < 0) {
                iIntValue = 1000;
            }
            str3 = ((Object) str3) + "WebRTC-RttMult/Enabled-1.0," + iIntValue + "/";
        }
        String str4 = ((Object) str3) + "WebRTC-Bwe-LossBasedBweV2/Enabled:true,CandidateFactors:1.02|1.0|0.95,DelayBasedCandidate:true,HigherBwBiasFactor:0.0002,HigherLogBwBiasFactor:0.02,ObservationDurationLowerBound:250ms,InstantUpperBoundBwBalance:75kbps,BwRampupUpperBoundFactor:1000000.0,InstantUpperBoundTemporalWeightFactor:0.9,TemporalWeightFactor:0.9,MaxIncreaseFactor:1.3,NewtonStepSize:0.75,InherentLossUpperBoundBwBalance:75kbps,LossThresholdOfHighBandwidthPreference:0.15,NotIncreaseIfInherentLossLessThanAverageLoss:true,_20230522/";
        if (this.f) {
            str4 = ((Object) str4) + "CallsSDK-Audio-EarlyStartPlayout/Enabled/";
        }
        if (this.g) {
            str4 = ((Object) str4) + "CallsSDK-Audio-EarlyStartRecording/Enabled/";
        }
        if (this.j) {
            str4 = ((Object) str4) + "CallsSDK-Audio-AudioProcessingOffOnMute/Enabled/";
        }
        if (audioRedundancyParams != null) {
            Boolean boolIsDREDWithFecEnabled = audioRedundancyParams.isDREDWithFecEnabled();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolIsDREDWithFecEnabled, bool)) {
                str4 = ((Object) str4) + "CallsSDK-Audio-OpusFECWithDRED/Enabled/";
            }
            if (Intrinsics.areEqual(audioRedundancyParams.isNoLaceEnabled(), bool)) {
                str4 = ((Object) str4) + "CallsSDK-Audio-OpusNOLACE/Enabled/";
            }
            if (audioRedundancyParams.getDREDSwitchBitrateBps() != null) {
                str4 = ((Object) str4) + "CallsSDK-Audio-OpusDREDByBitrate/Enabled:" + audioRedundancyParams.getDREDSwitchBitrateBps() + "/";
            }
            if (audioRedundancyParams.getMinAudioBitrateBps() != null) {
                str4 = ((Object) str4) + "CallsSDK-Audio-OpusAdapterMinBitrate/Enabled:" + audioRedundancyParams.getMinAudioBitrateBps() + "/";
            }
            if (Intrinsics.areEqual(audioRedundancyParams.isDREDLowBitrateEnabled(), bool)) {
                str4 = ((Object) (((Object) (((Object) str4) + "WebRTC-AdjustOpusBandwidth/Enabled/")) + "CallsSDK-DREDLowBitrate/Enabled/")) + "WebRTC-Audio-StableTargetAdaptation/Enabled/";
            }
        }
        if (audioAdaptationParams != null) {
            Integer minPayloadBitrateKBps = audioAdaptationParams.getMinPayloadBitrateKBps();
            int iIntValue2 = minPayloadBitrateKBps != null ? minPayloadBitrateKBps.intValue() : 6;
            Integer minEncoderBitrateKBps = audioAdaptationParams.getMinEncoderBitrateKBps();
            int iIntValue3 = minEncoderBitrateKBps != null ? minEncoderBitrateKBps.intValue() : 6;
            Boolean useSlowAdaptation = audioAdaptationParams.getUseSlowAdaptation();
            str4 = ((Object) str4) + "WebRTC-Audio-AdaptivePtime/enabled:true,min_payload_bitrate:" + iIntValue2 + "kbps,min_encoder_bitrate:" + iIntValue3 + "kbps,use_slow_adaptation:" + (useSlowAdaptation != null ? useSlowAdaptation.booleanValue() : true) + "/";
        }
        if (this.k) {
            str4 = ((Object) str4) + "CallsSDK-DisableSharedSocket/Enabled/";
        }
        String str5 = this.l;
        if (str5 != null && str5.length() != 0) {
            str4 = ((Object) str4) + this.l;
        }
        if (str == null || str.length() == 0) {
            return str4;
        }
        return ((Object) str4) + str;
    }

    public final boolean isEarlyAudioRecordingEnabled() {
        return this.g;
    }

    public final boolean isOpusDREDEnabled(boolean z) {
        return z ? this.h : this.i;
    }

    public final boolean isREDEnabledP2P() {
        return this.a;
    }

    public final boolean isREDEnabledServer() {
        return this.b;
    }
}

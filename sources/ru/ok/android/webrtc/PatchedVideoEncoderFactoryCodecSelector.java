package ru.ok.android.webrtc;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import okcalls.r2;
import org.json.JSONObject;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoEncoderFactory;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkCondition;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkConditionChange;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkState;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: loaded from: classes5.dex */
public final class PatchedVideoEncoderFactoryCodecSelector implements VideoEncoderFactory.VideoEncoderSelector, MediaAdaptation$EventListener {
    public static final Companion Companion = new Companion(null);
    public final PatchedVideoEncoderFactory a;
    public final CallEventualStatSender b;
    public final RTCLog c;
    public VideoCodecInfo d;
    public VideoCodecInfo e;
    public r2 f;
    public boolean g;
    public final Object h;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaAdaptation$NetworkCondition.values().length];
            try {
                iArr[MediaAdaptation$NetworkCondition.GOOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PatchedVideoEncoderFactoryCodecSelector(PatchedVideoEncoderFactory factory, CallEventualStatSender eventualStatSender, CallParams callParams, RTCLog logger) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = factory;
        this.b = eventualStatSender;
        this.c = logger;
        this.f = new r2(MediaAdaptation$NetworkCondition.GOOD, new MediaAdaptation$NetworkState(0.0d, 0.0d), false);
        this.g = true;
        this.h = new Object();
    }

    public final VideoCodecInfo a() {
        VideoCodecInfo videoCodecInfoA;
        if (this.e == null) {
            return null;
        }
        r2 r2Var = this.f;
        if (WhenMappings.$EnumSwitchMapping$0[r2Var.a.ordinal()] == 1) {
            videoCodecInfoA = this.e;
        } else if (r2Var.c) {
            VideoCodecInfo[] supportedHardwareCodecs = this.a.getSupportedHardwareCodecs();
            VideoCodecInfo videoCodecInfoA2 = a(supportedHardwareCodecs, "VP9");
            if (videoCodecInfoA2 == null) {
                videoCodecInfoA = a(supportedHardwareCodecs, "VP8");
                if (videoCodecInfoA == null) {
                    videoCodecInfoA = a(this.a.getSupportedSoftwareCodecs(), "VP8");
                }
            } else {
                videoCodecInfoA = videoCodecInfoA2;
            }
        } else {
            videoCodecInfoA = a(this.a.getSupportedSoftwareCodecs(), "VP8");
            if (videoCodecInfoA == null) {
                this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Software VP8 encoder not found");
            }
        }
        if (Intrinsics.areEqual(videoCodecInfoA, this.d)) {
            return null;
        }
        VideoCodecInfo videoCodecInfo = this.d;
        String str = videoCodecInfo != null ? videoCodecInfo.name : null;
        if (str == null) {
            str = "";
        }
        String str2 = videoCodecInfoA != null ? videoCodecInfoA.name : null;
        a(str, str2 != null ? str2 : "");
        return videoCodecInfoA;
    }

    public final boolean isSoftwareCodecProhibited(VideoCodecInfo codec) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        boolean zAreEqual = Intrinsics.areEqual(codec.name, "VP9");
        this.c.log("PatchedVideoEncoderFactoryCodecSelector", "isSoftwareCodecProhibited check for: " + codec + ", resulted as " + zAreEqual);
        return zAreEqual;
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public VideoCodecInfo onAvailableBitrate(int i) {
        return a();
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public void onCurrentEncoder(VideoCodecInfo videoCodecInfo) {
        if (this.e == null && videoCodecInfo != null) {
            this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Encoder  " + videoCodecInfo + " was selected as default");
            this.e = videoCodecInfo;
        }
        this.d = videoCodecInfo;
        this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Codec selected: " + videoCodecInfo + " for condition " + this.f);
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public VideoCodecInfo onEncoderBroken() {
        if (Intrinsics.areEqual(this.d, this.e)) {
            VideoCodecInfo videoCodecInfo = this.e;
            if (videoCodecInfo != null) {
                this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Default encoder " + videoCodecInfo + " was broken. reset");
            }
            this.e = null;
        }
        VideoCodecInfo videoCodecInfo2 = this.d;
        if (videoCodecInfo2 != null) {
            this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Current encoder " + videoCodecInfo2 + " was broken. reset");
        }
        this.d = null;
        return a();
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener
    public void onNetworkConditionChanged(MediaAdaptation$NetworkConditionChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Network condition did change. New condition is " + change);
        synchronized (this.h) {
            this.f = new r2(change.getCondition(), change.getState(), change.getPreferHardwarePVXEncoder());
            this.g = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public VideoCodecInfo onResolutionChange(int i, int i2) {
        return a();
    }

    public static VideoCodecInfo a(VideoCodecInfo[] videoCodecInfoArr, String str) {
        if (videoCodecInfoArr != null) {
            for (VideoCodecInfo videoCodecInfo : videoCodecInfoArr) {
                if (Intrinsics.areEqual(videoCodecInfo.name, str)) {
                    return videoCodecInfo;
                }
            }
        }
        return null;
    }

    public final void a(String str, String str2) {
        r2 r2Var;
        this.c.log("PatchedVideoEncoderFactoryCodecSelector", "Selected encoder \"" + str2 + "\" differs from current one \"" + str + "\". Let us suggest an update");
        synchronized (this.h) {
            if (this.g) {
                r2Var = null;
            } else {
                this.g = true;
                r2Var = this.f;
            }
        }
        if (r2Var != null) {
            CallEventualStatSender callEventualStatSender = this.b;
            String string = new JSONObject().put("rtt", this.f.b.getRoundTripTimeMs()).put("loss", MathKt.roundToInt(this.f.b.getLostPacketsFraction() * ((double) 100))).put("network_quality", this.f.a.getKey()).put("codec_old", str).put("codec_new", str2).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CallEventualStatSender.send$default(callEventualStatSender, "video_encoder_changed_by_network_adapter", EventItemValue.StringValue.m18373boximpl(EventItemValue.StringValue.m18374constructorimpl(string)), null, 4, null);
        }
    }
}

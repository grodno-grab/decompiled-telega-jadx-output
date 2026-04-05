package ru.ok.android.webrtc.stat.call.internal;

import android.os.SystemClock;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okcalls.h2;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.SsrcsReset;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.SsrcUtils;
import ru.ok.android.webrtc.stat.utils.BitrateCalc;
import ru.ok.android.webrtc.stat.utils.LossCalc;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectivityTracker {
    public final CallAnalytics a;
    public final RTCLog b;
    public final Config c;
    public final BitrateCalc d;
    public double e;
    public final LossCalc f;
    public double g;
    public final SsrcsReset h;
    public volatile boolean i;
    public volatile boolean j;

    public ConnectivityTracker(CallAnalytics analytics, RTCLog logger, Config config) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = analytics;
        this.b = logger;
        this.c = config;
        this.d = new BitrateCalc();
        this.f = new LossCalc();
        this.g = 1.0d;
        this.h = new SsrcsReset();
        logger.log("CallAnalyticsLoggerConnectivityTracker", "Configuration: " + config);
    }

    public final void a() {
        if (!this.i || !this.j || this.g > this.c.getMaxLoss() || this.e < this.c.getMinBandwidth()) {
            if (this.a.isIdle$webrtc_android_sdk_release()) {
                a("Disable upload analytics");
            } else {
                a("Already disabled");
            }
            this.a.setIdle(false);
            return;
        }
        if (this.a.isIdle$webrtc_android_sdk_release()) {
            a("Already enabled");
        } else {
            a("Enable upload analytics");
        }
        this.a.setIdle(true);
    }

    public final boolean isPeerConnectionConnected() {
        return this.j;
    }

    public final boolean onPeerConnectionConnectedChange(boolean z) {
        if (this.j == z) {
            return false;
        }
        this.j = z;
        if (z) {
            a();
            return true;
        }
        this.d.reset();
        this.f.reset();
        this.g = 1.0d;
        this.e = 0.0d;
        return true;
    }

    public final void onRtcStats(RTCStat rtcStat) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        if (this.c.isEnabled()) {
            List ssrcs = rtcStat.ssrcs;
            Intrinsics.checkNotNullExpressionValue(ssrcs, "ssrcs");
            Ssrc.AudioSend audioSend = null;
            Object obj = null;
            if (!this.h.shouldReset(ssrcs)) {
                List listOutgoingAudio = SsrcUtils.outgoingAudio(ssrcs);
                Intrinsics.checkNotNullExpressionValue(listOutgoingAudio, "outgoingAudio(...)");
                Iterator it = listOutgoingAudio.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Ssrc.AudioSend audioSend2 = (Ssrc.AudioSend) next;
                    if (audioSend2 != null ? Intrinsics.areEqual(audioSend2.isMediaShare, Boolean.FALSE) : false) {
                        obj = next;
                        break;
                    }
                }
                audioSend = (Ssrc.AudioSend) obj;
            }
            double dUpdate = 1.0d;
            if (audioSend == null) {
                this.d.reset();
                this.f.reset();
                this.g = 1.0d;
                this.e = 0.0d;
                a();
                return;
            }
            BigInteger bigInteger = audioSend.bytesSent;
            this.e = Math.max(bigInteger != null ? this.d.update(bigInteger.longValue(), SystemClock.elapsedRealtime()) : 0.0d, audioSend.targetBitrate != null ? r11.longValue() : 0.0d);
            BigInteger bigInteger2 = audioSend.packetsLost;
            if (bigInteger2 != null && audioSend.packetsSent != null) {
                dUpdate = this.f.update(bigInteger2.longValue(), audioSend.packetsSent.longValue());
            }
            this.g = dUpdate;
            a();
        }
    }

    public final void onSignalingConnectedChange(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        if (this.c.isEnabled()) {
            a();
        }
    }

    public static final class Config {
        public final boolean a;
        public final double b;
        public final double c;

        public Config(boolean z, double d, double d2) {
            this.a = z;
            this.b = d;
            this.c = d2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.a == config.a && Double.compare(this.b, config.b) == 0 && Double.compare(this.c, config.c) == 0;
        }

        public final double getMaxLoss() {
            return this.b;
        }

        public final double getMinBandwidth() {
            return this.c;
        }

        public int hashCode() {
            return Double.hashCode(this.c) + h2.a(this.b, Boolean.hashCode(this.a) * 31, 31);
        }

        public final boolean isEnabled() {
            return this.a;
        }

        public String toString() {
            return "Config(isEnabled=" + this.a + ", maxLoss=" + this.b + ", minBandwidth=" + this.c + ")";
        }

        public Config(boolean z, Double d, Double d2) {
            this(z, d != null ? d.doubleValue() : 0.01d, d2 != null ? d2.doubleValue() : 48000.0d);
        }
    }

    public final void a(String str) {
        RTCLog rTCLog = this.b;
        boolean z = this.i;
        boolean z2 = this.j;
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.e)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.g)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        rTCLog.log("CallAnalyticsLoggerConnectivityTracker", str + ": signaling_connected=" + z + ", pc_connected=" + z2 + ", bitrate=" + str2 + ", loss=" + str3);
    }
}

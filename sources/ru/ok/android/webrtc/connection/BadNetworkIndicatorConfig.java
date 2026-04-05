package ru.ok.android.webrtc.connection;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.topology.direct.CalcNetworkStatusConfig;
import ru.ok.android.webrtc.topology.direct.ReportNetworkStatusConfig;

/* JADX INFO: loaded from: classes5.dex */
public final class BadNetworkIndicatorConfig {
    public static final Companion Companion = new Companion(null);
    public static final BadNetworkIndicatorConfig DEFAULT = new BadNetworkIndicatorConfig(null, null, new SignalingConfig(false, false), new DebugLoggingConfig(false, false));
    public final SignalingConfig c;
    public final DebugLoggingConfig d;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final class DebugLoggingConfig {
        public final boolean a;
        public final boolean b;

        public DebugLoggingConfig(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public static void a(boolean z, RTCLog rTCLog, String str, String str2) {
            if (z) {
                rTCLog.log("BadNetworkIndicatorConfig", "[" + str + "]: " + str2);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DebugLoggingConfig)) {
                return false;
            }
            DebugLoggingConfig debugLoggingConfig = (DebugLoggingConfig) obj;
            return this.a == debugLoggingConfig.a && this.b == debugLoggingConfig.b;
        }

        public int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
        }

        public final void log(RTCLog logger, String tag, String msg) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            a(this.a, logger, tag, msg);
        }

        public final void logV(RTCLog logger, String tag, String msg) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            a(this.b, logger, tag, msg);
        }

        public String toString() {
            return "DebugLoggingConfig(debugLogging=" + this.a + ", debugVerboseLogging=" + this.b + ")";
        }
    }

    public static final class SignalingConfig {
        public final boolean a;
        public final boolean b;

        public SignalingConfig(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SignalingConfig)) {
                return false;
            }
            SignalingConfig signalingConfig = (SignalingConfig) obj;
            return this.a == signalingConfig.a && this.b == signalingConfig.b;
        }

        public final boolean getDcReportNetworkStatEnabled() {
            return this.a;
        }

        public final boolean getProducerCommandV3() {
            return this.b;
        }

        public int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
        }

        public String toString() {
            return "SignalingConfig(dcReportNetworkStatEnabled=" + this.a + ", producerCommandV3=" + this.b + ")";
        }
    }

    public BadNetworkIndicatorConfig(CalcNetworkStatusConfig calcNetworkStatusConfig, ReportNetworkStatusConfig reportNetworkStatusConfig, SignalingConfig signalingConfig, DebugLoggingConfig debugLoggingConfig) {
        Intrinsics.checkNotNullParameter(signalingConfig, "signalingConfig");
        Intrinsics.checkNotNullParameter(debugLoggingConfig, "debugLoggingConfig");
        this.c = signalingConfig;
        this.d = debugLoggingConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BadNetworkIndicatorConfig)) {
            return false;
        }
        BadNetworkIndicatorConfig badNetworkIndicatorConfig = (BadNetworkIndicatorConfig) obj;
        badNetworkIndicatorConfig.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.c, badNetworkIndicatorConfig.c) && Intrinsics.areEqual(this.d, badNetworkIndicatorConfig.d);
    }

    public final CalcNetworkStatusConfig getCalcNetworkStatusConfig() {
        return null;
    }

    public final DebugLoggingConfig getDebugLoggingConfig() {
        return this.d;
    }

    public final ReportNetworkStatusConfig getReportNetworkStatusConfig() {
        return null;
    }

    public final SignalingConfig getSignalingConfig() {
        return this.c;
    }

    public int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public String toString() {
        return "BadNetworkIndicatorConfig(calcNetworkStatusConfig=" + ((Object) null) + ", reportNetworkStatusConfig=" + ((Object) null) + ", signalingConfig=" + this.c + ", debugLoggingConfig=" + this.d + ")";
    }
}

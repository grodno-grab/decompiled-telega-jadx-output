package ru.ok.android.webrtc.mediaadaptation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okcalls.h2;
import okcalls.n;
import okcalls.x0;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaAdaptationConfig {
    public static final Companion Companion = new Companion(null);
    public final BadNetworkCondition a;
    public final GoodNetworkCondition b;

    public static final class BadNetworkCondition {
        public final double a;
        public final double b;
        public final double c;
        public final double d;
        public final double e;
        public final int f;
        public final int g;
        public final boolean h;
        public final boolean i;
        public final boolean j;
        public final boolean k;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BadNetworkCondition)) {
                return false;
            }
            BadNetworkCondition badNetworkCondition = (BadNetworkCondition) obj;
            return Double.compare(this.a, badNetworkCondition.a) == 0 && Double.compare(this.b, badNetworkCondition.b) == 0 && Double.compare(this.c, badNetworkCondition.c) == 0 && Double.compare(this.d, badNetworkCondition.d) == 0 && Double.compare(this.e, badNetworkCondition.e) == 0 && this.f == badNetworkCondition.f && this.g == badNetworkCondition.g && this.h == badNetworkCondition.h && this.i == badNetworkCondition.i && this.j == badNetworkCondition.j && this.k == badNetworkCondition.k;
        }

        public final boolean getLimitBitrate() {
            return this.j;
        }

        public final boolean getLimitFrameSize() {
            return this.i;
        }

        public final double getLostPacketsLimitForRttAboveLowBound() {
            return this.c;
        }

        public final double getLostPacketsLimitForRttBelowLowBound() {
            return this.b;
        }

        public final boolean getPreferHardwareVPXEncoder() {
            return this.h;
        }

        public final double getRttEnterLevel2Mode() {
            return this.d;
        }

        public final double getRttLeaveLevel2Mode() {
            return this.e;
        }

        public final double getRttThreshold() {
            return this.a;
        }

        public final boolean getSetTemporalLayers() {
            return this.k;
        }

        public final int getVideoBitrateLevel1K() {
            return this.f;
        }

        public final int getVideoBitrateLevel2K() {
            return this.g;
        }

        public int hashCode() {
            return Boolean.hashCode(this.k) + n.a(this.j, n.a(this.i, n.a(this.h, x0.a(this.g, x0.a(this.f, h2.a(this.e, h2.a(this.d, h2.a(this.c, h2.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            return "BadNetworkCondition(rttThreshold=" + this.a + ", lostPacketsLimitForRttBelowLowBound=" + this.b + ", lostPacketsLimitForRttAboveLowBound=" + this.c + ", rttEnterLevel2Mode=" + this.d + ", rttLeaveLevel2Mode=" + this.e + ", videoBitrateLevel1K=" + this.f + ", videoBitrateLevel2K=" + this.g + ", preferHardwareVPXEncoder=" + this.h + ", limitFrameSize=" + this.i + ", limitBitrate=" + this.j + ", setTemporalLayers=" + this.k + ")";
        }

        public BadNetworkCondition(double d, double d2, double d3, double d4, double d5, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
            this.a = d;
            this.b = d2;
            this.c = d3;
            this.d = d4;
            this.e = d5;
            this.f = i;
            this.g = i2;
            this.h = z;
            this.i = z2;
            this.j = z3;
            this.k = z4;
        }

        public /* synthetic */ BadNetworkCondition(double d, double d2, double d3, double d4, double d5, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 120.0d : d, (i3 & 2) != 0 ? 0.04d : d2, (i3 & 4) == 0 ? d3 : 0.04d, (i3 & 8) != 0 ? 1000.0d : d4, (i3 & 16) != 0 ? 700.0d : d5, (i3 & 32) != 0 ? 500 : i, (i3 & 64) != 0 ? 300 : i2, (i3 & 128) != 0 ? true : z, (i3 & 256) != 0 ? false : z2, (i3 & 512) == 0 ? z3 : false, (i3 & 1024) != 0 ? true : z4);
        }
    }

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final class GoodNetworkCondition {
        public final double a;
        public final double b;
        public final double c;
        public final double d;
        public final long e;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GoodNetworkCondition)) {
                return false;
            }
            GoodNetworkCondition goodNetworkCondition = (GoodNetworkCondition) obj;
            return Double.compare(this.a, goodNetworkCondition.a) == 0 && Double.compare(this.b, goodNetworkCondition.b) == 0 && Double.compare(this.c, goodNetworkCondition.c) == 0 && Double.compare(this.d, goodNetworkCondition.d) == 0 && this.e == goodNetworkCondition.e;
        }

        public final double getLostPacketsLimitForRttHighBound() {
            return this.d;
        }

        public final double getLostPacketsLimitForRttLowBound() {
            return this.b;
        }

        public final long getRecoveryTimeoutMs() {
            return this.e;
        }

        public final double getRttHighBound() {
            return this.c;
        }

        public final double getRttLowBound() {
            return this.a;
        }

        public int hashCode() {
            return Long.hashCode(this.e) + h2.a(this.d, h2.a(this.c, h2.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
        }

        public String toString() {
            return "GoodNetworkCondition(rttLowBound=" + this.a + ", lostPacketsLimitForRttLowBound=" + this.b + ", rttHighBound=" + this.c + ", lostPacketsLimitForRttHighBound=" + this.d + ", recoveryTimeoutMs=" + this.e + ")";
        }

        public GoodNetworkCondition(double d, double d2, double d3, double d4, long j) {
            this.a = d;
            this.b = d2;
            this.c = d3;
            this.d = d4;
            this.e = j;
        }

        public /* synthetic */ GoodNetworkCondition(double d, double d2, double d3, double d4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 90.0d : d, (i & 2) != 0 ? 0.02d : d2, (i & 4) != 0 ? 700.0d : d3, (i & 8) == 0 ? d4 : 0.02d, (i & 16) != 0 ? 30000L : j);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaAdaptationConfig)) {
            return false;
        }
        MediaAdaptationConfig mediaAdaptationConfig = (MediaAdaptationConfig) obj;
        return Intrinsics.areEqual(this.a, mediaAdaptationConfig.a) && Intrinsics.areEqual(this.b, mediaAdaptationConfig.b);
    }

    public final BadNetworkCondition getBadNetwork() {
        return this.a;
    }

    public final GoodNetworkCondition getGoodNetwork() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return "MediaAdaptationConfig(badNetwork=" + this.a + ", goodNetwork=" + this.b + ")";
    }

    public final boolean validate$webrtc_android_sdk_release(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (this.a.getRttLeaveLevel2Mode() <= 0.0d) {
            String str = "Invalid badNetwork.rttLeaveLevel2Mode: " + this.a.getRttLeaveLevel2Mode() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str, new RuntimeException(str));
            return false;
        }
        if (this.a.getRttEnterLevel2Mode() <= 0.0d) {
            String str2 = "Invalid badNetwork.rttEnterLevel2Mode: " + this.a.getRttEnterLevel2Mode() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str2, new RuntimeException(str2));
            return false;
        }
        if (this.a.getRttThreshold() <= 0.0d) {
            String str3 = "Invalid badNetwork.rttThreshold: " + this.a.getRttThreshold() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str3, new RuntimeException(str3));
            return false;
        }
        if (this.a.getRttThreshold() >= this.a.getRttEnterLevel2Mode()) {
            String str4 = "Invalid badNetwork.rttThreshold: " + this.a.getRttThreshold() + " Must be < badNetwork.rttEnterLevel2Mode (" + this.a.getRttEnterLevel2Mode() + ")";
            logger.reportException("MediaAdaptation", str4, new RuntimeException(str4));
            return false;
        }
        if (this.a.getRttLeaveLevel2Mode() >= this.a.getRttEnterLevel2Mode()) {
            String str5 = "Invalid badNetwork.rttLeaveLevel2Mode: " + this.a.getRttLeaveLevel2Mode() + " Must be < badNetwork.rttEnterLevel2Mode (" + this.a.getRttEnterLevel2Mode() + ")";
            logger.reportException("MediaAdaptation", str5, new RuntimeException(str5));
            return false;
        }
        if (this.a.getLostPacketsLimitForRttBelowLowBound() <= 0.0d) {
            String str6 = "Invalid badNetwork.lostPacketsLimitForRttBelowLowBound: " + this.a.getLostPacketsLimitForRttBelowLowBound() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str6, new RuntimeException(str6));
            return false;
        }
        if (this.a.getLostPacketsLimitForRttAboveLowBound() <= 0.0d) {
            String str7 = "Invalid badNetwork.lostPacketsLimitForRttAboveLowBound: " + this.a.getLostPacketsLimitForRttAboveLowBound() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str7, new RuntimeException(str7));
            return false;
        }
        if (this.b.getRttLowBound() >= this.b.getRttHighBound()) {
            String str8 = "Invalid goodNetwork.rttLowBound: " + this.b.getRttLowBound() + " Must be < goodNetwork.rttHighBound (" + this.b.getRttHighBound() + ")";
            logger.reportException("MediaAdaptation", str8, new RuntimeException(str8));
            return false;
        }
        if (this.b.getLostPacketsLimitForRttLowBound() <= 0.0d) {
            String str9 = "Invalid badNetwork.lostPacketsLimitForRttLowBound: " + this.b.getLostPacketsLimitForRttLowBound() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str9, new RuntimeException(str9));
            return false;
        }
        if (this.b.getLostPacketsLimitForRttHighBound() <= 0.0d) {
            String str10 = "Invalid badNetwork.lostPacketsLimitForRttHighBound: " + this.b.getLostPacketsLimitForRttHighBound() + " Must be >= 0";
            logger.reportException("MediaAdaptation", str10, new RuntimeException(str10));
            return false;
        }
        if (this.a.getVideoBitrateLevel1K() < 0) {
            String str11 = "Invalid badNetwork.videoBitrateLevel1K : " + this.a.getVideoBitrateLevel1K() + " Must be >= 0 (" + this.a.getRttLeaveLevel2Mode() + ")";
            logger.reportException("MediaAdaptation", str11, new RuntimeException(str11));
            return false;
        }
        if (this.a.getVideoBitrateLevel2K() <= this.a.getVideoBitrateLevel1K()) {
            return true;
        }
        String str12 = "Invalid badNetwork.videoBitrateLevel2K : " + this.a.getVideoBitrateLevel2K() + " Must be <= (" + this.a.getVideoBitrateLevel1K() + ")";
        logger.reportException("MediaAdaptation", str12, new RuntimeException(str12));
        return false;
    }

    public MediaAdaptationConfig(BadNetworkCondition badNetwork, GoodNetworkCondition goodNetwork) {
        Intrinsics.checkNotNullParameter(badNetwork, "badNetwork");
        Intrinsics.checkNotNullParameter(goodNetwork, "goodNetwork");
        this.a = badNetwork;
        this.b = goodNetwork;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ MediaAdaptationConfig(ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig.BadNetworkCondition r21, ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig.GoodNetworkCondition r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r20 = this;
            r0 = r23 & 1
            if (r0 == 0) goto L21
            ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig$BadNetworkCondition r0 = new ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig$BadNetworkCondition
            r1 = r0
            r18 = 2047(0x7ff, float:2.868E-42)
            r19 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r1.<init>(r2, r4, r6, r8, r10, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L23
        L21:
            r0 = r21
        L23:
            r1 = r23 & 2
            if (r1 == 0) goto L3d
            ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig$GoodNetworkCondition r1 = new ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig$GoodNetworkCondition
            r13 = 31
            r14 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11, r13, r14)
            r2 = r20
            goto L41
        L3d:
            r2 = r20
            r1 = r22
        L41:
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig.<init>(ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig$BadNetworkCondition, ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig$GoodNetworkCondition, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

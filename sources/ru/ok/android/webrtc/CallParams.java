package ru.ok.android.webrtc;

import android.os.Build;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okcalls.x0;
import org.telegram.tgnet.TLObject;
import org.webrtc.PeerConnection;
import ru.ok.android.externcalls.sdk.exception.Domain;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig;
import ru.ok.android.webrtc.stat.NegotiationError;

/* JADX INFO: loaded from: classes5.dex */
public final class CallParams {
    public final boolean A;
    public final BadNetworkIndicatorConfig B;
    public final boolean C;
    public final boolean D;
    public final Experiments E;
    public final AudioRedundancyParams F;
    public final AudioAdaptationParams G;
    public final Bitrates a;
    public final boolean b;
    public final boolean c;
    public final Timeouts d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final List j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final String[] r;
    public final String[] s;
    public final boolean t;
    public final boolean u;
    public final MediaAdaptation v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    public static final class AudioAdaptationParams {
        public Integer a;
        public Integer b;
        public Boolean c;
        public Integer d;
        public Integer e;
        public Double f;
        public Integer g;
        public Integer h;

        public static /* synthetic */ AudioAdaptationParams copy$default(AudioAdaptationParams audioAdaptationParams, Integer num, Integer num2, Boolean bool, Integer num3, Integer num4, Double d, Integer num5, Integer num6, int i, Object obj) {
            return audioAdaptationParams.copy((i & 1) != 0 ? audioAdaptationParams.a : num, (i & 2) != 0 ? audioAdaptationParams.b : num2, (i & 4) != 0 ? audioAdaptationParams.c : bool, (i & 8) != 0 ? audioAdaptationParams.d : num3, (i & 16) != 0 ? audioAdaptationParams.e : num4, (i & 32) != 0 ? audioAdaptationParams.f : d, (i & 64) != 0 ? audioAdaptationParams.g : num5, (i & 128) != 0 ? audioAdaptationParams.h : num6);
        }

        public final AudioAdaptationParams copy(Integer num, Integer num2, Boolean bool, Integer num3, Integer num4, Double d, Integer num5, Integer num6) {
            return new AudioAdaptationParams(num, num2, bool, num3, num4, d, num5, num6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioAdaptationParams)) {
                return false;
            }
            AudioAdaptationParams audioAdaptationParams = (AudioAdaptationParams) obj;
            return Intrinsics.areEqual(this.a, audioAdaptationParams.a) && Intrinsics.areEqual(this.b, audioAdaptationParams.b) && Intrinsics.areEqual(this.c, audioAdaptationParams.c) && Intrinsics.areEqual(this.d, audioAdaptationParams.d) && Intrinsics.areEqual(this.e, audioAdaptationParams.e) && Intrinsics.areEqual(this.f, audioAdaptationParams.f) && Intrinsics.areEqual(this.g, audioAdaptationParams.g) && Intrinsics.areEqual(this.h, audioAdaptationParams.h);
        }

        public final Double getBitratePriority() {
            return this.f;
        }

        public final Integer getMaxBitrateConstraintBps() {
            return this.e;
        }

        public final Integer getMinBitrateConstraintBps() {
            return this.d;
        }

        public final Integer getMinEncoderBitrateKBps() {
            return this.a;
        }

        public final Integer getMinPayloadBitrateKBps() {
            return this.b;
        }

        public final Integer getPTimeMaxMs() {
            return this.h;
        }

        public final Integer getPTimeMinMs() {
            return this.g;
        }

        public final Boolean getUseSlowAdaptation() {
            return this.c;
        }

        public int hashCode() {
            Integer num = this.a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.b;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Boolean bool = this.c;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num3 = this.d;
            int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.e;
            int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Double d = this.f;
            int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
            Integer num5 = this.g;
            int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.h;
            return iHashCode7 + (num6 != null ? num6.hashCode() : 0);
        }

        public String toString() {
            return "AudioAdaptationParams(minEncoderBitrateKBps=" + this.a + ", minPayloadBitrateKBps=" + this.b + ", useSlowAdaptation=" + this.c + ", minBitrateConstraintBps=" + this.d + ", maxBitrateConstraintBps=" + this.e + ", bitratePriority=" + this.f + ", pTimeMinMs=" + this.g + ", pTimeMaxMs=" + this.h + ")";
        }

        public AudioAdaptationParams(Integer num, Integer num2, Boolean bool, Integer num3, Integer num4, Double d, Integer num5, Integer num6) {
            this.a = num;
            this.b = num2;
            this.c = bool;
            this.d = num3;
            this.e = num4;
            this.f = d;
            this.g = num5;
            this.h = num6;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AudioAdaptationParams(Integer num, Integer num2, Boolean bool, Integer num3, Integer num4, Double d, Integer num5, Integer num6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? num : num, (i & 2) == 0 ? num2 : 16, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : num4, (i & 32) != 0 ? null : d, (i & 64) != 0 ? null : num5, (i & 128) == 0 ? num6 : null);
        }
    }

    public static final class AudioRedundancyParams {
        public Boolean a;
        public Boolean b;
        public Boolean c;
        public Integer d;
        public Integer e;

        public static /* synthetic */ AudioRedundancyParams copy$default(AudioRedundancyParams audioRedundancyParams, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = audioRedundancyParams.a;
            }
            if ((i & 2) != 0) {
                bool2 = audioRedundancyParams.b;
            }
            Boolean bool4 = bool2;
            if ((i & 4) != 0) {
                bool3 = audioRedundancyParams.c;
            }
            Boolean bool5 = bool3;
            if ((i & 8) != 0) {
                num = audioRedundancyParams.d;
            }
            Integer num3 = num;
            if ((i & 16) != 0) {
                num2 = audioRedundancyParams.e;
            }
            return audioRedundancyParams.copy(bool, bool4, bool5, num3, num2);
        }

        public final AudioRedundancyParams copy(Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2) {
            return new AudioRedundancyParams(bool, bool2, bool3, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioRedundancyParams)) {
                return false;
            }
            AudioRedundancyParams audioRedundancyParams = (AudioRedundancyParams) obj;
            return Intrinsics.areEqual(this.a, audioRedundancyParams.a) && Intrinsics.areEqual(this.b, audioRedundancyParams.b) && Intrinsics.areEqual(this.c, audioRedundancyParams.c) && Intrinsics.areEqual(this.d, audioRedundancyParams.d) && Intrinsics.areEqual(this.e, audioRedundancyParams.e);
        }

        public final Integer getDREDSwitchBitrateBps() {
            return this.e;
        }

        public final Integer getMinAudioBitrateBps() {
            return this.d;
        }

        public int hashCode() {
            Boolean bool = this.a;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.b;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.c;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Integer num = this.d;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.e;
            return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        }

        public final Boolean isDREDLowBitrateEnabled() {
            return this.c;
        }

        public final Boolean isDREDWithFecEnabled() {
            return this.b;
        }

        public final Boolean isNoLaceEnabled() {
            return this.a;
        }

        public String toString() {
            return "AudioRedundancyParams(isNoLaceEnabled=" + this.a + ", isDREDWithFecEnabled=" + this.b + ", isDREDLowBitrateEnabled=" + this.c + ", minAudioBitrateBps=" + this.d + ", dREDSwitchBitrateBps=" + this.e + ")";
        }

        public AudioRedundancyParams(Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2) {
            this.a = bool;
            this.b = bool2;
            this.c = bool3;
            this.d = num;
            this.e = num2;
        }

        public /* synthetic */ AudioRedundancyParams(Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Boolean.TRUE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2, (i & 4) != 0 ? Boolean.TRUE : bool3, (i & 8) != 0 ? 16000 : num, (i & 16) != 0 ? null : num2);
        }
    }

    public static final class Bitrates {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public Bitrates(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bitrates)) {
                return false;
            }
            Bitrates bitrates = (Bitrates) obj;
            return this.a == bitrates.a && this.b == bitrates.b && this.c == bitrates.c && this.d == bitrates.d && this.e == bitrates.e && this.f == bitrates.f && this.g == bitrates.g && this.h == bitrates.h && this.i == bitrates.i;
        }

        public final int getBitrateAudio2g() {
            return this.f;
        }

        public final int getBitrateAudio3g() {
            return this.g;
        }

        public final int getBitrateAudioLte() {
            return this.h;
        }

        public final int getBitrateAudioWifi() {
            return this.i;
        }

        public final int getBitrateVideo2g() {
            return this.a;
        }

        public final int getBitrateVideo3g() {
            return this.b;
        }

        public final int getBitrateVideoLte() {
            return this.c;
        }

        public final int getBitrateVideoWifi() {
            return this.d;
        }

        public int hashCode() {
            return Integer.hashCode(this.i) + x0.a(this.h, x0.a(this.g, x0.a(this.f, x0.a(this.e, x0.a(this.d, x0.a(this.c, x0.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            return "Bitrates(bitrateVideo2g=" + this.a + ", bitrateVideo3g=" + this.b + ", bitrateVideoLte=" + this.c + ", bitrateVideoWifi=" + this.d + ", bitrateAudioMin=" + this.e + ", bitrateAudio2g=" + this.f + ", bitrateAudio3g=" + this.g + ", bitrateAudioLte=" + this.h + ", bitrateAudioWifi=" + this.i + ")";
        }
    }

    public static final class Experiments {
        public boolean A;
        public boolean B;
        public boolean C;
        public boolean D;
        public Integer E;
        public boolean F;
        public boolean G;
        public Domain H;
        public boolean I;
        public boolean J;
        public boolean K;
        public boolean L;
        public boolean M;
        public boolean N;
        public boolean O;
        public boolean P;
        public boolean Q;
        public String R;
        public boolean S;
        public boolean T;
        public boolean U;
        public boolean a;
        public boolean b;
        public float c;
        public float d;
        public int e;
        public Timeouts f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public Double p;
        public Double q;
        public String r;
        public AudioAdaptationParams s;
        public AudioRedundancyParams t;
        public PeerConnection.IceTransportsType u;
        public PeerConnection.VpnPreference v;
        public boolean w;
        public boolean x;
        public NegotiationError.Type y;
        public boolean z;

        public Experiments() {
            this(false, false, 0.0f, 0.0f, 0, null, false, false, false, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, null, false, false, false, false, false, null, false, false, null, false, false, false, false, false, false, false, false, false, null, false, false, false, -1, 32767, null);
        }

        public static /* synthetic */ Experiments copy$default(Experiments experiments, boolean z, boolean z2, float f, float f2, int i, Timeouts timeouts, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Double d, Double d2, String str, AudioAdaptationParams audioAdaptationParams, AudioRedundancyParams audioRedundancyParams, PeerConnection.IceTransportsType iceTransportsType, PeerConnection.VpnPreference vpnPreference, boolean z12, boolean z13, NegotiationError.Type type, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Integer num, boolean z19, boolean z20, Domain domain, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, String str2, boolean z30, boolean z31, boolean z32, int i2, int i3, Object obj) {
            return experiments.copy((i2 & 1) != 0 ? experiments.a : z, (i2 & 2) != 0 ? experiments.b : z2, (i2 & 4) != 0 ? experiments.c : f, (i2 & 8) != 0 ? experiments.d : f2, (i2 & 16) != 0 ? experiments.e : i, (i2 & 32) != 0 ? experiments.f : timeouts, (i2 & 64) != 0 ? experiments.g : z3, (i2 & 128) != 0 ? experiments.h : z4, (i2 & 256) != 0 ? experiments.i : z5, (i2 & 512) != 0 ? experiments.j : z6, (i2 & 1024) != 0 ? experiments.k : z7, (i2 & 2048) != 0 ? experiments.l : z8, (i2 & 4096) != 0 ? experiments.m : z9, (i2 & 8192) != 0 ? experiments.n : z10, (i2 & 16384) != 0 ? experiments.o : z11, (i2 & 32768) != 0 ? experiments.p : d, (i2 & 65536) != 0 ? experiments.q : d2, (i2 & 131072) != 0 ? experiments.r : str, (i2 & 262144) != 0 ? experiments.s : audioAdaptationParams, (i2 & TLObject.FLAG_19) != 0 ? experiments.t : audioRedundancyParams, (i2 & 1048576) != 0 ? experiments.u : iceTransportsType, (i2 & TLObject.FLAG_21) != 0 ? experiments.v : vpnPreference, (i2 & TLObject.FLAG_22) != 0 ? experiments.w : z12, (i2 & TLObject.FLAG_23) != 0 ? experiments.x : z13, (i2 & 16777216) != 0 ? experiments.y : type, (i2 & 33554432) != 0 ? experiments.z : z14, (i2 & 67108864) != 0 ? experiments.A : z15, (i2 & TLObject.FLAG_27) != 0 ? experiments.B : z16, (i2 & TLObject.FLAG_28) != 0 ? experiments.C : z17, (i2 & TLObject.FLAG_29) != 0 ? experiments.D : z18, (i2 & TLObject.FLAG_30) != 0 ? experiments.E : num, (i2 & Integer.MIN_VALUE) != 0 ? experiments.F : z19, (i3 & 1) != 0 ? experiments.G : z20, (i3 & 2) != 0 ? experiments.H : domain, (i3 & 4) != 0 ? experiments.I : z21, (i3 & 8) != 0 ? experiments.J : z22, (i3 & 16) != 0 ? experiments.K : z23, (i3 & 32) != 0 ? experiments.L : z24, (i3 & 64) != 0 ? experiments.M : z25, (i3 & 128) != 0 ? experiments.N : z26, (i3 & 256) != 0 ? experiments.O : z27, (i3 & 512) != 0 ? experiments.P : z28, (i3 & 1024) != 0 ? experiments.Q : z29, (i3 & 2048) != 0 ? experiments.R : str2, (i3 & 4096) != 0 ? experiments.S : z30, (i3 & 8192) != 0 ? experiments.T : z31, (i3 & 16384) != 0 ? experiments.U : z32);
        }

        public final String a() {
            StringBuilder sb = new StringBuilder();
            if (this.O) {
                sb.append("WebRTC-Audio-OpusGeneratePlc/Enabled/WebRTC-VK-OpusMaxPlcDurationMs/200/");
            }
            String str = this.R;
            if (str != null) {
                if (str.length() > 0) {
                    sb.append("CallsSDK-AIOpusBWE/Enabled|" + str + "/");
                } else {
                    sb.append("CallsSDK-AIOpusBWE/Enabled/");
                }
            }
            if (this.U) {
                sb.append("CallsSDK-LinearMinBitrate/Enabled/");
            }
            String string = sb.toString();
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                return string;
            }
            return null;
        }

        public final Experiments copy(boolean z, boolean z2, float f, float f2, int i, Timeouts timeouts, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Double d, Double d2, String str, AudioAdaptationParams audioAdaptationParams, AudioRedundancyParams audioRedundancyParams, PeerConnection.IceTransportsType iceTransportsType, PeerConnection.VpnPreference vpnPreference, boolean z12, boolean z13, NegotiationError.Type type, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Integer num, boolean z19, boolean z20, Domain domain, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, String str2, boolean z30, boolean z31, boolean z32) {
            return new Experiments(z, z2, f, f2, i, timeouts, z3, z4, z5, z6, z7, z8, z9, z10, z11, d, d2, str, audioAdaptationParams, audioRedundancyParams, iceTransportsType, vpnPreference, z12, z13, type, z14, z15, z16, z17, z18, num, z19, z20, domain, z21, z22, z23, z24, z25, z26, z27, z28, z29, str2, z30, z31, z32);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Experiments)) {
                return false;
            }
            Experiments experiments = (Experiments) obj;
            return this.a == experiments.a && this.b == experiments.b && Float.compare(this.c, experiments.c) == 0 && Float.compare(this.d, experiments.d) == 0 && this.e == experiments.e && Intrinsics.areEqual(this.f, experiments.f) && this.g == experiments.g && this.h == experiments.h && this.i == experiments.i && this.j == experiments.j && this.k == experiments.k && this.l == experiments.l && this.m == experiments.m && this.n == experiments.n && this.o == experiments.o && Intrinsics.areEqual(this.p, experiments.p) && Intrinsics.areEqual(this.q, experiments.q) && Intrinsics.areEqual(this.r, experiments.r) && Intrinsics.areEqual(this.s, experiments.s) && Intrinsics.areEqual(this.t, experiments.t) && this.u == experiments.u && this.v == experiments.v && this.w == experiments.w && this.x == experiments.x && this.y == experiments.y && this.z == experiments.z && this.A == experiments.A && this.B == experiments.B && this.C == experiments.C && this.D == experiments.D && Intrinsics.areEqual(this.E, experiments.E) && this.F == experiments.F && this.G == experiments.G && this.H == experiments.H && this.I == experiments.I && this.J == experiments.J && this.K == experiments.K && this.L == experiments.L && this.M == experiments.M && this.N == experiments.N && this.O == experiments.O && this.P == experiments.P && this.Q == experiments.Q && Intrinsics.areEqual(this.R, experiments.R) && this.S == experiments.S && this.T == experiments.T && this.U == experiments.U;
        }

        public final AudioAdaptationParams getAudioAdaptationParams() {
            return this.s;
        }

        public final Integer getAudioJitterBufferMaxPackets() {
            return this.E;
        }

        public final AudioRedundancyParams getAudioRedundancyParams() {
            return this.t;
        }

        public final Double getCallAnalyticsUploadMaxLoss() {
            return this.p;
        }

        public final Double getCallAnalyticsUploadMinBitrate() {
            return this.q;
        }

        public final boolean getConsiderP2PRelayCapabilityEnabled() {
            return this.J;
        }

        public final Domain getEmulatedCallStartError() {
            return this.H;
        }

        public final NegotiationError.Type getEmulatedNegotiationErrorType() {
            return this.y;
        }

        public final String getFieldTrials() {
            String str = this.r;
            String strA = a();
            if (str == null && strA == null) {
                return null;
            }
            if (str == null && strA != null) {
                return strA;
            }
            if (str != null && strA == null) {
                return str;
            }
            return strA + str;
        }

        public final PeerConnection.IceTransportsType getIceTransportsType() {
            return this.u;
        }

        public final int getMaxCameraFrameDimension() {
            return this.e;
        }

        public final boolean getSkipLegacyIceRestartEnabled() {
            return this.K;
        }

        public final boolean getSkipRequestReallocEnabled() {
            return this.A;
        }

        public final float getSwCodecFrameRateReduction() {
            return this.d;
        }

        public final float getSwCodecFrameSizeReduction() {
            return this.c;
        }

        public final Timeouts getTimeouts() {
            return this.f;
        }

        public final boolean getUseP2PRelayEnabled() {
            return this.I;
        }

        public final PeerConnection.VpnPreference getVpnPreference() {
            return this.v;
        }

        public int hashCode() {
            int iA = x0.a(this.e, (Float.hashCode(this.d) + ((Float.hashCode(this.c) + okcalls.n.a(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31)) * 31, 31);
            Timeouts timeouts = this.f;
            int iA2 = okcalls.n.a(this.o, okcalls.n.a(this.n, okcalls.n.a(this.m, okcalls.n.a(this.l, okcalls.n.a(this.k, okcalls.n.a(this.j, okcalls.n.a(this.i, okcalls.n.a(this.h, okcalls.n.a(this.g, (iA + (timeouts == null ? 0 : timeouts.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
            Double d = this.p;
            int iHashCode = (iA2 + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.q;
            int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
            String str = this.r;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            AudioAdaptationParams audioAdaptationParams = this.s;
            int iHashCode4 = (iHashCode3 + (audioAdaptationParams == null ? 0 : audioAdaptationParams.hashCode())) * 31;
            AudioRedundancyParams audioRedundancyParams = this.t;
            int iHashCode5 = (iHashCode4 + (audioRedundancyParams == null ? 0 : audioRedundancyParams.hashCode())) * 31;
            PeerConnection.IceTransportsType iceTransportsType = this.u;
            int iHashCode6 = (iHashCode5 + (iceTransportsType == null ? 0 : iceTransportsType.hashCode())) * 31;
            PeerConnection.VpnPreference vpnPreference = this.v;
            int iA3 = okcalls.n.a(this.x, okcalls.n.a(this.w, (iHashCode6 + (vpnPreference == null ? 0 : vpnPreference.hashCode())) * 31, 31), 31);
            NegotiationError.Type type = this.y;
            int iA4 = okcalls.n.a(this.D, okcalls.n.a(this.C, okcalls.n.a(this.B, okcalls.n.a(this.A, okcalls.n.a(this.z, (iA3 + (type == null ? 0 : type.hashCode())) * 31, 31), 31), 31), 31), 31);
            Integer num = this.E;
            int iA5 = okcalls.n.a(this.G, okcalls.n.a(this.F, (iA4 + (num == null ? 0 : num.hashCode())) * 31, 31), 31);
            Domain domain = this.H;
            int iA6 = okcalls.n.a(this.Q, okcalls.n.a(this.P, okcalls.n.a(this.O, okcalls.n.a(this.N, okcalls.n.a(this.M, okcalls.n.a(this.L, okcalls.n.a(this.K, okcalls.n.a(this.J, okcalls.n.a(this.I, (iA5 + (domain == null ? 0 : domain.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
            String str2 = this.R;
            return Boolean.hashCode(this.U) + okcalls.n.a(this.T, okcalls.n.a(this.S, (iA6 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31);
        }

        public final boolean isAddParticipantsByExternalIdEnabled() {
            return this.m;
        }

        public final boolean isBackendRenderVmojiEnabled() {
            return this.l;
        }

        public final boolean isCallEndedReasonFixEnabled() {
            return this.N;
        }

        public final boolean isCamera2ApiEnabled() {
            return this.a;
        }

        public final boolean isDirectJoinEventEnabled() {
            return this.w;
        }

        public final boolean isDtxDisabled() {
            return this.g;
        }

        public final boolean isDynamicScreenShareSizeUpdateEnabled() {
            return this.k;
        }

        public final boolean isEnqueuedCommandMergeEnabled() {
            return this.i;
        }

        public final boolean isFilterCallMuteStateInitForAdmins() {
            return this.n;
        }

        public final boolean isIdsMappersLoggingEnabled() {
            return this.F;
        }

        public final boolean isInCallAnalyticsUploadEnabled() {
            return this.o;
        }

        public final boolean isLoadKwsBySdkEnabled() {
            return this.D;
        }

        public final boolean isNegotiationErrorStatEnabled() {
            return this.z;
        }

        public final boolean isNewCallFinishStatEnabled() {
            return this.G;
        }

        public final boolean isNewDiForCallEnabled() {
            return this.B;
        }

        public final boolean isNewSignalingErrorsStatEnabled() {
            return this.S;
        }

        public final boolean isNonOpusRemovalEnabled() {
            return this.h;
        }

        public final boolean isServerUnavailableEmulationEnabled() {
            return this.L;
        }

        public final boolean isSignalingLogThrottlingEnabled() {
            return this.Q;
        }

        public final boolean isSignalingUnavailableEmulationEnabled() {
            return this.M;
        }

        public final boolean isStartCallByExternalIdEnabled() {
            return this.j;
        }

        public final boolean isSummaryStatsEnabled() {
            return this.P;
        }

        public final boolean isTokenInvalidationEnabled() {
            return this.T;
        }

        public final boolean isVideoDegradationForSwCodecEnabled() {
            return this.b;
        }

        public final boolean isWebTransportEnabled() {
            return this.C;
        }

        public final void setUserFieldTrials(String str) {
            this.r = str;
        }

        public String toString() {
            return "Experiments(isCamera2ApiEnabled=" + this.a + ", isVideoDegradationForSwCodecEnabled=" + this.b + ", swCodecFrameSizeReduction=" + this.c + ", swCodecFrameRateReduction=" + this.d + ", maxCameraFrameDimension=" + this.e + ", timeouts=" + this.f + ", isDtxDisabled=" + this.g + ", isNonOpusRemovalEnabled=" + this.h + ", isEnqueuedCommandMergeEnabled=" + this.i + ", isStartCallByExternalIdEnabled=" + this.j + ", isDynamicScreenShareSizeUpdateEnabled=" + this.k + ", isBackendRenderVmojiEnabled=" + this.l + ", isAddParticipantsByExternalIdEnabled=" + this.m + ", isFilterCallMuteStateInitForAdmins=" + this.n + ", isInCallAnalyticsUploadEnabled=" + this.o + ", callAnalyticsUploadMaxLoss=" + this.p + ", callAnalyticsUploadMinBitrate=" + this.q + ", userFieldTrials=" + this.r + ", audioAdaptationParams=" + this.s + ", audioRedundancyParams=" + this.t + ", iceTransportsType=" + this.u + ", vpnPreference=" + this.v + ", isDirectJoinEventEnabled=" + this.w + ", isUsingNewStatMonitorEnabled=" + this.x + ", emulatedNegotiationErrorType=" + this.y + ", isNegotiationErrorStatEnabled=" + this.z + ", skipRequestReallocEnabled=" + this.A + ", isNewDiForCallEnabled=" + this.B + ", isWebTransportEnabled=" + this.C + ", isLoadKwsBySdkEnabled=" + this.D + ", audioJitterBufferMaxPackets=" + this.E + ", isIdsMappersLoggingEnabled=" + this.F + ", isNewCallFinishStatEnabled=" + this.G + ", emulatedCallStartError=" + this.H + ", useP2PRelayEnabled=" + this.I + ", considerP2PRelayCapabilityEnabled=" + this.J + ", skipLegacyIceRestartEnabled=" + this.K + ", isServerUnavailableEmulationEnabled=" + this.L + ", isSignalingUnavailableEmulationEnabled=" + this.M + ", isCallEndedReasonFixEnabled=" + this.N + ", isDtxDenoiseEnabled=" + this.O + ", isSummaryStatsEnabled=" + this.P + ", isSignalingLogThrottlingEnabled=" + this.Q + ", aiOpusBweConfig=" + this.R + ", isNewSignalingErrorsStatEnabled=" + this.S + ", isTokenInvalidationEnabled=" + this.T + ", isLinearBweEnabled=" + this.U + ")";
        }

        public Experiments(boolean z, boolean z2, float f, float f2, int i, Timeouts timeouts, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Double d, Double d2, String str, AudioAdaptationParams audioAdaptationParams, AudioRedundancyParams audioRedundancyParams, PeerConnection.IceTransportsType iceTransportsType, PeerConnection.VpnPreference vpnPreference, boolean z12, boolean z13, NegotiationError.Type type, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Integer num, boolean z19, boolean z20, Domain domain, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, String str2, boolean z30, boolean z31, boolean z32) {
            this.a = z;
            this.b = z2;
            this.c = f;
            this.d = f2;
            this.e = i;
            this.f = timeouts;
            this.g = z3;
            this.h = z4;
            this.i = z5;
            this.j = z6;
            this.k = z7;
            this.l = z8;
            this.m = z9;
            this.n = z10;
            this.o = z11;
            this.p = d;
            this.q = d2;
            this.r = str;
            this.s = audioAdaptationParams;
            this.t = audioRedundancyParams;
            this.u = iceTransportsType;
            this.v = vpnPreference;
            this.w = z12;
            this.x = z13;
            this.y = type;
            this.z = z14;
            this.A = z15;
            this.B = z16;
            this.C = z17;
            this.D = z18;
            this.E = num;
            this.F = z19;
            this.G = z20;
            this.H = domain;
            this.I = z21;
            this.J = z22;
            this.K = z23;
            this.L = z24;
            this.M = z25;
            this.N = z26;
            this.O = z27;
            this.P = z28;
            this.Q = z29;
            this.R = str2;
            this.S = z30;
            this.T = z31;
            this.U = z32;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Experiments(boolean z, boolean z2, float f, float f2, int i, Timeouts timeouts, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Double d, Double d2, String str, AudioAdaptationParams audioAdaptationParams, AudioRedundancyParams audioRedundancyParams, PeerConnection.IceTransportsType iceTransportsType, PeerConnection.VpnPreference vpnPreference, boolean z12, boolean z13, NegotiationError.Type type, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Integer num, boolean z19, boolean z20, Domain domain, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, String str2, boolean z30, boolean z31, boolean z32, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z33;
            if ((i2 & 1) != 0) {
                z33 = Build.VERSION.SDK_INT >= 29;
            } else {
                z33 = z;
            }
            this(z33, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? 0.7f : f, (i2 & 8) != 0 ? 0.75f : f2, (i2 & 16) != 0 ? 960 : i, (i2 & 32) != 0 ? null : timeouts, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? false : z4, (i2 & 256) != 0 ? false : z5, (i2 & 512) != 0 ? true : z6, (i2 & 1024) != 0 ? false : z7, (i2 & 2048) != 0 ? false : z8, (i2 & 4096) != 0 ? false : z9, (i2 & 8192) != 0 ? true : z10, (i2 & 16384) != 0 ? false : z11, (i2 & 32768) != 0 ? null : d, (i2 & 65536) != 0 ? null : d2, (i2 & 131072) != 0 ? null : str, (i2 & 262144) != 0 ? null : audioAdaptationParams, (i2 & TLObject.FLAG_19) != 0 ? null : audioRedundancyParams, (i2 & 1048576) != 0 ? null : iceTransportsType, (i2 & TLObject.FLAG_21) != 0 ? null : vpnPreference, (i2 & TLObject.FLAG_22) != 0 ? false : z12, (i2 & TLObject.FLAG_23) != 0 ? false : z13, (i2 & 16777216) != 0 ? null : type, (i2 & 33554432) != 0 ? true : z14, (i2 & 67108864) != 0 ? false : z15, (i2 & TLObject.FLAG_27) != 0 ? false : z16, (i2 & TLObject.FLAG_28) != 0 ? false : z17, (i2 & TLObject.FLAG_29) != 0 ? false : z18, (i2 & TLObject.FLAG_30) != 0 ? 200 : num, (i2 & Integer.MIN_VALUE) != 0 ? false : z19, (i3 & 1) != 0 ? false : z20, (i3 & 2) != 0 ? null : domain, (i3 & 4) != 0 ? false : z21, (i3 & 8) != 0 ? false : z22, (i3 & 16) != 0 ? false : z23, (i3 & 32) != 0 ? false : z24, (i3 & 64) != 0 ? false : z25, (i3 & 128) != 0 ? false : z26, (i3 & 256) != 0 ? false : z27, (i3 & 512) != 0 ? false : z28, (i3 & 1024) != 0 ? false : z29, (i3 & 2048) != 0 ? null : str2, (i3 & 4096) != 0 ? false : z30, (i3 & 8192) != 0 ? false : z31, (i3 & 16384) != 0 ? false : z32);
        }
    }

    public static final class MediaAdaptation {
        public final Settings a;
        public final Settings b;

        public static final class Settings {
            public final boolean a;
            public final MediaAdaptationConfig b;

            public Settings(boolean z, MediaAdaptationConfig mediaAdaptationConfig) {
                this.a = z;
                this.b = mediaAdaptationConfig;
            }

            public final MediaAdaptationConfig getConfig() {
                return this.b;
            }

            public final boolean isEnabled() {
                return this.a;
            }
        }

        public MediaAdaptation(Settings settings, Settings settings2) {
            this.a = settings;
            this.b = settings2;
        }

        public final Settings getGroupCallSettings() {
            return this.b;
        }

        public final Settings getP2pCallSettings() {
            return this.a;
        }
    }

    public static final class Timeouts {
        public final int a;
        public final int b;
        public final int c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final long h;

        public Timeouts(int i, int i2, int i3, long j, long j2, long j3, long j4, long j5) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = j5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Timeouts)) {
                return false;
            }
            Timeouts timeouts = (Timeouts) obj;
            return this.a == timeouts.a && this.b == timeouts.b && this.c == timeouts.c && this.d == timeouts.d && this.e == timeouts.e && this.f == timeouts.f && this.g == timeouts.g && this.h == timeouts.h;
        }

        public final long getMediaReceivingTimeoutMs() {
            return this.g;
        }

        public final long getNoDataTimeout() {
            return this.h;
        }

        public final long getNoPeerConnectionTimeoutMs() {
            return this.f;
        }

        public final long getNoSoundTimeoutMs() {
            return this.e;
        }

        public final int getSignalingMaxRetryCount() {
            return this.b;
        }

        public final int getSignalingMaxRetryTimeout() {
            return this.c;
        }

        public final long getSignalingPingTimeout() {
            return this.d;
        }

        public final int getTimeoutIceReconnectMillis() {
            return this.a;
        }

        public int hashCode() {
            return Long.hashCode(this.h) + ((Long.hashCode(this.g) + ((Long.hashCode(this.f) + ((Long.hashCode(this.e) + ((Long.hashCode(this.d) + x0.a(this.c, x0.a(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Timeouts(timeoutIceReconnectMillis=" + this.a + ", signalingMaxRetryCount=" + this.b + ", signalingMaxRetryTimeout=" + this.c + ", signalingPingTimeout=" + this.d + ", noSoundTimeoutMs=" + this.e + ", noPeerConnectionTimeoutMs=" + this.f + ", mediaReceivingTimeoutMs=" + this.g + ", noDataTimeout=" + this.h + ")";
        }
    }

    public CallParams(Bitrates bitrates, boolean z, boolean z2, Timeouts timeouts, int i, boolean z3, boolean z4, boolean z5, boolean z6, List additionalWhitelistedCodecPrefixes, boolean z7, boolean z8, int i2, boolean z9, boolean z10, boolean z11, boolean z12, String[] strArr, String[] strArr2, boolean z13, boolean z14, MediaAdaptation mediaAdaptation, boolean z15, Experiments experiments, boolean z16, boolean z17, boolean z18, boolean z19, BadNetworkIndicatorConfig badNetworkIndicatorConfig, boolean z20, boolean z21) {
        AudioAdaptationParams audioAdaptationParams;
        AudioAdaptationParams audioAdaptationParamsCopy$default;
        AudioRedundancyParams audioRedundancyParams;
        AudioRedundancyParams audioRedundancyParamsCopy$default;
        Experiments experimentsCopy$default;
        Intrinsics.checkNotNullParameter(bitrates, "bitrates");
        Intrinsics.checkNotNullParameter(timeouts, "timeouts");
        Intrinsics.checkNotNullParameter(additionalWhitelistedCodecPrefixes, "additionalWhitelistedCodecPrefixes");
        Intrinsics.checkNotNullParameter(badNetworkIndicatorConfig, "badNetworkIndicatorConfig");
        this.a = bitrates;
        this.b = z;
        this.c = z2;
        this.d = timeouts;
        this.e = i;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = additionalWhitelistedCodecPrefixes;
        this.k = z7;
        this.l = z8;
        this.m = i2;
        this.n = z9;
        this.o = z10;
        this.p = z11;
        this.q = z12;
        this.r = strArr;
        this.s = strArr2;
        this.t = z13;
        this.u = z14;
        this.v = mediaAdaptation;
        this.w = z15;
        this.x = z16;
        this.y = z17;
        this.z = z18;
        this.A = z19;
        this.B = badNetworkIndicatorConfig;
        this.C = z20;
        this.D = z21;
        this.E = (experiments == null || (experimentsCopy$default = Experiments.copy$default(experiments, false, false, 0.0f, 0.0f, 0, null, false, false, false, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, null, false, false, false, false, false, null, false, false, null, false, false, false, false, false, false, false, false, false, null, false, false, false, -1, 32767, null)) == null) ? new Experiments(false, false, 0.0f, 0.0f, 0, null, false, false, false, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, null, false, false, false, false, false, null, false, false, null, false, false, false, false, false, false, false, false, false, null, false, false, false, -1, 32767, null) : experimentsCopy$default;
        this.F = (experiments == null || (audioRedundancyParams = experiments.getAudioRedundancyParams()) == null || (audioRedundancyParamsCopy$default = AudioRedundancyParams.copy$default(audioRedundancyParams, null, null, null, null, null, 31, null)) == null) ? new AudioRedundancyParams(null, null, null, null, null, 31, null) : audioRedundancyParamsCopy$default;
        this.G = (experiments == null || (audioAdaptationParams = experiments.getAudioAdaptationParams()) == null || (audioAdaptationParamsCopy$default = AudioAdaptationParams.copy$default(audioAdaptationParams, null, null, null, null, null, null, null, null, KotlinVersion.MAX_COMPONENT_VALUE, null)) == null) ? new AudioAdaptationParams(null, null, null, null, null, null, null, null, KotlinVersion.MAX_COMPONENT_VALUE, null) : audioAdaptationParamsCopy$default;
    }

    public final List getAdditionalWhitelistedCodecPrefixes() {
        return this.j;
    }

    public final int getAnimojiDataChannelVersion() {
        return 2;
    }

    public final AudioAdaptationParams getAudioAdaptationParams() {
        return this.G;
    }

    public final AudioRedundancyParams getAudioRedundancyParams() {
        return this.F;
    }

    public final BadNetworkIndicatorConfig getBadNetworkIndicatorConfig() {
        return this.B;
    }

    public final Bitrates getBitrates() {
        return this.a;
    }

    public final boolean getDisablePerfReport() {
        return this.c;
    }

    public final boolean getDisableTCPCandidates() {
        return this.b;
    }

    public final boolean getEnableLossRttBadConnectionHandling() {
        return this.i;
    }

    public final Experiments getExperiments() {
        return this.E;
    }

    public final MediaAdaptation getMediaAdaptation() {
        return this.v;
    }

    public final int getProducerCommandDataChannelVersion() {
        if (this.B.getSignalingConfig().getProducerCommandV3()) {
            return 3;
        }
        return isVideoTracksCountEnabled() ? 2 : 1;
    }

    public final boolean getServerTopologySuspendBelowMinBitrate() {
        return this.y;
    }

    public final boolean getShouldCircumventCallBlock() {
        return this.f;
    }

    public final boolean getShowLocalVideoInOriginalQuality() {
        return this.t;
    }

    public final boolean getStartCameraCapturerOnDemand() {
        return this.C;
    }

    public final int getTcpTurnCount() {
        return this.e;
    }

    public final Timeouts getTimeouts() {
        return this.d;
    }

    public final int getVideoTracksCount() {
        return this.m;
    }

    public final String[] getWebRTCAudioCodecs() {
        return this.r;
    }

    public final String[] getWebRTCVideoCodecs() {
        return this.s;
    }

    public final boolean isAsrOnlineEnabled() {
        return this.w;
    }

    public final boolean isAudienceModeEnabled() {
        return this.x;
    }

    public final boolean isConsumerReapplyEnabled() {
        return this.g;
    }

    public final boolean isDataChannelScreenshareRecvEnabled() {
        return this.k;
    }

    public final boolean isDataChannelScreenshareSendEnabled() {
        return this.l;
    }

    public final boolean isDeviceAudioShareEnabled() {
        return this.A;
    }

    public final boolean isFastRecoverEnabled() {
        return this.n;
    }

    public final boolean isFastScreenCaptureEnabled() {
        return this.z;
    }

    public final boolean isOnDemandTracksEnabled() {
        return this.h;
    }

    public final boolean isSessionRoomsFeatureEnabled() {
        return this.u;
    }

    public final boolean isSignalingDefaultValuesFilteringEnabled() {
        return this.p;
    }

    public final boolean isVideoTracksCountEnabled() {
        return this.m > 0;
    }

    public final boolean isWaitingRoomActivated() {
        return this.o;
    }

    public final boolean isWebRTCCodecFilteringEnabled() {
        return this.q;
    }
}

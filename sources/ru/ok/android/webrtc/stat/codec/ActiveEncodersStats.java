package ru.ok.android.webrtc.stat.codec;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ActiveEncodersStats {
    public static final Companion Companion = new Companion(null);
    public static final List d = CollectionsKt.listOf((Object[]) new String[]{"", "null", "libvpx", CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE});
    public final CallEventualStatSender a;
    public final ActiveVideoEncoderStat b;
    public final ActiveAudioEncoderStat c;

    public ActiveEncodersStats(CallEventualStatSender eventualStatSender, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = eventualStatSender;
        this.b = new ActiveVideoEncoderStat(timeProvider, new b(this));
        this.c = new ActiveAudioEncoderStat(new a(this));
    }

    public static final void access$onAudioCodec(ActiveEncodersStats activeEncodersStats, NamedCodecInfo namedCodecInfo) {
        activeEncodersStats.getClass();
        EventItemValue eventItemValue = EventItemValueKt.toEventItemValue(namedCodecInfo.getCanonicalName());
        String str = namedCodecInfo.getCodecInfo().sdpFmtpLine;
        if (str == null) {
            str = "NULL";
        }
        activeEncodersStats.a.send("codec_usage", EventItemValueKt.toEventItemValue(0L), new EventItemsMap(MapsKt.mapOf(TuplesKt.to("codec_implementation", eventItemValue), TuplesKt.to("string_value", EventItemValueKt.toEventItemValue(str)))));
    }

    public static final void access$onVideoCodec(ActiveEncodersStats activeEncodersStats, NamedCodecInfo namedCodecInfo, long j) {
        activeEncodersStats.getClass();
        activeEncodersStats.a.send("codec_usage", EventItemValueKt.toEventItemValue(j), new EventItemsMap(MapsKt.mapOf(TuplesKt.to("codec_implementation", EventItemValueKt.toEventItemValue(namedCodecInfo.getCanonicalName())))));
    }

    public final void onCallEnded() {
        this.b.onStopped();
        this.c.onStopped();
    }

    public final void onCallStarted() {
        this.c.onStarted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onRTCStat(RTCStat stat) {
        NamedCodecInfo namedCodecInfo;
        Object next;
        NamedCodecInfo namedCodecInfo2;
        Object next2;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        Intrinsics.checkNotNullParameter(stat, "stat");
        List ssrcs = stat.ssrcs;
        Intrinsics.checkNotNullExpressionValue(ssrcs, "ssrcs");
        Iterator it = ssrcs.iterator();
        while (true) {
            namedCodecInfo = null;
            objArr4 = 0;
            objArr3 = 0;
            objArr2 = 0;
            objArr = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Ssrc ssrc = (Ssrc) next;
            if ((ssrc instanceof Ssrc.VideoSend) && Intrinsics.areEqual(((Ssrc.VideoSend) ssrc).isMediaShare, Boolean.FALSE)) {
                break;
            }
        }
        Ssrc ssrc2 = (Ssrc) next;
        int i = 2;
        if (ssrc2 != null) {
            Ssrc.CodecInfo codecInfo = ssrc2.codecInfo;
            Intrinsics.checkNotNullExpressionValue(codecInfo, "codecInfo");
            namedCodecInfo2 = new NamedCodecInfo(codecInfo, objArr == true ? 1 : 0, i, objArr2 == true ? 1 : 0);
        } else {
            namedCodecInfo2 = null;
        }
        List ssrcs2 = stat.ssrcs;
        Intrinsics.checkNotNullExpressionValue(ssrcs2, "ssrcs");
        Iterator it2 = ssrcs2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            Ssrc ssrc3 = (Ssrc) next2;
            if ((ssrc3 instanceof Ssrc.AudioSend) && Intrinsics.areEqual(((Ssrc.AudioSend) ssrc3).isMediaShare, Boolean.FALSE)) {
                break;
            }
        }
        Ssrc ssrc4 = (Ssrc) next2;
        if (ssrc4 != null) {
            Ssrc.CodecInfo codecInfo2 = ssrc4.codecInfo;
            Intrinsics.checkNotNullExpressionValue(codecInfo2, "codecInfo");
            namedCodecInfo = new NamedCodecInfo(codecInfo2, objArr3 == true ? 1 : 0, i, objArr4 == true ? 1 : 0);
        }
        this.b.onRTCCodecInfo(namedCodecInfo2);
        this.c.onRTCCodecInfo(namedCodecInfo);
    }

    public final void onVideoEnabled(boolean z) {
        if (z) {
            this.b.onStarted();
        } else {
            this.b.onStopped();
        }
    }

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final /* synthetic */ String access$getCodecCanonicalName(Companion companion, Ssrc.CodecInfo codecInfo) {
            companion.getClass();
            return a(codecInfo);
        }

        public static String a(Ssrc.CodecInfo codecInfo) {
            String str = "null";
            if (codecInfo == null) {
                return "null";
            }
            String str2 = codecInfo.codecImplName;
            if (str2 != null) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    str = lowerCase;
                }
            }
            if (!ActiveEncodersStats.d.contains(str)) {
                return str;
            }
            return codecInfo.codecName + StringUtils.PROCESS_POSTFIX_DELIMITER + str;
        }
    }

    public static final class NamedCodecInfo {
        public final Ssrc.CodecInfo a;
        public final String b;

        public NamedCodecInfo(Ssrc.CodecInfo codecInfo, String canonicalName) {
            Intrinsics.checkNotNullParameter(codecInfo, "codecInfo");
            Intrinsics.checkNotNullParameter(canonicalName, "canonicalName");
            this.a = codecInfo;
            this.b = canonicalName;
        }

        public final String getCanonicalName() {
            return this.b;
        }

        public final Ssrc.CodecInfo getCodecInfo() {
            return this.a;
        }

        public /* synthetic */ NamedCodecInfo(Ssrc.CodecInfo codecInfo, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(codecInfo, (i & 2) != 0 ? Companion.access$getCodecCanonicalName(ActiveEncodersStats.Companion, codecInfo) : str);
        }
    }
}

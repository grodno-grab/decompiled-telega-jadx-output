package ru.ok.android.webrtc.stat.codec;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.codec.ActiveEncodersStats;
import ru.ok.android.webrtc.stat.rtc.Ssrc;

/* JADX INFO: loaded from: classes5.dex */
public final class ActiveAudioEncoderStat {
    public final Function1 a;
    public ActiveEncodersStats.NamedCodecInfo b;

    public ActiveAudioEncoderStat(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void onRTCCodecInfo(ActiveEncodersStats.NamedCodecInfo namedCodecInfo) {
        Ssrc.CodecInfo codecInfo;
        if (namedCodecInfo != null) {
            ActiveEncodersStats.NamedCodecInfo namedCodecInfo2 = this.b;
            if (Intrinsics.areEqual(namedCodecInfo2 != null ? namedCodecInfo2.getCanonicalName() : null, namedCodecInfo.getCanonicalName())) {
                String str = (namedCodecInfo2 == null || (codecInfo = namedCodecInfo2.getCodecInfo()) == null) ? null : codecInfo.sdpFmtpLine;
                Ssrc.CodecInfo codecInfo2 = namedCodecInfo.getCodecInfo();
                if (Intrinsics.areEqual(str, codecInfo2 != null ? codecInfo2.sdpFmtpLine : null)) {
                    return;
                }
            }
            this.a.invoke(namedCodecInfo);
            this.b = namedCodecInfo;
        }
    }

    public final void onStarted() {
    }

    public final void onStopped() {
        this.b = null;
    }
}

package ru.ok.android.webrtc.stat.codec;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.codec.ActiveEncodersStats;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ActiveVideoEncoderStat {
    public final TimeProvider a;
    public final Function2 b;
    public long c;
    public ActiveEncodersStats.NamedCodecInfo d;
    public boolean e;

    public ActiveVideoEncoderStat(TimeProvider timeProvider, Function2 listener) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = timeProvider;
        this.b = listener;
    }

    public final void onRTCCodecInfo(ActiveEncodersStats.NamedCodecInfo namedCodecInfo) {
        if (this.e) {
            ActiveEncodersStats.NamedCodecInfo namedCodecInfo2 = this.d;
            if (Intrinsics.areEqual(namedCodecInfo2 != null ? namedCodecInfo2.getCanonicalName() : null, namedCodecInfo != null ? namedCodecInfo.getCanonicalName() : null)) {
                return;
            }
            if (namedCodecInfo == null) {
                onStopped();
                return;
            }
            long msSinceBoot = this.a.getMsSinceBoot();
            ActiveEncodersStats.NamedCodecInfo namedCodecInfo3 = this.d;
            if (namedCodecInfo3 != null) {
                this.b.invoke(namedCodecInfo3, Long.valueOf(msSinceBoot - this.c));
            }
            this.c = msSinceBoot;
            this.d = namedCodecInfo;
            this.e = true;
        }
    }

    public final void onStarted() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c = this.a.getMsSinceBoot();
    }

    public final void onStopped() {
        if (this.e) {
            this.e = false;
            ActiveEncodersStats.NamedCodecInfo namedCodecInfo = this.d;
            if (namedCodecInfo == null) {
                return;
            }
            this.b.invoke(namedCodecInfo, Long.valueOf(this.a.getMsSinceBoot() - this.c));
        }
    }
}

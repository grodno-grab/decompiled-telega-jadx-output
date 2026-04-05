package ru.ok.android.webrtc.protocol.screenshare.recv.stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class FreezeStatEstimator {
    public final TimeProvider a;
    public final long b;
    public Long c;
    public volatile FreezeStat d;

    public FreezeStatEstimator(TimeProvider timeProvider, long j) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = timeProvider;
        this.b = j;
        this.d = new FreezeStat(0, 0L);
    }

    public final FreezeStat getFreezeStat() {
        return this.d;
    }

    public final void onFrameStart() {
        long msSinceBoot = this.a.getMsSinceBoot();
        Long l = this.c;
        if (l != null) {
            long jLongValue = msSinceBoot - l.longValue();
            if (jLongValue > this.b) {
                FreezeStat freezeStat = this.d;
                this.d = new FreezeStat(freezeStat.getFreezeCount() + 1, freezeStat.getTotalFreezeDuration() + jLongValue);
            }
        }
        this.c = Long.valueOf(msSinceBoot);
    }
}

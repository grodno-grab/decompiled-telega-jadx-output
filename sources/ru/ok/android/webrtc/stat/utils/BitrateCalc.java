package ru.ok.android.webrtc.stat.utils;

import java.util.concurrent.TimeUnit;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class BitrateCalc {
    public long a;
    public long b;

    public final void reset() {
        this.a = 0L;
        this.b = 0L;
    }

    public final double update(long j, long j2) {
        double millis;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j - this.a, 0L);
        if (this.b == 0) {
            millis = Double.NaN;
        } else {
            millis = (TimeUnit.SECONDS.toMillis(1L) * jCoerceAtLeast) / RangesKt.coerceAtLeast(j2 - r4, 1L);
        }
        this.a = j;
        this.b = j2;
        return millis * ((double) 8);
    }
}

package ru.ok.android.webrtc.stat.utils;

import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class LossCalc {
    public long a;
    public long b;
    public long c;
    public long d;

    public final long getLostDiff() {
        return this.c;
    }

    public final long getSentDiff() {
        return this.d;
    }

    public final void reset() {
        this.a = 0L;
        this.b = 0L;
    }

    public final double update(long j, long j2) {
        double d;
        this.c = RangesKt.coerceAtLeast(j - this.a, 0L);
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j2 - this.b, 0L);
        this.d = jCoerceAtLeast;
        if (jCoerceAtLeast == 0 && this.c == 0) {
            d = 0.0d;
        } else {
            d = this.c / (jCoerceAtLeast + r2);
        }
        this.a = j;
        this.b = j2;
        return d;
    }
}

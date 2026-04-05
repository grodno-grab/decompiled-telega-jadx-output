package ru.ok.android.webrtc.stat.call.time;

import java.util.concurrent.TimeUnit;
import kotlin.ranges.LongRange;

/* JADX INFO: loaded from: classes5.dex */
public final class CallStatTimeDelta {
    public static final CallStatTimeDelta INSTANCE = new CallStatTimeDelta();
    public static final long a;
    public static final LongRange b;

    static {
        long millis = TimeUnit.SECONDS.toMillis(5L);
        a = millis;
        b = new LongRange(millis - 2000, millis + 4000);
    }

    public final boolean checkMeasuredTimeInRange(long j) {
        LongRange longRange = b;
        return j <= longRange.getLast() && longRange.getFirst() <= j;
    }
}

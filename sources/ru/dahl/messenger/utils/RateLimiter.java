package ru.dahl.messenger.utils;

import android.os.SystemClock;
import androidx.collection.ArrayMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RateLimiter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RateLimiter<KEY> {
    private final long timeout;
    private final ArrayMap timestamps;

    public RateLimiter(int i, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.timestamps = new ArrayMap();
        this.timeout = timeUnit.toMillis(i);
    }

    public final synchronized boolean shouldFetch(KEY key) {
        Long l = (Long) this.timestamps.get(key);
        long jNow = now();
        if (l == null) {
            this.timestamps.put(key, Long.valueOf(jNow));
            return true;
        }
        if (jNow - l.longValue() <= this.timeout) {
            return false;
        }
        this.timestamps.put(key, Long.valueOf(jNow));
        return true;
    }

    private final long now() {
        return SystemClock.uptimeMillis();
    }

    public final synchronized void reset(KEY key) {
        this.timestamps.remove(key);
    }

    public final synchronized void resetAll() {
        this.timestamps.clear();
    }
}

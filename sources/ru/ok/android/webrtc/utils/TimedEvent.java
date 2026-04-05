package ru.ok.android.webrtc.utils;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class TimedEvent {
    public volatile long a;
    public final Ema b;
    public volatile boolean c = false;

    public TimedEvent(double d) {
        this.b = new Ema(d);
    }

    public synchronized void fire() {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (this.a == 0) {
            this.a = jElapsedRealtimeNanos;
            return;
        }
        long j = jElapsedRealtimeNanos - this.a;
        if (this.c) {
            this.b.submit(j);
        } else {
            this.b.set(j);
            this.c = true;
        }
        this.a = jElapsedRealtimeNanos;
    }

    public double perSecond() {
        return TimeUnit.SECONDS.toNanos(1L) / rateNs();
    }

    public long rate(TimeUnit timeUnit) {
        return timeUnit.convert((long) this.b.get(), TimeUnit.NANOSECONDS);
    }

    public double rateNs() {
        return this.b.get();
    }
}

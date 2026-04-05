package ru.ok.android.webrtc.animoji.render;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.opengl.CallRenderereStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiRendererStatistics implements CallRenderereStatistics {
    public final String a;
    public final String b;
    public final AtomicInteger c;
    public final AtomicLong d;
    public int e;
    public long f;
    public long g;

    public AnimojiRendererStatistics(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = "AnimojiRenderWrapper_stat_" + key;
        this.c = new AtomicInteger(0);
        this.d = new AtomicLong(0L);
    }

    public final void frameDispatched(long j) {
        this.c.incrementAndGet();
        this.d.addAndGet(j);
    }

    @Override // ru.ok.android.webrtc.opengl.CallRenderereStatistics
    public void log(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        long jNanoTime = System.nanoTime();
        long j = jNanoTime - this.g;
        if (j > 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long millis = timeUnit.toMillis(j);
            long seconds = timeUnit.toSeconds(j);
            int i = seconds > 0 ? (int) (((long) this.e) / seconds) : 0;
            String str = this.b;
            String str2 = this.a;
            int i2 = this.e;
            int i3 = this.c.get();
            CallRenderereStatistics.Companion companion = CallRenderereStatistics.Companion;
            logger.log(str, str2 + " -> Duration: " + millis + " ms. rendered: " + i2 + ", dispatched: " + i3 + ", avg render time: " + companion.getAverageTimeAsString(this.f, this.e) + ", avg dispatch time: " + companion.getAverageTimeAsString(this.d.get(), this.c.get()) + ",fps: " + i + ".");
            reset(jNanoTime);
        }
    }

    public void reset(long j) {
        this.g = j;
        this.e = 0;
        this.c.set(0);
        this.d.set(0L);
        this.f = 0L;
    }
}

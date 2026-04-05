package ru.ok.android.webrtc.opengl;

import java.text.DecimalFormat;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.opengl.CallRenderereStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class CallVideoFrameDrawerStatistics implements CallRenderereStatistics {
    public final String a;
    public final Function0 b;
    public final AtomicInteger c;
    public final AtomicInteger d;
    public final String e;
    public int f;
    public long g;
    public long h;
    public long i;

    public CallVideoFrameDrawerStatistics(String name, Function0 isPaused) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(isPaused, "isPaused");
        this.a = name;
        this.b = isPaused;
        this.c = new AtomicInteger(0);
        this.d = new AtomicInteger(0);
        this.e = "CallOpenGL_stat_" + name;
    }

    public final void frameDropped() {
        this.d.incrementAndGet();
    }

    public final void frameReceived() {
        this.c.incrementAndGet();
    }

    public final void frameRendered() {
        this.f++;
    }

    @Override // ru.ok.android.webrtc.opengl.CallRenderereStatistics
    public void log(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        long j = jNanoTime - this.g;
        if (j > 0) {
            if (((Boolean) this.b.invoke()).booleanValue() && this.c.get() == 0) {
                return;
            }
            float nanos = (TimeUnit.SECONDS.toNanos(1L) * ((long) this.f)) / j;
            long millis = TimeUnit.NANOSECONDS.toMillis(j);
            String str = this.e;
            String str2 = this.a;
            int i = this.c.get();
            int i2 = this.d.get();
            int i3 = this.f;
            String str3 = decimalFormat.format(nanos);
            CallRenderereStatistics.Companion companion = CallRenderereStatistics.Companion;
            logger.log(str, str2 + " -> Duration: " + millis + " ms. received: " + i + ", dropped: " + i2 + ", rendered: " + i3 + ", fps: " + str3 + ",avg render time: " + companion.getAverageTimeAsString(this.h, this.f) + ", avg swapBuffer time: " + companion.getAverageTimeAsString(this.i, this.f) + ".");
            reset(jNanoTime);
        }
    }

    public void reset(long j) {
        this.g = j;
        this.f = 0;
        this.h = 0L;
        this.i = 0L;
        this.c.set(0);
        this.d.set(0);
    }

    public final void trackDurations(long j, long j2) {
        this.h += j;
        this.i += j2;
    }
}

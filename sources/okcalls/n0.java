package okcalls;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends Handler {
    public final RTCLog a;
    public final String b;
    public final m0 c;
    public double d;
    public double e;
    public double f;
    public long g;
    public long h;
    public double i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Looper looper, RTCLog logger, String logTag, m0 onError) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.a = logger;
        this.b = logTag;
        this.c = onError;
    }

    public final void a(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        double d = this.e + 1.0d;
        this.e = d;
        double d2 = this.d + (jElapsedRealtime - j);
        this.d = d2;
        double d3 = d2 / d;
        double d4 = this.i;
        Object objValueOf = d4 > 0.0d ? Double.valueOf(this.f / d4) : 0;
        if (jElapsedRealtime - this.g > 10000) {
            this.a.log(this.b, "Total calls: " + this.d + ", average call time: " + d3 + ", average idle time " + objValueOf);
            this.g = jElapsedRealtime;
            this.e = 0.0d;
            this.d = 0.0d;
            this.i = 0.0d;
            this.f = 0.0d;
            this.h = 0L;
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (this.h > 0) {
                this.f = jElapsedRealtime - r3;
                this.i += 1.0d;
            }
            super.dispatchMessage(msg);
            this.h = SystemClock.elapsedRealtime();
            Intrinsics.checkNotNullExpressionValue(msg.getCallback(), "getCallback(...)");
            a(jElapsedRealtime);
        } catch (Throwable th) {
            Intrinsics.checkNotNullExpressionValue(msg.getCallback(), "getCallback(...)");
            a(jElapsedRealtime);
            this.c.invoke(th);
        }
    }
}

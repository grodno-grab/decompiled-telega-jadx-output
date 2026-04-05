package ru.ok.android.webrtc.signaling.transport.log;

import android.os.Handler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okcalls.f2;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class LogThrottler {
    public final TimeProvider a;
    public final Function1 b;
    public final f2 c;
    public long d;
    public long e;
    public int f;
    public long g;
    public long h;

    public static final class ThrottleInfo {
        public final int a;
        public final long b;
        public final long c;
        public final long d;

        public ThrottleInfo(int i, long j, long j2, long j3) {
            this.a = i;
            this.b = j;
            this.c = j2;
            this.d = j3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ThrottleInfo)) {
                return false;
            }
            ThrottleInfo throttleInfo = (ThrottleInfo) obj;
            return this.a == throttleInfo.a && this.b == throttleInfo.b && this.c == throttleInfo.c && this.d == throttleInfo.d;
        }

        public final int getCount() {
            return this.a;
        }

        public final long getIntervalMaxMs() {
            return this.d;
        }

        public final long getIntervalMinMs() {
            return this.c;
        }

        public final long getTotalIntervalMs() {
            return this.b;
        }

        public int hashCode() {
            return Long.hashCode(this.d) + ((Long.hashCode(this.c) + ((Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "ThrottleInfo(count=" + this.a + ", totalIntervalMs=" + this.b + ", intervalMinMs=" + this.c + ", intervalMaxMs=" + this.d + ")";
        }
    }

    public LogThrottler(Handler handler, TimeProvider timeProvider, Function1 callback) {
        f2 f2Var;
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = timeProvider;
        this.b = callback;
        if (handler != null) {
            final Object obj = new Object();
            f2Var = new f2(handler, obj, new Runnable() { // from class: ru.ok.android.webrtc.signaling.transport.log.LogThrottler$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LogThrottler.a(obj, this);
                }
            });
        } else {
            f2Var = null;
        }
        this.c = f2Var;
    }

    public static final void a(Object lock, LogThrottler this$0) {
        Intrinsics.checkNotNullParameter(lock, "$lock");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (lock) {
            try {
                long msSinceBoot = this$0.a.getMsSinceBoot();
                if (this$0.e + 30000 < msSinceBoot) {
                    long j = msSinceBoot - this$0.d;
                    this$0.d = msSinceBoot;
                    this$0.b.invoke(new ThrottleInfo(this$0.f, j, this$0.g, this$0.h));
                    this$0.f = 0;
                    this$0.g = Long.MAX_VALUE;
                    this$0.h = Long.MIN_VALUE;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onEvent() {
        f2 f2Var = this.c;
        if (f2Var == null) {
            a();
            return;
        }
        synchronized (f2Var.b) {
            a();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void a() {
        f2 f2Var;
        f2 f2Var2 = this.c;
        if (f2Var2 != null) {
            f2Var2.a.removeCallbacks(f2Var2.c);
        }
        long msSinceBoot = this.a.getMsSinceBoot();
        this.f++;
        long j = msSinceBoot - this.e;
        this.g = Math.min(this.g, j);
        long jMax = Math.max(this.h, j);
        this.h = jMax;
        this.e = msSinceBoot;
        long j2 = this.d;
        long j3 = j2 + 30000;
        if (j3 >= msSinceBoot) {
            if (j3 >= msSinceBoot + 30000 || (f2Var = this.c) == null) {
                return;
            }
            f2Var.a.postDelayed(f2Var.c, 30000L);
            return;
        }
        this.d = msSinceBoot;
        this.b.invoke(new ThrottleInfo(this.f, msSinceBoot - j2, this.g, jMax));
        this.f = 0;
        this.g = Long.MAX_VALUE;
        this.h = Long.MIN_VALUE;
    }
}

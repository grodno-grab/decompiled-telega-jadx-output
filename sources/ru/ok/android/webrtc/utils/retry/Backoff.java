package ru.ok.android.webrtc.utils.retry;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Backoff {
    public static final Companion Companion = new Companion(null);
    public final BackoffAlgorithm a;
    public final int b;
    public final long c;
    public int d;
    public long e;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public Backoff(BackoffAlgorithm algorithm, int i, long j) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        this.a = algorithm;
        this.b = i;
        this.c = j;
    }

    public final int getRetryCount() {
        return this.d;
    }

    public final long interval() {
        int i = this.d + 1;
        this.d = i;
        if (i > this.b) {
            return 0L;
        }
        long jInterval = this.a.interval(i, this.e);
        if (jInterval == 0) {
            return 0L;
        }
        if (jInterval < 0) {
            throw new IllegalStateException("Interval is invalid. Must be greater than 0.");
        }
        long j = this.e + jInterval;
        this.e = j;
        boolean z = j > this.c;
        if (z) {
            return 0L;
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return jInterval;
    }
}

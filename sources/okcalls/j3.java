package okcalls;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j3 {
    public final long a;
    public final TimeUnit b;
    public long c;

    public j3(long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.a = j;
        this.b = timeUnit;
        this.c = 0L;
    }
}

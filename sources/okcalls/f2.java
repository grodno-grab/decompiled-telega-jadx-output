package okcalls;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f2 {
    public final Handler a;
    public final Object b;
    public final Runnable c;

    public f2(Handler handler, Object lock, Runnable timeoutRunnable) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(timeoutRunnable, "timeoutRunnable");
        this.a = handler;
        this.b = lock;
        this.c = timeoutRunnable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return Intrinsics.areEqual(this.a, f2Var.a) && Intrinsics.areEqual(this.b, f2Var.b) && Intrinsics.areEqual(this.c, f2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ConcurrencyData(handler=" + this.a + ", lock=" + this.b + ", timeoutRunnable=" + this.c + ")";
    }
}

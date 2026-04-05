package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0541rb extends InterruptionSafeThread {
    public final /* synthetic */ C0566sb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0541rb(C0566sb c0566sb, String str) {
        super(str);
        this.a = c0566sb;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        HashMap map;
        synchronized (this.a.a) {
            C0566sb.a(this.a);
            this.a.e = true;
            this.a.a.notifyAll();
        }
        while (isRunning()) {
            synchronized (this) {
                if (this.a.b.size() == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                map = new HashMap(this.a.b);
                this.a.b.clear();
            }
            if (map.size() > 0) {
                C0566sb.a(this.a, map);
                map.clear();
            }
        }
    }
}

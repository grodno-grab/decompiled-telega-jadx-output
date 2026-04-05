package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0689x9 {
    public final ReentrantLock a;
    public final Y9 b;

    public C0689x9(Context context, String str) {
        this(new ReentrantLock(), new Y9(context, str));
    }

    public final void a() {
        this.a.lock();
        this.b.a();
    }

    public final void b() {
        this.b.b();
        this.a.unlock();
    }

    public final void c() {
        Y9 y9 = this.b;
        synchronized (y9) {
            y9.b();
            y9.a.delete();
        }
        this.a.unlock();
    }

    public C0689x9(ReentrantLock reentrantLock, Y9 y9) {
        this.a = reentrantLock;
        this.b = y9;
    }
}

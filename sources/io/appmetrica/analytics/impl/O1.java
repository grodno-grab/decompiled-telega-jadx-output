package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class O1 implements Thread.UncaughtExceptionHandler {
    public static final AtomicBoolean e = new AtomicBoolean();
    public final Fa a;
    public final C0536r6 b = C0128b4.l().n();
    public final C0462o6 c = new C0462o6();
    public final Dn d = new Dn();

    public O1(C0362k6 c0362k6) {
        this.a = c0362k6;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        StackTraceElement[] stackTraceElementArrB;
        try {
            e.set(true);
            Fa fa = this.a;
            C0678wn c0678wnApply = this.c.apply(thread);
            Dn dn = this.d;
            Thread threadA = dn.a.a();
            ArrayList arrayListA = dn.a(threadA, thread);
            if (thread != threadA) {
                try {
                    stackTraceElementArrB = dn.a.b();
                    if (stackTraceElementArrB == null) {
                        try {
                            stackTraceElementArrB = threadA.getStackTrace();
                        } catch (SecurityException unused) {
                        }
                    }
                } catch (SecurityException unused2) {
                    stackTraceElementArrB = null;
                }
                arrayListA.add(0, (C0678wn) dn.b.apply(threadA, stackTraceElementArrB));
            }
            fa.a(th, new V(c0678wnApply, arrayListA, this.b.a.a()));
        } catch (Throwable th2) {
            LoggerStorage.getMainPublicOrAnonymousLogger().error(th2, th2.getMessage(), new Object[0]);
        }
    }
}

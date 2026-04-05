package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Db implements InterfaceC0149c {
    public final InterfaceC0253g0 a;
    public final Dn b = new Dn();

    public Db(InterfaceC0253g0 interfaceC0253g0) {
        this.a = interfaceC0253g0;
    }

    public static final void a(Db db, V v) {
        db.a.a(v);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0149c
    public final void onAppNotResponding() {
        StackTraceElement[] stackTraceElementArrB;
        Dn dn = this.b;
        Thread threadA = dn.a.a();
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
        final V v = new V((C0678wn) dn.b.apply(threadA, stackTraceElementArrB), dn.a(threadA, null), dn.c.a());
        ((C0739z9) C0128b4.l().c.a()).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.Db$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Db.a(this.f$0, v);
            }
        });
    }
}

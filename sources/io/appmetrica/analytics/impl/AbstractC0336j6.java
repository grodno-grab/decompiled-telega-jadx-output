package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ICrashTransformer;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0336j6 implements Fa {
    public final InterfaceC0311i6 a;
    public final ICrashTransformer b;
    public final M9 c;

    public AbstractC0336j6(InterfaceC0311i6 interfaceC0311i6, ICrashTransformer iCrashTransformer, M9 m9) {
        this.a = interfaceC0311i6;
        this.b = iCrashTransformer;
        this.c = m9;
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final void a(Throwable th, V v) {
        if (this.a.a(th)) {
            ICrashTransformer iCrashTransformer = this.b;
            if (iCrashTransformer == null || th == null || (th = iCrashTransformer.process(th)) != null) {
                Qn qnA = Tn.a(th, v, null, (String) this.c.b.a(), (Boolean) this.c.c.a());
                C0239fc c0239fc = (C0239fc) ((Bh) this).d;
                c0239fc.a.a().a(c0239fc.b).a(qnA);
            }
        }
    }

    public final InterfaceC0311i6 b() {
        return this.a;
    }

    public final ICrashTransformer a() {
        return this.b;
    }
}

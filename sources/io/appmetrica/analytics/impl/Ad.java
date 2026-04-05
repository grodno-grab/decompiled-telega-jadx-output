package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Ad implements InterfaceC0225eo, InterfaceC0307i2 {
    public final String a;
    public final int b;
    public final so c;
    public final J2 d;
    public PublicLogger e = PublicLogger.getAnonymousInstance();

    public Ad(int i, String str, so soVar, J2 j2) {
        this.b = i;
        this.a = str;
        this.c = soVar;
        this.d = j2;
    }

    public final C0251fo a() {
        C0251fo c0251fo = new C0251fo();
        c0251fo.b = this.b;
        c0251fo.a = this.a.getBytes();
        c0251fo.d = new C0303ho();
        c0251fo.c = new C0277go();
        return c0251fo;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0225eo
    public abstract /* synthetic */ void a(Cdo cdo);

    public final J2 b() {
        return this.d;
    }

    public final String c() {
        return this.a;
    }

    public final so d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final boolean f() {
        qo qoVarA = this.c.a(this.a);
        if (qoVarA.a) {
            return true;
        }
        this.e.warning("Attribute " + this.a + " of type " + ((String) On.a.get(this.b)) + " is skipped because " + qoVarA.b, new Object[0]);
        return false;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0225eo
    public final void a(PublicLogger publicLogger) {
        this.e = publicLogger;
    }
}

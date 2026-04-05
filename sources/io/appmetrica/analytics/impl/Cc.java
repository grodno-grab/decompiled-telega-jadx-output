package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class Cc {
    public final Xm a;
    public final Xm b;
    public final C0410m4 c;
    public final PublicLogger d;
    public final String e;

    public Cc(String str, PublicLogger publicLogger) {
        this(new C0410m4(30), new Xm(50, str.concat("map key"), publicLogger), new Xm(4000, str.concat("map value"), publicLogger), str, publicLogger);
    }

    public Cc(C0410m4 c0410m4, Xm xm, Xm xm2, String str, PublicLogger publicLogger) {
        this.c = c0410m4;
        this.a = xm;
        this.b = xm2;
        this.e = str;
        this.d = publicLogger;
    }
}

package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0734z4 {
    public final Fb a;

    public C0734z4() {
        this(C0441na.k().l());
    }

    public static E4 a(C0684x4 c0684x4) {
        return new E4(new C4(c0684x4), c0684x4);
    }

    public C0734z4(Fb fb) {
        this.a = fb;
    }

    public final C0404ln a(C0684x4 c0684x4, Am am) {
        C0404ln c0404ln = new C0404ln(c0684x4, new Ig(am));
        Fb fb = this.a;
        synchronized (fb) {
            fb.c.add(c0404ln);
        }
        return c0404ln;
    }
}

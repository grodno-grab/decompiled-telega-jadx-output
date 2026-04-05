package io.appmetrica.analytics.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class Uk {
    public static final String d = "SESSION_SLEEP_START";
    public static final String e = "SESSION_LAST_EVENT_OFFSET";
    public static final String f = "SESSION_ID";
    public static final String g = "SESSION_COUNTER_ID";
    public static final String h = "SESSION_INIT_TIME";
    public static final String i = "SESSION_IS_ALIVE_REPORT_NEEDED";
    public final String a;
    protected final We b;
    public C0238fb c;

    public Uk(We we, String str) {
        this.b = we;
        this.a = str;
        C0238fb c0238fb = new C0238fb();
        try {
            String strH = we.h(str);
            if (!TextUtils.isEmpty(strH)) {
                c0238fb = new C0238fb(strH);
            }
        } catch (Throwable unused) {
        }
        this.c = c0238fb;
    }

    public final Uk a(long j) {
        a(h, Long.valueOf(j));
        return this;
    }

    public final Uk b(long j) {
        a(e, Long.valueOf(j));
        return this;
    }

    public final Long c() {
        return this.c.a(h);
    }

    public final Uk d(long j) {
        a(f, Long.valueOf(j));
        return this;
    }

    public final Long e() {
        return this.c.a(g);
    }

    public final Long f() {
        return this.c.a(f);
    }

    public final Long g() {
        return this.c.a(d);
    }

    public final boolean h() {
        return this.c.length() > 0;
    }

    public final Boolean i() {
        C0238fb c0238fb = this.c;
        c0238fb.getClass();
        try {
            return Boolean.valueOf(c0238fb.getBoolean(i));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Uk a(boolean z) {
        a(i, Boolean.valueOf(z));
        return this;
    }

    public final void b() {
        this.b.e(this.a, this.c.toString());
        this.b.b();
    }

    public final Uk c(long j) {
        a(g, Long.valueOf(j));
        return this;
    }

    public final Long d() {
        return this.c.a(e);
    }

    public final Uk e(long j) {
        a(d, Long.valueOf(j));
        return this;
    }

    public final void a(String str, Object obj) {
        try {
            this.c.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    public final void a() {
        this.c = new C0238fb();
        b();
    }
}

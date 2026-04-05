package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0530r0 {
    public final Yn a;
    public volatile Boolean b;
    public Ba c;
    public Ca d;

    public C0530r0() {
        this(new Yn());
    }

    public final synchronized Ba a(Context context, R3 r3) {
        try {
            if (this.c == null) {
                if (a(context)) {
                    this.c = new C0630v0();
                } else {
                    this.c = new C0506q0(context, r3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public C0530r0(Yn yn) {
        this.a = yn;
    }

    public final boolean a(Context context) {
        Boolean boolValueOf = this.b;
        if (boolValueOf == null) {
            synchronized (this) {
                try {
                    boolValueOf = this.b;
                    if (boolValueOf == null) {
                        this.a.getClass();
                        boolean zA = Yn.a(context);
                        boolValueOf = Boolean.valueOf(!zA);
                        this.b = boolValueOf;
                        if (!zA) {
                            ImportantLogger.INSTANCE.info("AppMetrica", "User is locked. So use stubs. Events will not be sent.", new Object[0]);
                        }
                    }
                } finally {
                }
            }
        }
        return boolValueOf.booleanValue();
    }
}

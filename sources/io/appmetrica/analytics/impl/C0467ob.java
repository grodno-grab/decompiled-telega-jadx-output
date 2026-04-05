package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.SystemClock;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0467ob {
    public final Handler a;
    public final I2 b;
    public final RunnableC0492pb c;

    public C0467ob(Handler handler, I2 i2) {
        this.a = handler;
        this.b = i2;
        this.c = new RunnableC0492pb(handler, i2);
    }

    public static void a(Handler handler, I2 i2, Runnable runnable) {
        handler.removeCallbacks(runnable, i2.b.b.getApiKey());
        handler.postAtTime(runnable, i2.b.b.getApiKey(), SystemClock.uptimeMillis() + ((long) (((Integer) WrapUtils.getOrDefault(i2.b.b.getSessionTimeout(), 10)).intValue() * 500)));
    }
}

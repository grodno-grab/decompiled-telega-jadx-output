package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0492pb implements Runnable {
    public final WeakReference a;
    public final WeakReference b;

    public RunnableC0492pb(Handler handler, I2 i2) {
        this.a = new WeakReference(handler);
        this.b = new WeakReference(i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = (Handler) this.a.get();
        I2 i2 = (I2) this.b.get();
        if (handler == null || i2 == null) {
            return;
        }
        boolean zF = i2.b.f();
        if (!zF) {
            PublicLogger publicLogger = i2.c;
            Set set = AbstractC0664w9.a;
            EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
            M3 m3 = new M3("", "", 3, 0, publicLogger);
            C0673wi c0673wi = i2.h;
            Fh fh = i2.b;
            c0673wi.getClass();
            c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        }
        if (zF) {
            return;
        }
        C0467ob.a(handler, i2, this);
    }
}

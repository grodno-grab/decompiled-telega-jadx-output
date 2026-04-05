package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.IReporter;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;

/* JADX INFO: loaded from: classes4.dex */
public final class E5 {
    public final C0455o a;
    public final IReporter b;
    public Context c;
    public final D5 d;

    public E5(C0455o c0455o) {
        this(c0455o, 0);
    }

    public final synchronized void a(Context context) {
        if (this.c == null) {
            Context applicationContext = context.getApplicationContext();
            this.a.a(applicationContext);
            this.a.registerListener(this.d, ActivityEvent.RESUMED, ActivityEvent.PAUSED);
            this.c = applicationContext;
        }
    }

    public E5(C0455o c0455o, IReporter iReporter) {
        this.a = c0455o;
        this.b = iReporter;
        this.d = new D5(this);
    }

    public /* synthetic */ E5(C0455o c0455o, int i) {
        this(c0455o, AbstractC0681x1.a());
    }

    public final synchronized Context a() {
        return this.c;
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0631v1 implements Runnable {
    public final /* synthetic */ Context a;

    public RunnableC0631v1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Qj qj = AbstractC0475oj.a;
        Context context = this.a;
        synchronized (qj) {
            try {
                if (qj.b == null) {
                    qj.b = AbstractC0449ni.a.a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
                    Iterator it = qj.a.iterator();
                    while (it.hasNext()) {
                        ((Qa) it.next()).a(qj.b);
                    }
                    qj.a.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
